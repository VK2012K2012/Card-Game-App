package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

data class FreeCellSnapshot(
    val cascades: List<List<Card>>,
    val freeCells: List<Card?>,
    val foundations: Map<Suit, List<Card>>,
    val moves: Int,
)

data class FreeCellState(
    val cascades: List<List<Card>>,
    val freeCells: List<Card?>,
    val foundations: Map<Suit, List<Card>>,
    val moves: Int = 0,
    val undoStack: List<FreeCellSnapshot> = emptyList(),
    val isGameOver: Boolean = false,
    val message: String = "Build 4 Ace-to-King suit foundations using free cells.",
) {
    val foundationCardCount: Int get() = foundations.values.sumOf { it.size }
    val canUndo: Boolean get() = undoStack.isNotEmpty()
}

class FreeCellEngine {
    fun startGame(seed: Long? = null): FreeCellState {
        val deck = GameDeck.standard52(seed).map { it.copy(isFaceUp = true) }
        val cascades = MutableList(8) { mutableListOf<Card>() }
        deck.forEachIndexed { index, card ->
            cascades[index % 8].add(card)
        }
        return FreeCellState(
            cascades = cascades.map { it.toList() },
            freeCells = List(4) { null },
            foundations = Suit.entries.associateWith { emptyList() },
            moves = 0,
            message = "All cards are open. Plan ahead with free cells.",
        )
    }

    private fun rankNumber(rank: Rank): Int = if (rank == Rank.ACE) 1 else rank.value

    fun canPlaceOnFoundation(state: FreeCellState, card: Card): Boolean {
        val pile = state.foundations[card.suit].orEmpty()
        val expected = if (pile.isEmpty()) 1 else rankNumber(pile.last().rank) + 1
        return rankNumber(card.rank) == expected
    }

    fun canPlaceOnCascade(column: List<Card>, card: Card): Boolean {
        if (column.isEmpty()) return true
        val top = column.last()
        return top.suit.isRed != card.suit.isRed &&
            rankNumber(card.rank) == rankNumber(top.rank) - 1
    }

    private fun snapshotOf(state: FreeCellState) = FreeCellSnapshot(
        cascades = state.cascades.map { it.toList() },
        freeCells = state.freeCells.toList(),
        foundations = state.foundations.mapValues { it.value.toList() },
        moves = state.moves,
    )

    private fun checkWin(state: FreeCellState): FreeCellState {
        return if (state.foundationCardCount >= 52) {
            state.copy(isGameOver = true, message = "Victory! All 52 cards placed.")
        } else {
            state
        }
    }

    fun moveCascadeToFoundation(state: FreeCellState, col: Int): FreeCellState {
        if (state.isGameOver || col !in state.cascades.indices) return state
        val card = state.cascades[col].lastOrNull() ?: return state
        if (!canPlaceOnFoundation(state, card)) return state
        val newCascades = state.cascades.toMutableList()
        newCascades[col] = state.cascades[col].dropLast(1)
        val newFoundations = state.foundations.toMutableMap()
        newFoundations[card.suit] = newFoundations[card.suit].orEmpty() + card
        return checkWin(
            state.copy(
                cascades = newCascades,
                foundations = newFoundations,
                moves = state.moves + 1,
                undoStack = state.undoStack + snapshotOf(state),
                message = "Moved ${card.rank.label}${card.suit.symbol} to foundation.",
            ),
        )
    }

    fun moveFreeCellToFoundation(state: FreeCellState, cellIndex: Int): FreeCellState {
        if (state.isGameOver || cellIndex !in state.freeCells.indices) return state
        val card = state.freeCells[cellIndex] ?: return state
        if (!canPlaceOnFoundation(state, card)) return state
        val newCells = state.freeCells.toMutableList()
        newCells[cellIndex] = null
        val newFoundations = state.foundations.toMutableMap()
        newFoundations[card.suit] = newFoundations[card.suit].orEmpty() + card
        return checkWin(
            state.copy(
                freeCells = newCells,
                foundations = newFoundations,
                moves = state.moves + 1,
                undoStack = state.undoStack + snapshotOf(state),
                message = "Moved ${card.rank.label}${card.suit.symbol} to foundation.",
            ),
        )
    }

    fun moveCascadeToFreeCell(state: FreeCellState, col: Int, cellIndex: Int? = null): FreeCellState {
        if (state.isGameOver || col !in state.cascades.indices) return state
        val card = state.cascades[col].lastOrNull() ?: return state
        val targetCell = if (cellIndex != null && cellIndex in state.freeCells.indices && state.freeCells[cellIndex] == null) {
            cellIndex
        } else {
            state.freeCells.indexOfFirst { it == null }
        }
        if (targetCell == -1) return state
        val newCascades = state.cascades.toMutableList()
        newCascades[col] = state.cascades[col].dropLast(1)
        val newCells = state.freeCells.toMutableList()
        newCells[targetCell] = card
        return state.copy(
            cascades = newCascades,
            freeCells = newCells,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${card.rank.label}${card.suit.symbol} to free cell.",
        )
    }

    fun moveCascadeToCascade(state: FreeCellState, fromCol: Int, toCol: Int): FreeCellState {
        if (state.isGameOver || fromCol == toCol) return state
        if (fromCol !in state.cascades.indices || toCol !in state.cascades.indices) return state
        val card = state.cascades[fromCol].lastOrNull() ?: return state
        if (!canPlaceOnCascade(state.cascades[toCol], card)) return state
        val newCascades = state.cascades.toMutableList()
        newCascades[fromCol] = state.cascades[fromCol].dropLast(1)
        newCascades[toCol] = state.cascades[toCol] + card
        return state.copy(
            cascades = newCascades,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${card.rank.label}${card.suit.symbol} to column ${toCol + 1}.",
        )
    }

    fun moveFreeCellToCascade(state: FreeCellState, cellIndex: Int, toCol: Int): FreeCellState {
        if (state.isGameOver || cellIndex !in state.freeCells.indices || toCol !in state.cascades.indices) return state
        val card = state.freeCells[cellIndex] ?: return state
        if (!canPlaceOnCascade(state.cascades[toCol], card)) return state
        val newCells = state.freeCells.toMutableList()
        newCells[cellIndex] = null
        val newCascades = state.cascades.toMutableList()
        newCascades[toCol] = state.cascades[toCol] + card
        return state.copy(
            freeCells = newCells,
            cascades = newCascades,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Moved ${card.rank.label}${card.suit.symbol} to column ${toCol + 1}.",
        )
    }

    fun autoMoveToFoundations(state: FreeCellState): FreeCellState {
        var current = state
        var movedAny = true
        while (movedAny && !current.isGameOver) {
            movedAny = false
            for (cell in current.freeCells.indices) {
                val card = current.freeCells[cell]
                if (card != null && canPlaceOnFoundation(current, card)) {
                    current = moveFreeCellToFoundation(current, cell)
                    movedAny = true
                    break
                }
            }
            if (!movedAny) {
                for (col in current.cascades.indices) {
                    val card = current.cascades[col].lastOrNull()
                    if (card != null && canPlaceOnFoundation(current, card)) {
                        current = moveCascadeToFoundation(current, col)
                        movedAny = true
                        break
                    }
                }
            }
        }
        return current
    }

    fun undo(state: FreeCellState): FreeCellState {
        val last = state.undoStack.lastOrNull() ?: return state
        return state.copy(
            cascades = last.cascades,
            freeCells = last.freeCells,
            foundations = last.foundations,
            moves = last.moves,
            undoStack = state.undoStack.dropLast(1),
            isGameOver = false,
            message = "Undid last move.",
        )
    }
}
