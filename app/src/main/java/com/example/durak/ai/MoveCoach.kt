package com.example.durak.ai

import com.example.durak.model.Suit

enum class MoveQuality {
    GOOD,
    OKAY,
    RISKY,
}

enum class CoachRankTier {
    GRANDMASTER,
    MASTER,
    STRATEGIST,
    TACTICIAN,
    NOVICE,
}

data class MoveReviewEntry(
    val stepNumber: Int,
    val description: String,
    val quality: MoveQuality,
    val reasonKey: String,
    val scoreDelta: Int,
    val phase: String, // "opening", "midgame", "endgame"
)

data class MatchReviewSummary(
    val entries: List<MoveReviewEntry>,
    val goodCount: Int,
    val okayCount: Int,
    val riskyCount: Int,
    val accuracyPercent: Int,
    val ratingScore: Int,
    val rankTier: CoachRankTier,
    val topStrengthKey: String,
    val mainFixKey: String,
)

/**
 * On-device tactical Durak move analyzer.
 * Uses weights loaded from the downloadable GitHub AI Coach pack (AiCoachModelManager)
 * so the model can improve independently without bloating the APK.
 */
object MoveCoach {
    private val cardRegex = Regex("(10|[2-9JQKA])([♠♥♦♣])")
    private val takesRegex = Regex("takes\\s+(\\d+)\\s+cards?", RegexOption.IGNORE_CASE)

    fun analyzeMatch(
        gameLog: List<String>,
        trumpSuit: Suit,
        humanName: String = "You",
        weights: CoachModelWeights = CoachModelWeights(),
        wonMatch: Boolean = true,
    ): MatchReviewSummary {
        val trumpSym = trumpSuit.symbol
        val totalLogs = gameLog.size.coerceAtLeast(1)
        val entries = mutableListOf<MoveReviewEntry>()
        var step = 0
        var rating = 65 + if (wonMatch) 8 else -4
        val reasonCounts = mutableMapOf<String, Int>()
        val mistakeCounts = mutableMapOf<String, Int>()

        gameLog.forEachIndexed { idx, line ->
            val isHuman = line.startsWith("$humanName ") ||
                line.startsWith("You ") ||
                line.startsWith("Ти ")
            if (!isHuman) return@forEachIndexed
            step += 1

            val progress = idx.toFloat() / totalLogs.toFloat()
            val phase = when {
                progress < weights.earlyPhaseRatio -> "opening"
                progress < weights.midPhaseRatio -> "midgame"
                else -> "endgame"
            }

            val cardMatch = cardRegex.find(line)
            val rankVal = cardMatch?.groupValues?.get(1)?.let(::parseRankValue) ?: 8
            val cardSuit = cardMatch?.groupValues?.get(2)
            val isTrump = cardSuit == trumpSym
            val isLowCard = rankVal <= weights.lowRankMax
            val isHighCard = rankVal >= weights.highRankMin

            val (quality, reasonKey, delta) = when {
                line.contains("transfers with", ignoreCase = true) ->
                    Triple(MoveQuality.GOOD, "transfer", weights.transferBonus)

                line.contains("attacks with", ignoreCase = true) -> when {
                    isTrump && phase == "opening" && isHighCard ->
                        Triple(MoveQuality.RISKY, "trump_high_early", weights.earlyHighTrumpPenalty)
                    isTrump && phase == "opening" ->
                        Triple(MoveQuality.RISKY, "trump_early", weights.earlyTrumpPenalty)
                    !isTrump && phase == "opening" && isHighCard ->
                        Triple(MoveQuality.OKAY, "high_attack_early", -4)
                    !isTrump && isLowCard ->
                        Triple(MoveQuality.GOOD, "low_attack", weights.lowAttackBonus)
                    else ->
                        Triple(MoveQuality.GOOD, "low_attack", weights.solidAttackBonus)
                }

                line.contains("defends with", ignoreCase = true) -> when {
                    !isTrump ->
                        Triple(MoveQuality.GOOD, "clean_defense", weights.cleanDefenseBonus)
                    isTrump && phase == "endgame" ->
                        Triple(MoveQuality.GOOD, "trump_endgame", weights.lateTrumpDefenseBonus + 6)
                    isTrump && isHighCard && phase == "opening" ->
                        Triple(MoveQuality.RISKY, "trump_high_early", weights.earlyHighTrumpPenalty + 6)
                    else ->
                        Triple(MoveQuality.OKAY, "trump_save", weights.midTrumpDefensePenalty)
                }

                line.contains("takes ", ignoreCase = true) -> {
                    val count = takesRegex.find(line)?.groupValues?.get(1)?.toIntOrNull() ?: 2
                    if (count >= 4) {
                        Triple(MoveQuality.RISKY, "take_big", weights.bigTakePenalty)
                    } else {
                        Triple(MoveQuality.OKAY, "take_small", 0)
                    }
                }

                line.contains("passes", ignoreCase = true) ->
                    Triple(MoveQuality.GOOD, "pass_smart", weights.smartPassBonus)

                else ->
                    Triple(MoveQuality.OKAY, "low_attack", 0)
            }

            rating = (rating + (delta / 2)).coerceIn(5, 100)
            if (quality == MoveQuality.GOOD) {
                reasonCounts[reasonKey] = (reasonCounts[reasonKey] ?: 0) + 1
            } else if (quality == MoveQuality.RISKY) {
                mistakeCounts[reasonKey] = (mistakeCounts[reasonKey] ?: 0) + 1
            }

            entries.add(
                MoveReviewEntry(
                    stepNumber = step,
                    description = line,
                    quality = quality,
                    reasonKey = reasonKey,
                    scoreDelta = delta,
                    phase = phase,
                )
            )
        }

        val good = entries.count { it.quality == MoveQuality.GOOD }
        val okay = entries.count { it.quality == MoveQuality.OKAY }
        val risky = entries.count { it.quality == MoveQuality.RISKY }
        val scored = entries.size
        val accuracy = if (scored == 0) 100 else {
            (((good * 1.0f) + (okay * 0.65f)) / scored * 100f)
                .toInt()
                .coerceIn(0, 100)
        }

        val finalRating = ((rating * 0.55f) + (accuracy * 0.45f)).toInt().coerceIn(0, 100)
        val tier = when {
            finalRating >= weights.grandmasterMin -> CoachRankTier.GRANDMASTER
            finalRating >= weights.masterMin -> CoachRankTier.MASTER
            finalRating >= weights.strategistMin -> CoachRankTier.STRATEGIST
            finalRating >= weights.tacticianMin -> CoachRankTier.TACTICIAN
            else -> CoachRankTier.NOVICE
        }

        val topStrength = reasonCounts.maxByOrNull { it.value }?.key ?: "clean_defense"
        val mainFix = mistakeCounts.maxByOrNull { it.value }?.key ?: "trump_early"

        return MatchReviewSummary(
            entries = entries.takeLast(14),
            goodCount = good,
            okayCount = okay,
            riskyCount = risky,
            accuracyPercent = accuracy,
            ratingScore = finalRating,
            rankTier = tier,
            topStrengthKey = topStrength,
            mainFixKey = mainFix,
        )
    }

    private fun parseRankValue(label: String): Int = when (label.uppercase()) {
        "J" -> 11
        "Q" -> 12
        "K" -> 13
        "A" -> 14
        else -> label.toIntOrNull() ?: 8
    }
}
