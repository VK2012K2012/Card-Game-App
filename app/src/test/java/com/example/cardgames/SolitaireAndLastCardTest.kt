package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SolitaireAndLastCardTest {
    @Test
    fun solitaireDealsSevenColumnsAndRemainingStock() {
        val engine = SolitaireEngine()
        val state = engine.startGame(drawCount = 1, seed = 42L)
        assertEquals(7, state.tableau.size)
        assertEquals(28, state.tableau.sumOf { it.size })
        assertEquals(24, state.stock.size)
        assertEquals(0, state.waste.size)
        assertTrue(state.tableau.all { it.last().isFaceUp })
    }

    @Test
    fun solitaireDrawAndUndoRestoreState() {
        val engine = SolitaireEngine()
        val initial = engine.startGame(drawCount = 1, seed = 99L)
        val afterDraw = engine.drawFromStock(initial)
        assertEquals(23, afterDraw.stock.size)
        assertEquals(1, afterDraw.waste.size)
        assertTrue(afterDraw.canUndo)

        val undone = engine.undo(afterDraw)
        assertEquals(initial.stock.size, undone.stock.size)
        assertEquals(initial.waste.size, undone.waste.size)
        assertEquals(initial.moves, undone.moves)
    }

    @Test
    fun lastCardHandlesReverseSkipAndDrawTwoStack() {
        val engine = LastCardEngine()
        val p1 = LastCardPlayer("A", listOf(Card("h2", Suit.HEARTS, Rank.TWO), Card("h5", Suit.HEARTS, Rank.FIVE)))
        val p2 = LastCardPlayer("B", listOf(Card("c2", Suit.CLUBS, Rank.TWO), Card("c6", Suit.CLUBS, Rank.SIX)))
        val p3 = LastCardPlayer("C", listOf(Card("d9", Suit.DIAMONDS, Rank.NINE), Card("d7", Suit.DIAMONDS, Rank.SEVEN)))
        val state = LastCardState(
            players = listOf(p1, p2, p3),
            drawPile = GameDeck.standard52(7L).take(10),
            discardPile = listOf(Card("h4", Suit.HEARTS, Rank.FOUR)),
            currentPlayerIndex = 0,
            activeSuit = Suit.HEARTS,
        )
        val afterTwo = engine.playCard(state, p1.hand[0])
        assertEquals(2, afterTwo.pendingDrawPenalty)
        assertEquals(1, afterTwo.currentPlayerIndex)
        assertTrue(engine.canPlay(afterTwo, p2.hand[0]))
        assertFalse(engine.canPlay(afterTwo, p2.hand[1]))

        val afterStack = engine.playCard(afterTwo, p2.hand[0])
        assertEquals(4, afterStack.pendingDrawPenalty)
        assertEquals(2, afterStack.currentPlayerIndex)
    }
}
