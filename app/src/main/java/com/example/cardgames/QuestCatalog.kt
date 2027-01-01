package com.example.cardgames

import androidx.compose.runtime.Immutable

import com.example.data.GameStatsEntity
import com.example.data.MatchHistoryEntity
import java.util.Calendar

enum class QuestCategory {
    DAILY,
    WEEKLY,
    CAREER,
}

enum class QuestIconType {
    FLAME,
    CALENDAR,
    TROPHY,
    STAR,
    BOLT,
    EXPLORE,
}

@Immutable
data class QuestProgress(
    val id: String,
    val category: QuestCategory,
    val iconType: QuestIconType,
    val titleKey: String,
    val descKey: String,
    val current: Int,
    val target: Int,
    val xpReward: Int,
) {
    val isCompleted: Boolean get() = current >= target
    val progress: Float get() = if (target <= 0) 0f else (current.toFloat() / target.toFloat()).coerceIn(0f, 1f)
}

@Immutable
data class PlayerLevelInfo(
    val level: Int,
    val totalXp: Int,
    val currentLevelXp: Int,
    val nextLevelXp: Int,
) {
    val progress: Float get() = if (nextLevelXp <= 0) 0f else (currentLevelXp.toFloat() / nextLevelXp.toFloat()).coerceIn(0f, 1f)
}

