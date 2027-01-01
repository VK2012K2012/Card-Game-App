package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank

data class RummyState(
    val deck: List<Card>,
    val discard: List<Card>,
    val hands: List<List<Card>>, // index 0 = player, index 1 = bot
    val scores: List<Int> = listOf(0, 0),
    val currentTurn: Int = 0,
    val hasDrawn: Boolean = false,
    val isGameOver: Boolean = false,
    val targetScore: Int = 500,
    val message: String = "Draw from deck or discard pile to form sets/runs.",
)

/**
 * Clean offline 2-player Rummy 500 engine (52-card deck).
 * Supports drawing, discarding, automatic meld scoring (3+ same rank or 3+ same-suit run), and bot opponent.
 */
class RummyEngine {
    fun cardPoints(card: Card): Int = when (card.rank) {
        Rank.ACE -> 15
        Rank.TEN, Rank.JACK, Rank.QUEEN, Rank.KING -> 10
        else -> 5
    }

    fun startGame(seed: Long? = null, scores: List<Int> = listOf(0, 0)): RummyState {
        val deck = GameDeck.standard52(seed).map { it.copy(isFaceUp = true) }.toMutableList()
        val p0 = deck.take(7)
        val p1 = deck.drop(7).take(7)
        val discard = listOf(deck[14])
        return RummyState(
            deck = deck.drop(15),
            discard = discard,
            hands = listOf(p0, p1),
            scores = scores,
            currentTurn = 0,
            hasDrawn = false,
            message = "Draw a card, then discard one.",
        )
    }

    private fun replenishIfNeeded(state: RummyState): Pair<List<Card>, List<Card>> {
        if (state.deck.isNotEmpty() || state.discard.size <= 1) return state.deck to state.discard
        val top = state.discard.last()
        val reshuffled = state.discard.dropLast(1).shuffled()
        return reshuffled to listOf(top)
    }

    fun drawFromDeck(state: RummyState): RummyState {
        if (state.isGameOver || state.hasDrawn) return state
        val (deck, discard) = replenishIfNeeded(state)
        if (deck.isEmpty()) return state
        val drawn = deck.first()
        val hands = state.hands.map { it.toMutableList() }
        hands[state.currentTurn].add(drawn)
        return state.copy(
            deck = deck.drop(1),
            discard = discard,
            hands = hands.map { it.toList() },
            hasDrawn = true,
            message = "Drew ${drawn.rank.label}${drawn.suit.symbol}. Choose a card to discard.",
        )
    }

    fun drawFromDiscard(state: RummyState): RummyState {
        if (state.isGameOver || state.hasDrawn || state.discard.isEmpty()) return state
        val drawn = state.discard.last()
        val hands = state.hands.map { it.toMutableList() }
        hands[state.currentTurn].add(drawn)
        return state.copy(
            discard = state.discard.dropLast(1),
            hands = hands.map { it.toList() },
            hasDrawn = true,
            message = "Took ${drawn.rank.label}${drawn.suit.symbol} from discard.",
        )
    }

    fun findMeldScore(hand: List<Card>): Int {
        var score = 0
        // Sets of 3+ same rank
        hand.groupBy { it.rank }.values.filter { it.size >= 3 }.forEach { group ->
            score += group.sumOf { cardPoints(it) }
        }
        // Runs of 3+ consecutive ranks in same suit
        hand.groupBy { it.suit }.values.forEach { suitCards ->
            val sorted = suitCards.sortedBy { it.rank.value }.distinctBy { it.rank.value }
            var run = mutableListOf<Card>()
            for (c in sorted) {
                if (run.isEmpty() || c.rank.value == run.last().rank.value + 1) {
                    run.add(c)
                } else {
                    if (run.size >= 3) score += run.sumOf { cardPoints(it) }
                    run = mutableListOf(c)
                }
            }
            if (run.size >= 3) score += run.sumOf { cardPoints(it) }
        }
        return score
    }

    fun discard(state: RummyState, card: Card): RummyState {
        if (state.isGameOver || !state.hasDrawn) return state
        val p = state.currentTurn
        val hands = state.hands.map { it.toMutableList() }
        if (!hands[p].remove(card)) return state

        val meldPts = findMeldScore(hands[p])
        val nextScores = state.scores.toMutableList()
        if (hands[p].isEmpty() || meldPts >= 60) {
            nextScores[p] += meldPts.coerceAtLeast(25)
            val won = nextScores[p] >= state.targetScore
            if (won) {
                return state.copy(
                    hands = hands.map { it.toList() },
                    discard = state.discard + card,
                    scores = nextScores,
                    hasDrawn = false,
                    isGameOver = true,
                    message = "${if (p == 0) "You" else "Bot"} won Rummy 500!",
                )
            }
            // Start next hand cleanly instead of giving infinite turns with the same meld
            return startGame(scores = nextScores).copy(
                message = "${if (p == 0) "You" else "Bot"} scored +${meldPts.coerceAtLeast(25)} meld pts! New hand dealt.",
            )
        }
        return state.copy(
            hands = hands.map { it.toList() },
            discard = state.discard + card,
            currentTurn = 1 - p,
            hasDrawn = false,
            message = "Discarded ${card.rank.label}${card.suit.symbol}.",
        )
    }

    fun botStep(state: RummyState): RummyState {
        if (state.isGameOver || state.currentTurn != 1) return state
        val drawn = if (state.deck.isNotEmpty() || state.discard.size > 1) {
            drawFromDeck(state)
        } else {
            drawFromDiscard(state)
        }
        if (!drawn.hasDrawn) return drawn
        val drop = drawn.hands[1].minByOrNull { cardPoints(it) } ?: return drawn
        return discard(drawn, drop)
    }
}
