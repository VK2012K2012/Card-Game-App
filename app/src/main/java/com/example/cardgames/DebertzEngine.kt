package com.example.cardgames

import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit

enum class DebertzPhase {
    BIDDING,
    PLAYING,
    ROUND_OVER,
    GAME_OVER,
}

data class DebertzState(
    val deck: List<Card>,
    val hands: List<List<Card>>, // index 0 = player, index 1 = bot
    val trumpCard: Card?,
    val trumpSuit: Suit?,
    val phase: DebertzPhase = DebertzPhase.BIDDING,
    val currentTurn: Int = 0,
    val leadCard: Card? = null,
    val scores: List<Int> = listOf(0, 0),
    val roundPoints: List<Int> = listOf(0, 0),
    val targetScore: Int = 501,
    val tricksPlayed: Int = 0,
    val beloteDeclared: Set<Int> = emptySet(),
    val message: String = "Take the trump suit or pass.",
) {
    val isGameOver: Boolean get() = phase == DebertzPhase.GAME_OVER
}

/**
 * Classic Ukrainian 2-player Debertz engine (32-card deck: 7..A).
 * Accurate trick point values: Trump J=20, Trump 9=14, A=11, 10=10, K=4, Q=3, J(non)=2, last trick +10, Bella(K+Q trump)=+20.
 */
class DebertzEngine {
    private val validRanks = listOf(
        Rank.SEVEN, Rank.EIGHT, Rank.NINE, Rank.TEN,
        Rank.JACK, Rank.QUEEN, Rank.KING, Rank.ACE,
    )

    private fun buildDeck32(seed: Long? = null): MutableList<Card> {
        val deck = Suit.entries.flatMap { suit ->
            validRanks.map { rank ->
                Card(id = "DEB_${suit.name}_${rank.name}", suit = suit, rank = rank, isFaceUp = true)
            }
        }.toMutableList()
        if (seed == null) deck.shuffle() else deck.shuffle(java.util.Random(seed))
        return deck
    }

    fun startGame(seed: Long? = null, scores: List<Int> = listOf(0, 0)): DebertzState {
        val deck = buildDeck32(seed)
        val p0 = deck.take(6).toMutableList()
        val p1 = deck.drop(6).take(6).toMutableList()
        val remaining = deck.drop(12).toMutableList()
        val trumpCard = remaining.removeAt(0)
        return DebertzState(
            deck = remaining,
            hands = listOf(p0, p1),
            trumpCard = trumpCard,
            trumpSuit = trumpCard.suit,
            phase = DebertzPhase.BIDDING,
            currentTurn = 0,
            scores = scores,
            roundPoints = listOf(0, 0),
            message = "Trump offered: ${trumpCard.rank.label}${trumpCard.suit.symbol}. Take or Pass?",
        )
    }

    fun cardPoints(card: Card, trump: Suit?): Int = when {
        card.suit == trump && card.rank == Rank.JACK -> 20
        card.suit == trump && card.rank == Rank.NINE -> 14
        card.rank == Rank.ACE -> 11
        card.rank == Rank.TEN -> 10
        card.rank == Rank.KING -> 4
        card.rank == Rank.QUEEN -> 3
        card.rank == Rank.JACK -> 2
        else -> 0
    }

    fun cardStrength(card: Card, trump: Suit?, leadSuit: Suit): Int {
        val isTrump = card.suit == trump
        val rankPower = when {
            isTrump && card.rank == Rank.JACK -> 20
            isTrump && card.rank == Rank.NINE -> 19
            card.rank == Rank.ACE -> 18
            card.rank == Rank.TEN -> 17
            card.rank == Rank.KING -> 16
            card.rank == Rank.QUEEN -> 15
            card.rank == Rank.JACK -> 14
            card.rank == Rank.NINE -> 13
            card.rank == Rank.EIGHT -> 12
            else -> 11
        }
        return when {
            isTrump -> 100 + rankPower
            card.suit == leadSuit -> 50 + rankPower
            else -> rankPower
        }
    }

