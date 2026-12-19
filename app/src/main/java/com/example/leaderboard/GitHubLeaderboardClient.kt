package com.example.leaderboard

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

data class GlobalLeaderboardEntry(
    val rank: Int,
    val nickname: String,
    val wins: Int,
    val games: Int,
    val winRate: Int,
    val bestStreak: Int,
    val favoriteGame: String,
    val updatedAt: String,
)

data class GlobalLeaderboardSnapshot(
    val updatedAt: String,
    val entries: List<GlobalLeaderboardEntry>,
)

object GitHubLeaderboardClient {
    private const val REPO_OWNER = "VK2012K2012"
    private const val REPO_NAME = "Card-Game-App"
    private const val RAW_URL =
        "https://raw.githubusercontent.com/$REPO_OWNER/$REPO_NAME/main/leaderboard/leaderboard.json"

    suspend fun fetchLeaderboard(): Result<GlobalLeaderboardSnapshot> = withContext(Dispatchers.IO) {
        runCatching {
            val connection = (URL(RAW_URL).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 8000
                readTimeout = 8000
                setRequestProperty("Accept", "application/json")
                setRequestProperty("User-Agent", "CardGameHub-Android")
            }
            try {
                val code = connection.responseCode
                if (code !in 200..299) {
                    error("HTTP $code")
                }
                val body = connection.inputStream.bufferedReader().use { it.readText() }
                parseSnapshot(body)
            } finally {
                connection.disconnect()
            }
        }
    }

    internal fun parseSnapshot(json: String): GlobalLeaderboardSnapshot {
        val root = JSONObject(json)
        val updatedAt = root.optString("updatedAt", "")
        val arr = root.optJSONArray("entries") ?: JSONArray()
        val raw = mutableListOf<GlobalLeaderboardEntry>()
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val nickname = obj.optString("nickname").trim().take(24)
            if (nickname.isEmpty()) continue
            val games = obj.optInt("games", 0).coerceAtLeast(0)
            val wins = obj.optInt("wins", 0).coerceIn(0, games.coerceAtLeast(0))
            val winRate = if (games > 0) (wins * 100) / games else 0
            raw.add(
                GlobalLeaderboardEntry(
                    rank = i + 1,
                    nickname = nickname,
                    wins = wins,
                    games = games,
                    winRate = winRate,
                    bestStreak = obj.optInt("bestStreak", 0).coerceAtLeast(0),
                    favoriteGame = obj.optString("favoriteGame", "Durak").ifBlank { "Durak" },
                    updatedAt = obj.optString("updatedAt", ""),
                )
            )
        }
        val sorted = raw
            .sortedWith(
                compareByDescending<GlobalLeaderboardEntry> { it.winRate }
                    .thenByDescending { it.wins }
                    .thenByDescending { it.bestStreak }
            )
            .mapIndexed { idx, entry -> entry.copy(rank = idx + 1) }
        return GlobalLeaderboardSnapshot(updatedAt = updatedAt, entries = sorted)
    }

    fun buildSubmitIssueUrl(
        nickname: String,
        wins: Int,
        games: Int,
        bestStreak: Int,
        favoriteGame: String,
        appVersion: String,
    ): String {
        val cleanNick = nickname.trim().take(24).ifEmpty { "Player" }
        val payload = JSONObject()
            .put("nickname", cleanNick)
            .put("wins", wins.coerceAtLeast(0))
            .put("games", games.coerceAtLeast(wins).coerceAtLeast(0))
            .put("bestStreak", bestStreak.coerceAtLeast(0))
            .put("favoriteGame", favoriteGame.ifBlank { "Durak" })
            .put("appVersion", appVersion)
            .toString(2)
        val title = URLEncoder.encode("[Leaderboard] $cleanNick", "UTF-8")
        val body = URLEncoder.encode("```json\n$payload\n```", "UTF-8")
        return "https://github.com/$REPO_OWNER/$REPO_NAME/issues/new?labels=leaderboard-submit&title=$title&body=$body"
    }
}
