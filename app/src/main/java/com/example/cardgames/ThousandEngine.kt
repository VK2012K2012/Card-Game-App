package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

enum class ThousandPhase {
    BIDDING,
    PLAYING,
    ROUND_OVER,
    GAME_OVER,
}

data class ThousandState(
    val hands: List<List<Card>>, // 3 players
    val talon: List<Card>,
    val scores: List<Int> = listOf(0, 0, 0),
    val roundPoints: List<Int> = listOf(0, 0, 0),
    val currentBid: Int = 100,
    val bidderIndex: Int = 0,
    val trumpSuit: Suit? = null,
    val phase: ThousandPhase = ThousandPhase.BIDDING,
    val currentTurn: Int = 0,
    val currentTrick: List<Pair<Int, Card>> = emptyList(),
    val targetScore: Int = 1000,
    val message: String = "Place your bid or take the talon at 100.",
) {
    val isGameOver: Boolean get() = phase == ThousandPhase.GAME_OVER
}

/**
 * Classic 3-player Thousand (1000) engine (24-card deck: 9..A).
 * Accurate points: A=11, 10=10, K=4, Q=3, J=2, 9=0; marriages: Hearts=100, Diamonds=80, Clubs=60, Spades=40.
 */
class ThousandEngine {
    private val validRanks = listOf(Rank.NINE, Rank.TEN, Rank.JACK, Rank.QUEEN, Rank.KING, Rank.ACE)

    private fun buildDeck24(seed: Long? = null): MutableList<Card> {
        val deck = Suit.entries.flatMap { suit ->
            validRanks.map { rank ->
                Card(id = "TH_${suit.name}_${rank.name}", suit = suit, rank = rank, isFaceUp = true)
            }
        }.toMutableList()
        if (seed == null) deck.shuffle() else deck.shuffle(java.util.Random(seed))
        return deck
    }

    fun startGame(seed: Long? = null, scores: List<Int> = listOf(0, 0, 0)): ThousandState {
        val deck = buildDeck24(seed)
        val h0 = deck.take(7)
        val h1 = deck.drop(7).take(7)
        val h2 = deck.drop(14).take(7)
        val talon = deck.drop(21).take(3)
        return ThousandState(
            hands = listOf(h0, h1, h2),
            talon = talon,
            scores = scores,
            roundPoints = listOf(0, 0, 0),
            currentBid = 100,
            bidderIndex = 0,
            phase = ThousandPhase.BIDDING,
            currentTurn = 0,
            message = "Bid 100 / 110 / 120 to take the 3-card talon.",
        )
    }

    fun cardPoints(card: Card): Int = when (card.rank) {
        Rank.ACE -> 11
        Rank.TEN -> 10
        Rank.KING -> 4
        Rank.QUEEN -> 3
        Rank.JACK -> 2
        else -> 0
    }

    fun marriageValue(suit: Suit): Int = when (suit) {
        Suit.HEARTS -> 100
        Suit.DIAMONDS -> 80
        Suit.CLUBS -> 60
        Suit.SPADES -> 40
    }

    fun confirmBid(state: ThousandState, bid: Int, winner: Int = 0): ThousandState {
        if (state.phase != ThousandPhase.BIDDING) return state
        val hands = state.hands.map { it.toMutableList() }
        hands[winner].addAll(state.talon)
        // Winner discards 2 lowest cards (1 to each opponent) so everyone holds 8 cards
        val discarded = hands[winner].sortedBy { cardPoints(it) }.take(2)
        hands[winner].removeAll(discarded)
        val others = listOf(0, 1, 2).filter { it != winner }
        hands[others[0]].add(discarded[0])
        hands[others[1]].add(discarded[1])

        // Pick the highest-value marriage (Hearts=100, Diamonds=80, Clubs=60, Spades=40) to announce trump
        val roundPts = state.roundPoints.toMutableList()
        val autoTrump = listOf(Suit.HEARTS, Suit.DIAMONDS, Suit.CLUBS, Suit.SPADES).firstOrNull { suit ->
            val hand = hands[winner]
            hand.any { it.suit == suit && it.rank == Rank.KING } &&
                hand.any { it.suit == suit && it.rank == Rank.QUEEN }
        }
        if (autoTrump != null) {
            roundPts[winner] += marriageValue(autoTrump)
        }

        return state.copy(
            hands = hands.map { it.toList() },
            talon = emptyList(),
            currentBid = bid,
            bidderIndex = winner,
            trumpSuit = autoTrump,
            roundPoints = roundPts,
            phase = ThousandPhase.PLAYING,
            currentTurn = winner,
            message = "Bid set at $bid. ${autoTrump?.let { "Trump ${it.symbol}!" } ?: "No trump yet."}",
        )
    }

