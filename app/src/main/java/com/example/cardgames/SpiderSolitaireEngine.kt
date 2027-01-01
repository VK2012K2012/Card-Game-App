package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

data class SpiderSnapshot(
    val tableau: List<List<Card>>,
    val stock: List<Card>,
    val completedRuns: Int,
    val moves: Int,
)

data class SpiderState(
    val tableau: List<List<Card>>,
    val stock: List<Card>,
    val completedRuns: Int = 0,
    val moves: Int = 0,
    val undoStack: List<SpiderSnapshot> = emptyList(),
    val isGameOver: Boolean = false,
    val message: String = "Build 8 complete King-to-Ace runs of spades.",
) {
    val dealsRemaining: Int get() = stock.size / 10
    val canUndo: Boolean get() = undoStack.isNotEmpty()
}

class SpiderSolitaireEngine {
    private fun rankNumber(rank: Rank): Int = if (rank == Rank.ACE) 1 else rank.value

    fun startGame(seed: Long? = null): SpiderState {
        // Classic 1-suit Spider: 8 complete runs of Spades (104 cards total)
        val deck = buildList {
            repeat(8) { copyIdx ->
                Rank.entries.forEach { rank ->
                    add(
                        Card(
                            id = "SPIDER_${copyIdx}_${rank.name}",
                            suit = Suit.SPADES,
                            rank = rank,
                            isFaceUp = false,
                        ),
                    )
                }
            }
        }.toMutableList()
        if (seed == null) deck.shuffle() else deck.shuffle(java.util.Random(seed))

        val columns = MutableList(10) { mutableListOf<Card>() }
        var cursor = 0
        for (col in 0 until 10) {
            val count = if (col < 4) 6 else 5
            for (row in 0 until count) {
                val card = deck[cursor++].copy(isFaceUp = row == count - 1)
                columns[col].add(card)
            }
        }
        val stock = deck.drop(cursor).map { it.copy(isFaceUp = false) }
        return SpiderState(
            tableau = columns.map { it.toList() },
            stock = stock,
            completedRuns = 0,
            moves = 0,
            message = "Tap stock to deal 10 cards or move descending runs.",
        )
    }

    private fun snapshotOf(state: SpiderState) = SpiderSnapshot(
        tableau = state.tableau.map { it.toList() },
        stock = state.stock.toList(),
        completedRuns = state.completedRuns,
        moves = state.moves,
    )

    fun movableRunStart(column: List<Card>, index: Int): Boolean {
        if (index !in column.indices || !column[index].isFaceUp) return false
        for (i in index until column.lastIndex) {
            val curr = column[i]
            val next = column[i + 1]
            if (!next.isFaceUp || rankNumber(next.rank) != rankNumber(curr.rank) - 1) {
                return false
            }
        }
        return true
    }

    fun moveRun(state: SpiderState, fromCol: Int, startIndex: Int, toCol: Int): SpiderState {
        if (state.isGameOver || fromCol == toCol) return state
        if (fromCol !in state.tableau.indices || toCol !in state.tableau.indices) return state
        val source = state.tableau[fromCol]
        if (!movableRunStart(source, startIndex)) return state
        val moving = source.subList(startIndex, source.size)
        val target = state.tableau[toCol]
        val canDrop = target.isEmpty() || rankNumber(moving.first().rank) == rankNumber(target.last().rank) - 1
        if (!canDrop) return state

        val newTableau = state.tableau.map { it.toMutableList() }.toMutableList()
        val remainingSource = source.take(startIndex).toMutableList()
        if (remainingSource.isNotEmpty() && !remainingSource.last().isFaceUp) {
            remainingSource[remainingSource.lastIndex] = remainingSource.last().copy(isFaceUp = true)
        }
        newTableau[fromCol] = remainingSource
        newTableau[toCol].addAll(moving)

        var completed = state.completedRuns
        val destCol = newTableau[toCol]
        if (destCol.size >= 13) {
            val tail = destCol.takeLast(13)
            val isFullRun = tail.all { it.isFaceUp } &&
                rankNumber(tail.first().rank) == 13 &&
                (0 until 12).all { i -> rankNumber(tail[i].rank) - 1 == rankNumber(tail[i + 1].rank) }
            if (isFullRun) {
                repeat(13) { destCol.removeAt(destCol.lastIndex) }
                if (destCol.isNotEmpty() && !destCol.last().isFaceUp) {
                    destCol[destCol.lastIndex] = destCol.last().copy(isFaceUp = true)
                }
                completed += 1
            }
        }

        val won = completed >= 8
        return state.copy(
            tableau = newTableau.map { it.toList() },
            completedRuns = completed,
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            isGameOver = won,
            message = if (won) {
                "Victory! All 8 runs completed."
            } else if (completed > state.completedRuns) {
                "Completed run $completed of 8!"
            } else {
                "Moved ${moving.size} card(s) to column ${toCol + 1}."
            },
        )
    }

    fun dealRow(state: SpiderState): SpiderState {
        if (state.isGameOver || state.stock.size < 10) return state
        val newTableau = state.tableau.mapIndexed { col, list ->
            list + state.stock[col].copy(isFaceUp = true)
        }
        return state.copy(
            tableau = newTableau,
            stock = state.stock.drop(10),
            moves = state.moves + 1,
            undoStack = state.undoStack + snapshotOf(state),
            message = "Dealt a new row of 10 cards.",
        )
    }

    fun undo(state: SpiderState): SpiderState {
        val last = state.undoStack.lastOrNull() ?: return state
        return state.copy(
            tableau = last.tableau,
            stock = last.stock,
            completedRuns = last.completedRuns,
            moves = last.moves,
            undoStack = state.undoStack.dropLast(1),
            isGameOver = false,
            message = "Undid last move.",
        )
    }
}
