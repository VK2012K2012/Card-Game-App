package com.example.cardgames

import com.example.durak.model.Card

enum class PokerStreet {
    PREFLOP,
    FLOP,
    TURN,
    RIVER,
    SHOWDOWN,
}

data class TexasHoldemState(
    val deck: List<Card>,
    val playerHand: List<Card>,
    val botHand: List<Card>,
    val community: List<Card>,
    val pot: Int = 20,
    val chips: Int = 500,
    val botChips: Int = 500,
    val street: PokerStreet = PokerStreet.PREFLOP,
    val isGameOver: Boolean = false,
    val message: String = "Check, Bet 20, or Fold.",
)

/**
 * Clean offline heads-up Texas Hold'em Poker engine with hand-rank evaluator
 * (High Card through Four of a Kind / Straight Flush).
 */
class TexasHoldemEngine {
    fun startHand(seed: Long? = null, chips: Int = 500, botChips: Int = 500): TexasHoldemState {
        val deck = GameDeck.standard52(seed).map { it.copy(isFaceUp = true) }
        val blind = minOf(10, chips, botChips).coerceAtLeast(0)
        return TexasHoldemState(
            deck = deck.drop(4),
            playerHand = deck.take(2),
            botHand = deck.drop(2).take(2).map { it.copy(isFaceUp = false) },
            community = emptyList(),
            pot = blind * 2,
            chips = (chips - blind).coerceAtLeast(0),
            botChips = (botChips - blind).coerceAtLeast(0),
            street = PokerStreet.PREFLOP,
            message = "Pre-flop: Bet 20, Check, or Fold.",
        )
    }

    fun advance(state: TexasHoldemState, betAmount: Int = 0): TexasHoldemState {
        if (state.isGameOver) return state
        val actualBet = betAmount.coerceIn(0, minOf(state.chips, state.botChips))
        val nextChips = state.chips - actualBet
        val nextBotChips = state.botChips - actualBet
        val nextPot = state.pot + actualBet * 2

        return when (state.street) {
            PokerStreet.PREFLOP -> state.copy(
                deck = state.deck.drop(3),
                community = state.deck.take(3),
                pot = nextPot,
                chips = nextChips,
                botChips = nextBotChips,
                street = PokerStreet.FLOP,
                message = "Flop dealt! Bet, Check, or Fold.",
            )
            PokerStreet.FLOP -> state.copy(
                deck = state.deck.drop(1),
                community = state.community + state.deck.take(1),
                pot = nextPot,
                chips = nextChips,
                botChips = nextBotChips,
                street = PokerStreet.TURN,
                message = "Turn dealt! Bet, Check, or Fold.",
            )
            PokerStreet.TURN -> state.copy(
                deck = state.deck.drop(1),
                community = state.community + state.deck.take(1),
                pot = nextPot,
                chips = nextChips,
                botChips = nextBotChips,
                street = PokerStreet.RIVER,
                message = "River dealt! Final decision.",
            )
            PokerStreet.RIVER, PokerStreet.SHOWDOWN -> {
                val revealedBot = state.botHand.map { it.copy(isFaceUp = true) }
                val pScore = evaluateHand(state.playerHand + state.community)
                val bScore = evaluateHand(revealedBot + state.community)
                val (winChips, winBotChips, msg) = when {
                    pScore.first > bScore.first -> Triple(nextChips + nextPot, nextBotChips, "You win with ${pScore.second}!")
                    bScore.first > pScore.first -> Triple(nextChips, nextBotChips + nextPot, "Bot wins with ${bScore.second}.")
                    else -> Triple(nextChips + nextPot / 2, nextBotChips + (nextPot - nextPot / 2), "Split pot! Both have ${pScore.second}.")
                }
                state.copy(
                    botHand = revealedBot,
                    pot = 0,
                    chips = winChips,
                    botChips = winBotChips,
                    street = PokerStreet.SHOWDOWN,
                    isGameOver = true,
                    message = msg,
                )
            }
        }
    }

    fun fold(state: TexasHoldemState): TexasHoldemState = state.copy(
        botHand = state.botHand.map { it.copy(isFaceUp = true) },
        botChips = state.botChips + state.pot,
        pot = 0,
        street = PokerStreet.SHOWDOWN,
        isGameOver = true,
        message = "You folded. Bot takes the pot.",
    )

    private fun highestStraightHigh(ranks: List<Int>): Int? {
        val unique = ranks.distinct().toMutableList()
        if (14 in unique) unique.add(1) // Ace-low wheel (A-2-3-4-5)
        unique.sort()
        var best: Int? = null
        var runLen = 1
        for (i in 1 until unique.size) {
            if (unique[i] == unique[i - 1] + 1) {
                runLen += 1
                if (runLen >= 5) best = unique[i]
            } else {
                runLen = 1
            }
        }
        return best
    }

    fun evaluateHand(cards: List<Card>): Pair<Int, String> {
        val bySuit = cards.groupBy { it.suit }
        val flushCards = bySuit.values.firstOrNull { it.size >= 5 }
        val straightFlushHigh = flushCards?.let { highestStraightHigh(it.map { c -> c.rank.value }) }

        val byRank = cards.groupingBy { it.rank.value }.eachCount()
        val quads = byRank.filterValues { it == 4 }.keys.maxOrNull()
        val trips = byRank.filterValues { it == 3 }.keys.sortedDescending()
        val pairs = byRank.filterValues { it == 2 }.keys.sortedDescending()
        val straightHigh = highestStraightHigh(cards.map { it.rank.value })
        val highCard = cards.maxOfOrNull { it.rank.value } ?: 0

        return when {
            straightFlushHigh != null -> {
                val label = if (straightFlushHigh == 14) "Royal Flush" else "Straight Flush"
                (8_000_000 + straightFlushHigh) to label
            }
            quads != null -> {
                val kicker = cards.map { it.rank.value }.filter { it != quads }.maxOrNull() ?: 0
                (7_000_000 + quads * 100 + kicker) to "Four of a Kind"
            }
            trips.isNotEmpty() && (trips.size >= 2 || pairs.isNotEmpty()) -> {
                val topTrip = trips.first()
                val topPair = maxOf(trips.getOrNull(1) ?: 0, pairs.firstOrNull() ?: 0)
                (6_000_000 + topTrip * 100 + topPair) to "Full House"
            }
            flushCards != null -> {
                val top5 = flushCards.map { it.rank.value }.sortedDescending().take(5)
                val tieScore = top5.fold(0) { acc, v -> acc * 15 + v }
                (5_000_000 + tieScore) to "Flush"
            }
            straightHigh != null -> (4_000_000 + straightHigh) to "Straight"
            trips.isNotEmpty() -> {
                val topTrip = trips.first()
                val kicker = cards.map { it.rank.value }.filter { it != topTrip }.maxOrNull() ?: 0
                (3_000_000 + topTrip * 100 + kicker) to "Three of a Kind"
            }
            pairs.size >= 2 -> {
                val highPair = pairs[0]
                val lowPair = pairs[1]
                val kicker = cards.map { it.rank.value }.filter { it != highPair && it != lowPair }.maxOrNull() ?: 0
                (2_000_000 + highPair * 1000 + lowPair * 20 + kicker) to "Two Pair"
            }
            pairs.isNotEmpty() -> {
                val p = pairs.first()
                val kicker = cards.map { it.rank.value }.filter { it != p }.maxOrNull() ?: 0
                (1_000_000 + p * 100 + kicker) to "Pair"
            }
            else -> highCard to "High Card"
        }
    }
}
