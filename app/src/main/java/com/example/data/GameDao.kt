package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    @Query("SELECT * FROM game_stats WHERE id = 1")
    fun getGameStats(): Flow<GameStatsEntity?>

    @Query("SELECT * FROM game_stats WHERE id = 1")
    suspend fun getGameStatsOnce(): GameStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveGameStats(stats: GameStatsEntity)

    @Query("SELECT * FROM match_history ORDER BY timestamp DESC LIMIT 50")
    fun getMatchHistory(): Flow<List<MatchHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMatchHistory(match: MatchHistoryEntity)

    @Query("SELECT * FROM active_match WHERE id = 1")
    suspend fun getActiveMatch(): ActiveMatchEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveActiveMatch(match: ActiveMatchEntity)

    @Query("DELETE FROM active_match WHERE id = 1")
    suspend fun clearActiveMatch()

    @Query("DELETE FROM match_history")
    suspend fun clearMatchHistory()

    @Transaction
    suspend fun recordFinishedMatch(match: MatchHistoryEntity, humanWon: Boolean, humanWasDurak: Boolean) {
        val current = getGameStatsOnce() ?: GameStatsEntity()
        val nextStreak = if (humanWon) current.winStreak + 1 else 0
        val nextBest = maxOf(current.bestStreak, nextStreak)
        saveGameStats(
            current.copy(
                totalGamesPlayed = current.totalGamesPlayed + 1,
                totalWins = current.totalWins + if (humanWon) 1 else 0,
                totalLossesDurak = current.totalLossesDurak + if (humanWasDurak) 1 else 0,
                winStreak = nextStreak,
                bestStreak = nextBest,
                lastPlayedGame = match.gameType,
            )
        )
        insertMatchHistory(match)
    }
}