    fun passBid(state: ThousandState): ThousandState {
        if (state.phase != ThousandPhase.BIDDING) return state
        val botWinner = listOf(1, 2).maxByOrNull { idx -> state.hands[idx].sumOf { cardPoints(it) } } ?: 1
        return confirmBid(state, bid = 100, winner = botWinner)
            .copy(message = "You passed. Bot $botWinner took the talon at 100.")
    }

    fun playableCards(state: ThousandState, playerIndex: Int): List<Card> {
        val hand = state.hands.getOrNull(playerIndex) ?: return emptyList()
        val leadSuit = state.currentTrick.firstOrNull()?.second?.suit ?: return hand
        val matching = hand.filter { it.suit == leadSuit }
        return if (matching.isNotEmpty()) matching else hand
    }

    fun playCard(state: ThousandState, card: Card): ThousandState {
        if (state.phase != ThousandPhase.PLAYING) return state
        val p = state.currentTurn
        if (card !in playableCards(state, p)) return state

        val hands = state.hands.map { it.toMutableList() }
        hands[p].remove(card)
        val trick = state.currentTrick + (p to card)

        if (trick.size < 3) {
            return state.copy(
                hands = hands.map { it.toList() },
                currentTrick = trick,
                currentTurn = (p + 1) % 3,
                message = "Waiting for next card in trick...",
            )
        }

        val leadSuit = trick.first().second.suit
        val winningEntry = trick.maxByOrNull { (_, c) ->
            val base = when (c.rank) {
                Rank.ACE -> 6
                Rank.TEN -> 5
                Rank.KING -> 4
                Rank.QUEEN -> 3
                Rank.JACK -> 2
                else -> 1
            }
            when {
                c.suit == state.trumpSuit -> 100 + base
                c.suit == leadSuit -> 50 + base
                else -> base
            }
        } ?: trick.first()

        val winner = winningEntry.first
        val trickPts = trick.sumOf { cardPoints(it.second) }
        val newRoundPts = state.roundPoints.toMutableList()
        newRoundPts[winner] += trickPts

        val done = hands.all { it.isEmpty() }
        return if (!done) {
            state.copy(
                hands = hands.map { it.toList() },
                currentTrick = emptyList(),
                currentTurn = winner,
                roundPoints = newRoundPts,
                message = "${if (winner == 0) "You" else "Bot $winner"} took trick (+$trickPts).",
            )
        } else {
            val newScores = state.scores.toMutableList()
            for (i in 0..2) {
                if (i == state.bidderIndex) {
                    newScores[i] += if (newRoundPts[i] >= state.currentBid) state.currentBid else -state.currentBid
                } else {
                    newScores[i] += ((newRoundPts[i] + 2) / 5) * 5
                }
            }
            val finished = newScores.any { it >= state.targetScore }
            state.copy(
                hands = hands.map { it.toList() },
                currentTrick = emptyList(),
                scores = newScores,
                roundPoints = newRoundPts,
                phase = if (finished) ThousandPhase.GAME_OVER else ThousandPhase.ROUND_OVER,
                message = if (finished) {
                    "Game over! Scores: ${newScores.joinToString(" / ")}"
                } else {
                    "Round complete! Scores: ${newScores.joinToString(" / ")}"
                },
            )
        }
    }

    fun botStep(state: ThousandState): ThousandState {
        if (state.phase != ThousandPhase.PLAYING || state.currentTurn == 0) return state
        val options = playableCards(state, state.currentTurn)
        val pick = options.maxByOrNull { cardPoints(it) } ?: return state
        return playCard(state, pick)
    }
}