    fun acceptTrump(state: DebertzState, bidder: Int = 0, trumpSuitOverride: Suit? = null): DebertzState {
        if (state.phase != DebertzPhase.BIDDING) return state
        val trumpCard = state.trumpCard ?: return state
        val remaining = state.deck.toMutableList()
        val hands = state.hands.map { it.toMutableList() }
        hands[bidder].add(trumpCard)
        // Deal up to 9 cards each
        while (hands[0].size < 9 && remaining.isNotEmpty()) hands[0].add(remaining.removeAt(0))
        while (hands[1].size < 9 && remaining.isNotEmpty()) hands[1].add(remaining.removeAt(0))

        val belote = mutableSetOf<Int>()
        val pts = state.roundPoints.toMutableList()
        val t = trumpSuitOverride ?: trumpCard.suit
        hands.forEachIndexed { idx, hand ->
            val hasK = hand.any { it.suit == t && it.rank == Rank.KING }
            val hasQ = hand.any { it.suit == t && it.rank == Rank.QUEEN }
            if (hasK && hasQ) {
                belote.add(idx)
                pts[idx] += 20
            }
        }
        return state.copy(
            deck = remaining,
            hands = hands.map { it.toList() },
            trumpSuit = t,
            phase = DebertzPhase.PLAYING,
            currentTurn = 0,
            roundPoints = pts,
            beloteDeclared = belote,
            message = "Trump is ${t.symbol}. Play a card!",
        )
    }

    fun passTrump(state: DebertzState): DebertzState {
        if (state.phase != DebertzPhase.BIDDING) return state
        val fallbackSuit = Suit.entries
            .filter { it != state.trumpCard?.suit }
            .maxByOrNull { s -> state.hands[1].count { it.suit == s } }
            ?: Suit.SPADES
        return acceptTrump(state, bidder = 1, trumpSuitOverride = fallbackSuit)
            .copy(message = "Passed. Bot chose trump ${fallbackSuit.symbol}!")
    }

    fun playableCards(state: DebertzState, playerIndex: Int): List<Card> {
        val hand = state.hands.getOrNull(playerIndex) ?: return emptyList()
        val lead = state.leadCard ?: return hand
        val matching = hand.filter { it.suit == lead.suit }
        if (matching.isNotEmpty()) return matching
        val trumps = hand.filter { it.suit == state.trumpSuit }
        return if (trumps.isNotEmpty()) trumps else hand
    }

    fun playCard(state: DebertzState, card: Card): DebertzState {
        if (state.phase != DebertzPhase.PLAYING) return state
        val p = state.currentTurn
        if (card !in playableCards(state, p)) return state

        val hands = state.hands.map { it.toMutableList() }
        hands[p].remove(card)

        return if (state.leadCard == null) {
            state.copy(
                hands = hands.map { it.toList() },
                leadCard = card,
                currentTurn = 1 - p,
                message = "Played ${card.rank.label}${card.suit.symbol}. Waiting for reply...",
            )
        } else {
            val lead = state.leadCard
            val leadPlayer = 1 - p
            val sLead = cardStrength(lead, state.trumpSuit, lead.suit)
            val sReply = cardStrength(card, state.trumpSuit, lead.suit)
            val winner = if (sReply > sLead) p else leadPlayer
            val trickPts = cardPoints(lead, state.trumpSuit) + cardPoints(card, state.trumpSuit)
            val newRoundPts = state.roundPoints.toMutableList()
            val newTricks = state.tricksPlayed + 1
            newRoundPts[winner] += trickPts + if (newTricks == 9) 10 else 0

            val handsEmpty = hands.all { it.isEmpty() }
            if (!handsEmpty) {
                state.copy(
                    hands = hands.map { it.toList() },
                    leadCard = null,
                    currentTurn = winner,
                    roundPoints = newRoundPts,
                    tricksPlayed = newTricks,
                    message = "${if (winner == 0) "You" else "Bot"} won trick (+$trickPts pts).",
                )
            } else {
                val totalScores = listOf(state.scores[0] + newRoundPts[0], state.scores[1] + newRoundPts[1])
                val finished = totalScores.any { it >= state.targetScore }
                state.copy(
                    hands = hands.map { it.toList() },
                    leadCard = null,
                    scores = totalScores,
                    roundPoints = newRoundPts,
                    tricksPlayed = newTricks,
                    phase = if (finished) DebertzPhase.GAME_OVER else DebertzPhase.ROUND_OVER,
                    message = if (finished) {
                        if (totalScores[0] >= totalScores[1]) "Victory in Debertz! ${totalScores[0]}–${totalScores[1]}"
                        else "Bot won Debertz! ${totalScores[1]}–${totalScores[0]}"
                    } else {
                        "Round complete: +${newRoundPts[0]} / +${newRoundPts[1]} pts."
                    },
                )
            }
        }
    }

    fun botStep(state: DebertzState): DebertzState {
        if (state.phase != DebertzPhase.PLAYING || state.currentTurn != 1) return state
        val options = playableCards(state, 1)
        val pick = if (state.leadCard != null) {
            options.maxByOrNull { cardStrength(it, state.trumpSuit, state.leadCard.suit) }
        } else {
            options.minByOrNull { cardPoints(it, state.trumpSuit) }
        } ?: return state
        return playCard(state, pick)
    }
}
