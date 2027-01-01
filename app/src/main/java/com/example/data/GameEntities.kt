package com.example.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "game_stats")
data class GameStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalGamesPlayed: Int = 0,
    val totalWins: Int = 0,
    val totalLossesDurak: Int = 0,
    val totalBitoClears: Int = 0,
    val totalTrumpsPlayed: Int = 0,
    val selectedDeckSize: Int = 36,
    val winStreak: Int = 0,
    val bestStreak: Int = 0,
    val lastPlayedGame: String = "",
)

@Entity(
    tableName = "match_history",
    indices = [
        Index(value = ["timestamp"]),
        Index(value = ["gameType"]),
    ],
)
data class MatchHistoryEntity(
    @PrimaryKey(autoGenerate = true) val matchId: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val gameType: String = "Durak",
    val playerPosition: String, // "1st Place (Winner)", "Durak (Fool)", etc.
    val opponentCount: Int,
    val botDifficulty: String,
    val isWin: Boolean,
    val roundsPlayed: Int
)

@Entity(tableName = "active_match")
data class ActiveMatchEntity(
    @PrimaryKey val id: Int = 1,
    val setupJson: String,
    val stateJson: String,
    val updatedAt: Long = System.currentTimeMillis()
)
