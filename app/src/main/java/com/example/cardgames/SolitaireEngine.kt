package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

data class SolitaireState(
    val tableau: List<List<Card>>,
    val foundations: Map<Suit, List<Card>>,
    val stock: List<Card>,
    val waste: List<Card>,
    val drawCount: Int = 1,
    val moves: Int = 0,
    val undoStack: List<SolitaireSnapshot> = emptyList(),
    val isGameOver: Boolean = false,
    val message: String = "Move cards to build 4 Ace-to-King foundations.",
) {
    val foundationCardCount: Int get() = foundations.values.sumOf { it.size }
    val canUndo: Boolean get() = undoStack.isNotEmpty()
}

data class SolitaireSnapshot(
    val tableau: List<List<Card>>,
    val foundations: Map<Suit, List<Card>>,
    val stock: List<Card>,
    val waste: List<Card>,
    val moves: Int,
)

class SolitaireEngine {
    fun startGame(drawCount: Int = 1, seed: Long? = null): SolitaireState {
        val deck = GameDeck.standard52(seed).toMutableList()
        val columns = MutableList(7) { mutableListOf<Card>() }
        for (col in 0 until 7) {
            for (row in 0..col) {
                val card = deck.removeAt(0).copy(isFaceUp = row == col)
                columns[col].add(card)
            }
        }
        val stock = deck.map { it.copy(isFaceUp = false) }
        return SolitaireState(
            tableau = columns.map { it.toList() },
            foundations = Suit.entries.associateWith { emptyList() },
            stock = stock,
            waste = emptyList(),
            drawCount = drawCount.coerceIn(1, 3),
            moves = 0,
            message = "Tap stock to draw, or move cards into alternating colors.",
        )
    }

    fun solitaireRank(rank: Rank): Int = if (rank == Rank.ACE) 1 else rank.value

    fun drawFromStock(state: SolitaireState): SolitaireState {
        if (state.isGameOver) return state
        val snapshot = snapshotOf(state)
        if (state.stock.isEmpty()) {
            if (state.waste.isEmpty()) return state
            val recycled = state.waste.reversed().map { it.copy(isFaceUp = false) }
            return state.copy(
                stock = recycled,
                waste = emptyList(),
                moves = state.moves + 1,
                undoStack = state.undoStack + snapshot,
                message = "Stock recycled.",
            )
        }
        val takeCount = state.drawCount.coerceAtMost(state.stock.size)
        val drawn = state.stock.take(takeCount).map { it.copy(isFaceUp = true) }
        return state.copy(
            stock = state.stock.drop(takeCount),
            waste = state.waste + drawn,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshot,
            message = "Drew ${drawn.size} card(s).",
        )
    }

    fun canPlaceOnFoundation(state: SolitaireState, card: Card): Boolean {
        val pile = state.foundations[card.suit].orEmpty()
        val expectedRank = if (pile.isEmpty()) 1 else solitaireRank(pile.last().rank) + 1
        return solitaireRank(card.rank) == expectedRank
    }

    fun canPlaceOnTableau(column: List<Card>, movingTop: Card): Boolean {
        if (column.isEmpty()) return movingTop.rank == Rank.KING
        val target = column.last()
        return target.isFaceUp &&
            target.suit.isRed != movingTop.suit.isRed &&
            solitaireRank(movingTop.rank) == solitaireRank(target.rank) - 1
    }

    fun moveWasteToFoundation(state: SolitaireState): SolitaireState {
        val card = state.waste.lastOrNull() ?: return state
        if (!canPlaceOnFoundation(state, card)) return state
        val updatedFoundations = state.foundations.toMutableMap()
        updatedFoundations[card.suit] = updatedFoundations[card.suit].orEmpty() + card
        val next = state.copy(
            waste = state.waste.dropLast(1),
            foundations = updatedFoundations,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${card.rank.label}${card.suit.symbol} to foundation.",
        )
        return checkWin(next)
    }

