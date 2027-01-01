package com.example.data

import android.content.Context
import androidx.compose.runtime.Immutable
import com.example.cardgames.CardGameId
import java.util.Calendar

@Immutable
data class GameBestRecord(
    val gameId: CardGameId,
    val bestMoves: Int = 0,
    val winsCount: Int = 0,
    val dailyCompletedToday: Boolean = false,
)

/**
 * Lightweight zero-migration SharedPreferences store for personal best records
 * (fewest moves in solitaire games, total wins per game, and daily seeded deal status).
 */
object PersonalBestsManager {
    private const val PREFS = "personal_bests_prefs"

    private fun todayKey(): String {
        val cal = Calendar.getInstance()
        return "${cal.get(Calendar.YEAR)}_${cal.get(Calendar.DAY_OF_YEAR)}"
    }

    fun getBest(context: Context, gameId: CardGameId): GameBestRecord {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val bestMoves = sp.getInt("${gameId.name}_best_moves", 0)
        val wins = sp.getInt("${gameId.name}_wins", 0)
        val dailyDone = sp.getString("${gameId.name}_daily_done", "") == todayKey()
        return GameBestRecord(
            gameId = gameId,
            bestMoves = bestMoves,
            winsCount = wins,
            dailyCompletedToday = dailyDone,
        )
    }

    fun recordWin(context: Context, gameId: CardGameId, moves: Int = 0, isDailySeed: Boolean = false) {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val editor = sp.edit()
        val prevWins = sp.getInt("${gameId.name}_wins", 0)
        editor.putInt("${gameId.name}_wins", prevWins + 1)
        if (moves > 0) {
            val prevBest = sp.getInt("${gameId.name}_best_moves", 0)
            if (prevBest == 0 || moves < prevBest) {
                editor.putInt("${gameId.name}_best_moves", moves)
            }
        }
        if (isDailySeed) {
            editor.putString("${gameId.name}_daily_done", todayKey())
        }
        editor.apply()
    }
}
