package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

data class HeartsPlayer(
    val name: String,
    val hand: List<Card>,
    val score: Int = 0,
)

data class HeartsTrickPlay(
    val playerIndex: Int,
    val card: Card,
)

data class HeartsGameState(
    val players: List<HeartsPlayer>,
    val currentPlayerIndex: Int,
    val leadSuit: Suit? = null,
    val currentTrick: List<HeartsTrickPlay> = emptyList(),
    val heartsBroken: Boolean = false,
    val message: String,
    val isGameOver: Boolean = false,
    val winnerName: String? = null,
)

class HeartsEngine {
    fun startGame(playerNames: List<String>): HeartsGameState {
        val count = playerNames.size.coerceIn(3, 4)
        val deck = GameDeck.standard52().shuffled().toMutableList()
        val cardsPerPlayer = if (count == 3) 17 else 13
        val players = playerNames.take(count).map { name ->
            val hand = deck.take(cardsPerPlayer)
                .sortedWith(compareBy<Card>({ it.suit.ordinal }, { it.rank.value }))
            repeat(cardsPerPlayer) { if (deck.isNotEmpty()) deck.removeAt(0) }
            HeartsPlayer(name = name, hand = hand)
        }
        val startIndex = players.indexOfFirst { p ->
            p.hand.any { it.suit == Suit.CLUBS && it.rank == Rank.TWO }
        }.coerceAtLeast(0)
        return HeartsGameState(
            players = players,
            currentPlayerIndex = startIndex,
            message = "${players[startIndex].name} leads the first trick. Avoid Hearts and Q♠!",
        )
    }

    fun isLegalMove(state: HeartsGameState, card: Card): Boolean {
        if (state.isGameOver) return false
        val hand = state.players[state.currentPlayerIndex].hand
        if (hand.none { it.id == card.id }) return false
        val lead = state.leadSuit
        if (lead != null) {
            return if (hand.any { it.suit == lead }) card.suit == lead else true
        }
        if (!state.heartsBroken && card.suit == Suit.HEARTS && hand.any { it.suit != Suit.HEARTS }) {
            return false
        }
        return true
    }

    fun playCard(state: HeartsGameState, card: Card): HeartsGameState {
        if (!isLegalMove(state, card)) return state
        val idx = state.currentPlayerIndex
        val updatedPlayers = state.players.toMutableList()
        val player = updatedPlayers[idx]
        updatedPlayers[idx] = player.copy(hand = player.hand.filterNot { it.id == card.id })

        val lead = state.leadSuit ?: card.suit
        val trick = state.currentTrick + HeartsTrickPlay(idx, card)
        val broken = state.heartsBroken || card.suit == Suit.HEARTS

        if (trick.size < state.players.size) {
            val nextIdx = (idx + 1) % state.players.size
            return state.copy(
                players = updatedPlayers,
                currentPlayerIndex = nextIdx,
                leadSuit = lead,
                currentTrick = trick,
                heartsBroken = broken,
                message = "${updatedPlayers[nextIdx].name}'s turn to follow ${lead.symbol} ${lead.suitName}.",
            )
        }

        val winnerPlay = trick.filter { it.card.suit == lead }.maxBy { it.card.rank.value }
        val trickPoints = trick.sumOf { play ->
            when {
                play.card.suit == Suit.SPADES && play.card.rank == Rank.QUEEN -> 13
                play.card.suit == Suit.HEARTS -> 1
                else -> 0
            }
        }
        val winner = updatedPlayers[winnerPlay.playerIndex]
        updatedPlayers[winnerPlay.playerIndex] = winner.copy(score = winner.score + trickPoints)
        val gameOver = updatedPlayers.all { it.hand.isEmpty() }
        val overallWinner = if (gameOver) updatedPlayers.minBy { it.score }.name else null

        return HeartsGameState(
            players = updatedPlayers,
            currentPlayerIndex = winnerPlay.playerIndex,
            leadSuit = null,
            currentTrick = emptyList(),
            heartsBroken = broken,
            message = if (gameOver) {
                "Round over! $overallWinner wins with the fewest points."
            } else {
                "${winner.name} takes the trick (+$trickPoints pts) and leads next."
            },
            isGameOver = gameOver,
            winnerName = overallWinner,
        )
    }
}
