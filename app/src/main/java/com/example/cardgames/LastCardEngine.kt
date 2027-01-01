package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

data class LastCardPlayer(
    val name: String,
    val hand: List<Card>,
)

data class LastCardState(
    val players: List<LastCardPlayer>,
    val drawPile: List<Card>,
    val discardPile: List<Card>,
    val currentPlayerIndex: Int,
    val direction: Int = 1,
    val activeSuit: Suit,
    val pendingDrawPenalty: Int = 0,
    val winnerIndex: Int? = null,
    val message: String = "",
) {
    val isGameOver: Boolean get() = winnerIndex != null
    val topCard: Card get() = discardPile.last()
}

/**
 * Fast Uno-style shedding game using a standard 52-card deck:
 * - 8: Wild (choose any suit)
 * - 2: Draw Two (stackable)
 * - 7: Reverse direction
 * - A: Skip next player
 */
class LastCardEngine {
    fun startGame(playerNames: List<String>, seed: Long? = null): LastCardState {
        require(playerNames.size in 2..4) { "Last Card supports 2 to 4 players." }
        val deck = GameDeck.standard52(seed).toMutableList()
        val players = playerNames.map { LastCardPlayer(it, emptyList()) }.toMutableList()
        repeat(7) {
            players.indices.forEach { idx ->
                players[idx] = players[idx].copy(hand = players[idx].hand + deck.removeAt(0))
            }
        }
        val starterIdx = deck.indexOfFirst { it.rank !in setOf(Rank.TWO, Rank.SEVEN, Rank.EIGHT, Rank.ACE) }
            .coerceAtLeast(0)
        val starter = deck.removeAt(starterIdx)
        return LastCardState(
            players = players,
            drawPile = deck,
            discardPile = listOf(starter),
            currentPlayerIndex = 0,
            activeSuit = starter.suit,
            message = "${players[0].name}'s turn · match ${starter.suit.symbol} or ${starter.rank.label}.",
        )
    }

    fun canPlay(state: LastCardState, card: Card): Boolean {
        if (state.isGameOver) return false
        val hand = state.players.getOrNull(state.currentPlayerIndex)?.hand ?: return false
        if (hand.none { it.id == card.id }) return false
        if (state.pendingDrawPenalty > 0) {
            return card.rank == Rank.TWO
        }
        return card.rank == Rank.EIGHT || card.suit == state.activeSuit || card.rank == state.topCard.rank
    }

    fun playCard(state: LastCardState, card: Card, declaredSuit: Suit? = null): LastCardState {
        if (!canPlay(state, card)) return state.copy(message = "Card cannot be played right now.")
        if (card.rank == Rank.EIGHT && declaredSuit == null) {
            return state.copy(message = "Select a suit for the wild 8.")
        }
        val idx = state.currentPlayerIndex
        val player = state.players[idx]
        val newHand = player.hand.filterNot { it.id == card.id }
        val updatedPlayers = state.players.toMutableList()
        updatedPlayers[idx] = player.copy(hand = newHand)

        if (newHand.isEmpty()) {
            return state.copy(
                players = updatedPlayers,
                discardPile = state.discardPile + card,
                activeSuit = declaredSuit ?: card.suit,
                winnerIndex = idx,
                pendingDrawPenalty = 0,
                message = "${player.name} wins Last Card!",
            )
        }

        val newDirection = if (card.rank == Rank.SEVEN) -state.direction else state.direction
        val newPenalty = if (card.rank == Rank.TWO) state.pendingDrawPenalty + 2 else 0
        val steps = if (card.rank == Rank.ACE) 2 else 1
        val nextIdx = advance(idx, newDirection, state.players.size, steps)
        val nextSuit = if (card.rank == Rank.EIGHT) declaredSuit ?: return state else card.suit
        val effectText = when (card.rank) {
            Rank.TWO -> " (+$newPenalty draw!)"
            Rank.SEVEN -> " (reversed!)"
            Rank.ACE -> " (skipped!)"
            Rank.EIGHT -> " (suit -> ${nextSuit.symbol})"
            else -> ""
        }
        return state.copy(
            players = updatedPlayers,
            discardPile = state.discardPile + card,
            currentPlayerIndex = nextIdx,
            direction = newDirection,
            activeSuit = nextSuit,
            pendingDrawPenalty = newPenalty,
            message = "${player.name} played ${card.rank.label}${card.suit.symbol}$effectText · ${updatedPlayers[nextIdx].name}'s turn.",
        )
    }

    fun draw(state: LastCardState): LastCardState {
        if (state.isGameOver) return state
        val count = if (state.pendingDrawPenalty > 0) state.pendingDrawPenalty else 1
        var pile = state.drawPile
        var discard = state.discardPile
        val drawn = mutableListOf<Card>()
        repeat(count) {
            if (pile.isEmpty() && discard.size > 1) {
                val top = discard.last()
                pile = discard.dropLast(1).shuffled()
                discard = listOf(top)
            }
            if (pile.isNotEmpty()) {
                drawn.add(pile.first())
                pile = pile.drop(1)
            }
        }
        val idx = state.currentPlayerIndex
        val player = state.players[idx]
        val updatedPlayers = state.players.toMutableList()
        updatedPlayers[idx] = player.copy(hand = player.hand + drawn)
        val nextIdx = advance(idx, state.direction, state.players.size, 1)
        return state.copy(
            players = updatedPlayers,
            drawPile = pile,
            discardPile = discard,
            currentPlayerIndex = nextIdx,
            pendingDrawPenalty = 0,
            message = "${player.name} drew ${drawn.size} card(s) · ${updatedPlayers[nextIdx].name}'s turn.",
        )
    }

    private fun advance(current: Int, direction: Int, size: Int, steps: Int): Int {
        var idx = current
        repeat(steps) {
            idx = (idx + direction + size) % size
        }
        return idx
    }
}
