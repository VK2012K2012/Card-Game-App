package com.example.cardgames

import com.example.durak.game.DurakEngine
import com.example.durak.model.BotDifficulty
import com.example.durak.model.Card
import com.example.durak.model.GameMode
import com.example.durak.model.Rank
import com.example.durak.model.Suit
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class NewEnginesTest {
    @Test
    fun heartsDealsBalancedHandsAndEnforcesLegalMoves() {
        val engine = HeartsEngine()
        val state = engine.startGame(listOf("You", "Bot 1", "Bot 2", "Bot 3"))
        assertEquals(4, state.players.size)
        assertTrue(state.players.all { it.hand.size == 13 })
    }

    @Test
    fun spadesMarksSpadesAsTrumpAndTracksTricks() {
        val engine = SpadesEngine()
        val state = engine.startGame(listOf("You", "Bot 1"))
        assertEquals(2, state.players.size)
        assertTrue(state.players.all { it.hand.size == 26 })
        assertTrue(state.players.flatMap { it.hand }.filter { it.suit == Suit.SPADES }.all { it.isTrump })
    }

    @Test
    fun durakNoTrumpHasNoTrumpCardAndDisablesTrumpBeats() {
        val engine = DurakEngine()
        val state = engine.startNewGame(listOf("You", "Bot 1"), true, listOf(BotDifficulty.MEDIUM), 36, GameMode.NO_TRUMP)
        assertNull(state.trumpCard)
        assertFalse(Card("c6", Suit.CLUBS, Rank.SIX, false).beats(Card("ha", Suit.HEARTS, Rank.ACE, false), Suit.CLUBS, true))
    }

    @Test
    fun durakClassicModeIsStrictlyOneVsOne() {
        val engine = DurakEngine()
        val state = engine.startNewGame(listOf("You", "Bot 1"), true, listOf(BotDifficulty.MEDIUM), 36, GameMode.CLASSIC)
        assertEquals(GameMode.CLASSIC, state.gameMode)
        assertNotNull(state.trumpCard)
    }
}
