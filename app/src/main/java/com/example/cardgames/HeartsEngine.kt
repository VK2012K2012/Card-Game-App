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
    val trickNumber: Int = 1,
    val message: String,
    val isGameOver: Boolean = false,
    val winnerName: String? = null,
    val shotTheMoonPlayer: String? = null,
)

class HeartsEngine {
    fun startGame(playerNames: List<String>, seed: Long? = null): HeartsGameState {
        val count = playerNames.size.coerceIn(3, 4)
        val deck = GameDeck.standard52(seed).toMutableList()
        if (count == 3) {
            // Classic 3-player Hearts removes 2♦ so 2♣ is guaranteed to be dealt evenly (17 each)
            deck.removeAll { it.suit == Suit.DIAMONDS && it.rank == Rank.TWO }
        }
        val cardsPerPlayer = deck.size / count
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
            trickNumber = 1,
            message = "${players[startIndex].name} leads with 2♣. Avoid Hearts and Q♠!",
        )
    }

    fun isLegalMove(state: HeartsGameState, card: Card): Boolean {
        if (state.isGameOver) return false
        val hand = state.players[state.currentPlayerIndex].hand
        if (hand.none { it.id == card.id }) return false

        // First card of the entire round must be 2♣ if the player holds it
        if (state.trickNumber == 1 && state.currentTrick.isEmpty()) {
            val hasTwoOfClubs = hand.any { it.suit == Suit.CLUBS && it.rank == Rank.TWO }
            if (hasTwoOfClubs) {
                return card.suit == Suit.CLUBS && card.rank == Rank.TWO
            }
        }

        val lead = state.leadSuit
        if (lead != null) {
            if (hand.any { it.suit == lead }) {
                return card.suit == lead
            }
            // No point cards allowed on trick 1 unless hand contains only point cards
            if (state.trickNumber == 1 && isPointCard(card) && hand.any { !isPointCard(it) }) {
                return false
            }
            return true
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

        var moonShooter: String? = null
        val finalPlayers = if (gameOver) {
            val moonIndex = updatedPlayers.indexOfFirst { it.score == 26 }
            if (moonIndex >= 0) {
                moonShooter = updatedPlayers[moonIndex].name
                updatedPlayers.mapIndexed { i, p ->
                    p.copy(score = if (i == moonIndex) 0 else 26)
                }
            } else {
                updatedPlayers
            }
        } else {
            updatedPlayers
        }
        val overallWinner = if (gameOver) finalPlayers.minBy { it.score }.name else null

        return HeartsGameState(
            players = finalPlayers,
            currentPlayerIndex = winnerPlay.playerIndex,
            leadSuit = null,
            currentTrick = emptyList(),
            heartsBroken = broken,
            trickNumber = state.trickNumber + 1,
            message = when {
                gameOver && moonShooter != null -> "$moonShooter shot the moon! $overallWinner wins with 0 pts."
                gameOver -> "Round over! $overallWinner wins with the fewest points."
                else -> "${winner.name} takes the trick (+$trickPoints pts) and leads next."
            },
            isGameOver = gameOver,
            winnerName = overallWinner,
            shotTheMoonPlayer = moonShooter,
        )
    }

    private fun isPointCard(card: Card): Boolean =
        card.suit == Suit.HEARTS || (card.suit == Suit.SPADES && card.rank == Rank.QUEEN)
}
