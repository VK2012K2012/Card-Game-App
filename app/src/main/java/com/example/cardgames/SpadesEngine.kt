package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Suit

data class SpadesPlayer(
    val name: String,
    val hand: List<Card>,
    val tricksWon: Int = 0,
)

data class SpadesTrickPlay(
    val playerIndex: Int,
    val card: Card,
)

data class SpadesGameState(
    val players: List<SpadesPlayer>,
    val currentPlayerIndex: Int,
    val leadSuit: Suit? = null,
    val currentTrick: List<SpadesTrickPlay> = emptyList(),
    val spadesBroken: Boolean = false,
    val message: String,
    val isGameOver: Boolean = false,
    val winnerName: String? = null,
)

class SpadesEngine {
    fun startGame(playerNames: List<String>): SpadesGameState {
        val count = playerNames.size.coerceIn(2, 4)
        val deck = GameDeck.standard52().shuffled().toMutableList()
        val cardsPerPlayer = 52 / count
        val players = playerNames.take(count).map { name ->
            val hand = deck.take(cardsPerPlayer)
                .map { it.copy(isTrump = it.suit == Suit.SPADES) }
                .sortedWith(compareBy<Card>({ if (it.suit == Suit.SPADES) 1 else 0 }, { it.suit.ordinal }, { it.rank.value }))
            repeat(cardsPerPlayer) { if (deck.isNotEmpty()) deck.removeAt(0) }
            SpadesPlayer(name = name, hand = hand)
        }
        return SpadesGameState(
            players = players,
            currentPlayerIndex = 0,
            message = "${players[0].name} leads. Spades (♠) are always trump!",
        )
    }

    fun isLegalMove(state: SpadesGameState, card: Card): Boolean {
        if (state.isGameOver) return false
        val hand = state.players[state.currentPlayerIndex].hand
        if (hand.none { it.id == card.id }) return false
        val lead = state.leadSuit
        if (lead != null) {
            return if (hand.any { it.suit == lead }) card.suit == lead else true
        }
        if (!state.spadesBroken && card.suit == Suit.SPADES && hand.any { it.suit != Suit.SPADES }) {
            return false
        }
        return true
    }

    fun playCard(state: SpadesGameState, card: Card): SpadesGameState {
        if (!isLegalMove(state, card)) return state
        val idx = state.currentPlayerIndex
        val updatedPlayers = state.players.toMutableList()
        val player = updatedPlayers[idx]
        updatedPlayers[idx] = player.copy(hand = player.hand.filterNot { it.id == card.id })

        val lead = state.leadSuit ?: card.suit
        val trick = state.currentTrick + SpadesTrickPlay(idx, card)
        val broken = state.spadesBroken || card.suit == Suit.SPADES

        if (trick.size < state.players.size) {
            val nextIdx = (idx + 1) % state.players.size
            return state.copy(
                players = updatedPlayers,
                currentPlayerIndex = nextIdx,
                leadSuit = lead,
                currentTrick = trick,
                spadesBroken = broken,
                message = "${updatedPlayers[nextIdx].name}'s turn to follow ${lead.symbol} ${lead.suitName}.",
            )
        }

        val trumpPlays = trick.filter { it.card.suit == Suit.SPADES }
        val winnerPlay = if (trumpPlays.isNotEmpty()) {
            trumpPlays.maxBy { it.card.rank.value }
        } else {
            trick.filter { it.card.suit == lead }.maxBy { it.card.rank.value }
        }
        val winner = updatedPlayers[winnerPlay.playerIndex]
        updatedPlayers[winnerPlay.playerIndex] = winner.copy(tricksWon = winner.tricksWon + 1)
        val gameOver = updatedPlayers.all { it.hand.isEmpty() }
        val overallWinner = if (gameOver) updatedPlayers.maxBy { it.tricksWon }.name else null

        return SpadesGameState(
            players = updatedPlayers,
            currentPlayerIndex = winnerPlay.playerIndex,
            leadSuit = null,
            currentTrick = emptyList(),
            spadesBroken = broken,
            message = if (gameOver) {
                "Match complete! $overallWinner wins with ${updatedPlayers.maxOf { it.tricksWon }} tricks."
            } else {
                "${winner.name} wins the trick and leads next."
            },
            isGameOver = gameOver,
            winnerName = overallWinner,
        )
    }
}