object QuestCatalog {
    fun buildQuests(
        stats: GameStatsEntity,
        history: List<MatchHistoryEntity>,
        nowMillis: Long = System.currentTimeMillis(),
    ): List<QuestProgress> {
        val cal = Calendar.getInstance().apply { timeInMillis = nowMillis }
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val weekOfYear = cal.get(Calendar.WEEK_OF_YEAR)

        val startOfDay = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

        val startOfWeek = Calendar.getInstance().apply {
            timeInMillis = startOfDay
            add(Calendar.DAY_OF_YEAR, -6)
        }.timeInMillis

        val todayMatches = history.filter { it.timestamp >= startOfDay }
        val weekMatches = history.filter { it.timestamp >= startOfWeek }

        val todayDurak = todayMatches.count { it.gameType.equals("Durak", ignoreCase = true) }
        val todayNonDurak = todayMatches.count { !it.gameType.equals("Durak", ignoreCase = true) }
        val todayWins = todayMatches.count { it.isWin }
        val todayHardOrMedWins = todayMatches.count {
            it.isWin && (it.botDifficulty.equals("Hard", ignoreCase = true) || it.botDifficulty.equals("Medium", ignoreCase = true))
        }

        val weekWins = weekMatches.count { it.isWin }
        val weekDistinctGames = weekMatches.map { it.gameType.lowercase() }.distinct().size
        val weekDurakWins = weekMatches.count { it.isWin && it.gameType.equals("Durak", ignoreCase = true) }
        val weekRounds = weekMatches.sumOf { it.roundsPlayed }
        val weekMultiBot = weekMatches.count { it.opponentCount >= 2 }

        val allDistinctGames = history.map { it.gameType.lowercase() }.distinct().size
        val hardWins = history.count { it.isWin && it.botDifficulty.equals("Hard", ignoreCase = true) }
        val totalRounds = history.sumOf { it.roundsPlayed }

        val dailyPool = listOf(
            QuestProgress("d_play_2", QuestCategory.DAILY, QuestIconType.FLAME, "q_daily_play2", "q_daily_play2_desc", todayMatches.size.coerceAtMost(2), 2, 40),
            QuestProgress("d_win_1", QuestCategory.DAILY, QuestIconType.TROPHY, "q_daily_win1", "q_daily_win1_desc", todayWins.coerceAtMost(1), 1, 50),
            QuestProgress("d_durak_1", QuestCategory.DAILY, QuestIconType.BOLT, "q_daily_durak", "q_daily_durak_desc", todayDurak.coerceAtMost(1), 1, 35),
            QuestProgress("d_other_1", QuestCategory.DAILY, QuestIconType.EXPLORE, "q_daily_other", "q_daily_other_desc", todayNonDurak.coerceAtMost(1), 1, 45),
            QuestProgress("d_tough_1", QuestCategory.DAILY, QuestIconType.STAR, "q_daily_tough", "q_daily_tough_desc", todayHardOrMedWins.coerceAtMost(1), 1, 60),
        )

        val activeDaily = (0 until 3).map { offset ->
            dailyPool[(dayOfYear + offset) % dailyPool.size]
        }

        val weeklyPool = listOf(
            QuestProgress("w_play_5", QuestCategory.WEEKLY, QuestIconType.CALENDAR, "q_week_play5", "q_week_play5_desc", weekMatches.size.coerceAtMost(5), 5, 100),
            QuestProgress("w_win_3", QuestCategory.WEEKLY, QuestIconType.TROPHY, "q_week_win3", "q_week_win3_desc", weekWins.coerceAtMost(3), 3, 120),
            QuestProgress("w_variety_2", QuestCategory.WEEKLY, QuestIconType.EXPLORE, "q_week_variety2", "q_week_variety2_desc", weekDistinctGames.coerceAtMost(2), 2, 90),
            QuestProgress("w_durak_win2", QuestCategory.WEEKLY, QuestIconType.BOLT, "q_week_durak2", "q_week_durak2_desc", weekDurakWins.coerceAtMost(2), 2, 110),
            QuestProgress("w_rounds_10", QuestCategory.WEEKLY, QuestIconType.FLAME, "q_week_rounds10", "q_week_rounds10_desc", weekRounds.coerceAtMost(10), 10, 95),
            QuestProgress("w_multi_2", QuestCategory.WEEKLY, QuestIconType.STAR, "q_week_multi2", "q_week_multi2_desc", weekMultiBot.coerceAtMost(2), 2, 105),
        )

        val activeWeekly = (0 until 4).map { offset ->
            weeklyPool[(weekOfYear + offset) % weeklyPool.size]
        }

        val careerQuests = listOf(
            QuestProgress("c_first_win", QuestCategory.CAREER, QuestIconType.TROPHY, "ach_first_win", "ach_first_win_desc", stats.totalWins.coerceAtMost(1), 1, 50),
            QuestProgress("c_games_5", QuestCategory.CAREER, QuestIconType.FLAME, "q_career_games5", "q_career_games5_desc", stats.totalGamesPlayed.coerceAtMost(5), 5, 80),
            QuestProgress("c_games_10", QuestCategory.CAREER, QuestIconType.CALENDAR, "ach_games10", "ach_games10_desc", stats.totalGamesPlayed.coerceAtMost(10), 10, 120),
            QuestProgress("c_games_25", QuestCategory.CAREER, QuestIconType.CALENDAR, "q_career_games25", "q_career_games25_desc", stats.totalGamesPlayed.coerceAtMost(25), 25, 220),
            QuestProgress("c_wins_10", QuestCategory.CAREER, QuestIconType.TROPHY, "q_career_wins10", "q_career_wins10_desc", stats.totalWins.coerceAtMost(10), 10, 160),
            QuestProgress("c_wins_25", QuestCategory.CAREER, QuestIconType.TROPHY, "ach_wins25", "ach_wins25_desc", stats.totalWins.coerceAtMost(25), 25, 300),
            QuestProgress("c_streak_3", QuestCategory.CAREER, QuestIconType.BOLT, "ach_streak3", "ach_streak3_desc", stats.bestStreak.coerceAtMost(3), 3, 140),
            QuestProgress("c_streak_5", QuestCategory.CAREER, QuestIconType.BOLT, "ach_streak5", "ach_streak5_desc", stats.bestStreak.coerceAtMost(5), 5, 240),
            QuestProgress("c_variety_3", QuestCategory.CAREER, QuestIconType.EXPLORE, "ach_all_rounder", "ach_all_rounder_desc", allDistinctGames.coerceAtMost(3), 3, 150),
            QuestProgress("c_variety_5", QuestCategory.CAREER, QuestIconType.EXPLORE, "q_career_explorer5", "q_career_explorer5_desc", allDistinctGames.coerceAtMost(5), 5, 260),
            QuestProgress("c_hard_win", QuestCategory.CAREER, QuestIconType.STAR, "q_career_hard1", "q_career_hard1_desc", hardWins.coerceAtMost(1), 1, 180),
            QuestProgress("c_rounds_30", QuestCategory.CAREER, QuestIconType.FLAME, "q_career_rounds30", "q_career_rounds30_desc", totalRounds.coerceAtMost(30), 30, 170),
        )

        return activeDaily + activeWeekly + careerQuests
    }

    fun calculateLevel(
        stats: GameStatsEntity,
        quests: List<QuestProgress>,
    ): PlayerLevelInfo {
        val matchXp = stats.totalGamesPlayed * 15 + stats.totalWins * 25
        val questXp = quests.filter { it.isCompleted }.sumOf { it.xpReward }
        val totalXp = matchXp + questXp
        val xpPerLevel = 250
        val level = (totalXp / xpPerLevel) + 1
        val currentLevelXp = totalXp % xpPerLevel
        return PlayerLevelInfo(
            level = level,
            totalXp = totalXp,
            currentLevelXp = currentLevelXp,
            nextLevelXp = xpPerLevel,
        )
    }
}
