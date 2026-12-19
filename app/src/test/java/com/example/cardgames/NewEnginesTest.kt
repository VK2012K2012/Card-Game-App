package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NewEnginesTest {
    @Test
    fun heartsDealsBalancedHandsAndEnforcesTwoOfClubsRule() {
        val engine = HeartsEngine()
        val state = engine.startGame(listOf("You", "Bot 1", "Bot 2", "Bot 3"), seed = 42L)
        assertEquals(4, state.players.size)
        assertTrue(state.players.all { it.hand.size == 13 })

        val leadPlayer = state.players[state.currentPlayerIndex]
        val twoOfClubs = leadPlayer.hand.firstOrNull { it.suit == Suit.CLUBS && it.rank == Rank.TWO }
        val heart = leadPlayer.hand.firstOrNull { it.suit == Suit.HEARTS }
        if (twoOfClubs != null) {
            assertTrue(engine.isLegalMove(state, twoOfClubs))
            if (heart != null) {
                assertFalse(engine.isLegalMove(state, heart))
            }
            val next = engine.playCard(state, twoOfClubs)
            assertEquals(1, next.currentTrick.size)
            assertEquals(Suit.CLUBS, next.leadSuit)
        }
    }

    @Test
    fun spadesMarksSpadesAsTrumpAndTracksTricks() {
        val engine = SpadesEngine()
        val state = engine.startGame(listOf("You", "Bot 1"))
        assertEquals(2, state.players.size)
        assertTrue(state.players.all { it.hand.size == 26 })
        assertTrue(
            state.players.flatMap { it.hand }
                .filter { it.suit == Suit.SPADES }
                .all { it.isTrump }
        )

        val leadCard = state.players[0].hand.first { it.suit != Suit.SPADES }
        val afterFirst = engine.playCard(state, leadCard)
        assertEquals(1, afterFirst.currentTrick.size)
        val followerHand = afterFirst.players[afterFirst.currentPlayerIndex].hand
        val secondCard = followerHand.first { engine.isLegalMove(afterFirst, it) }
        val afterSecond = engine.playCard(afterFirst, secondCard)
        assertTrue(afterSecond.currentTrick.isEmpty())
        assertEquals(1, afterSecond.players.sumOf { it.tricksWon })
    }

    @Test
    fun noTrumpDisablesTrumpBeats() {
        val lowClub = Card("c6", Suit.CLUBS, Rank.SIX, isTrump = false)
        val highHeart = Card("hA", Suit.HEARTS, Rank.ACE, isTrump = false)
        assertFalse(lowClub.beats(highHeart, trumpSuit = Suit.CLUBS, noTrump = true))
        assertTrue(
            Card("hA2", Suit.HEARTS, Rank.ACE, isTrump = false).beats(
                Card("hK", Suit.HEARTS, Rank.KING, isTrump = false),
                trumpSuit = Suit.CLUBS,
                noTrump = true
            )
        )
    }
}