    fun moveWasteToTableau(state: SolitaireState, targetColumn: Int): SolitaireState {
        if (targetColumn !in state.tableau.indices) return state
        val card = state.waste.lastOrNull() ?: return state
        val target = state.tableau[targetColumn]
        if (!canPlaceOnTableau(target, card)) return state
        val updatedTableau = state.tableau.toMutableList()
        updatedTableau[targetColumn] = target + card.copy(isFaceUp = true)
        return state.copy(
            tableau = updatedTableau,
            waste = state.waste.dropLast(1),
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${card.rank.label}${card.suit.symbol} to column ${targetColumn + 1}.",
        )
    }

    fun moveTableauToFoundation(state: SolitaireState, sourceColumn: Int): SolitaireState {
        if (sourceColumn !in state.tableau.indices) return state
        val source = state.tableau[sourceColumn]
        val card = source.lastOrNull() ?: return state
        if (!card.isFaceUp || !canPlaceOnFoundation(state, card)) return state
        val updatedSource = flipTopIfFaceDown(source.dropLast(1))
        val updatedTableau = state.tableau.toMutableList()
        updatedTableau[sourceColumn] = updatedSource
        val updatedFoundations = state.foundations.toMutableMap()
        updatedFoundations[card.suit] = updatedFoundations[card.suit].orEmpty() + card
        val next = state.copy(
            tableau = updatedTableau,
            foundations = updatedFoundations,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${card.rank.label}${card.suit.symbol} to foundation.",
        )
        return checkWin(next)
    }

    fun moveTableauStack(
        state: SolitaireState,
        sourceColumn: Int,
        startIndex: Int,
        targetColumn: Int,
    ): SolitaireState {
        if (sourceColumn !in state.tableau.indices || targetColumn !in state.tableau.indices) return state
        if (sourceColumn == targetColumn) return state
        val source = state.tableau[sourceColumn]
        if (startIndex !in source.indices || !source[startIndex].isFaceUp) return state
        val moving = source.subList(startIndex, source.size)
        val validRun = (0 until moving.lastIndex).all { i ->
            val a = moving[i]
            val b = moving[i + 1]
            a.isFaceUp && b.isFaceUp && a.suit.isRed != b.suit.isRed &&
                solitaireRank(b.rank) == solitaireRank(a.rank) - 1
        }
        if (!validRun) return state
        val target = state.tableau[targetColumn]
        if (!canPlaceOnTableau(target, moving.first())) return state
        val updatedTableau = state.tableau.toMutableList()
        updatedTableau[sourceColumn] = flipTopIfFaceDown(source.subList(0, startIndex))
        updatedTableau[targetColumn] = target + moving
        return state.copy(
            tableau = updatedTableau,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${moving.size} card(s) to column ${targetColumn + 1}.",
        )
    }

    fun undo(state: SolitaireState): SolitaireState {
        val last = state.undoStack.lastOrNull() ?: return state
        return state.copy(
            tableau = last.tableau,
            foundations = last.foundations,
            stock = last.stock,
            waste = last.waste,
            moves = last.moves,
            undoStack = state.undoStack.dropLast(1),
            isGameOver = false,
            message = "Undid last move.",
        )
    }

    private fun flipTopIfFaceDown(column: List<Card>): List<Card> {
        if (column.isEmpty() || column.last().isFaceUp) return column
        return column.dropLast(1) + column.last().copy(isFaceUp = true)
    }

    private fun snapshotOf(state: SolitaireState): SolitaireSnapshot = SolitaireSnapshot(
        tableau = state.tableau,
        foundations = state.foundations,
        stock = state.stock,
        waste = state.waste,
        moves = state.moves,
    )

    private fun checkWin(state: SolitaireState): SolitaireState =
        if (state.foundationCardCount == 52) {
            state.copy(isGameOver = true, message = "Solitaire complete in ${state.moves} moves!")
        } else {
            state
        }
}
