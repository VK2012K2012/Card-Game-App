package com.example.feedback

import android.content.Context
import android.os.Build
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale

data class ReportSubmissionResult(
    val ok: Boolean,
    val issueUrl: String? = null,
    val message: String = "",
)

/**
 * In-app automatic GitHub Issue Reporter.
 * Submits bug reports & suggestions silently over HTTPS WITHOUT opening a browser.
 *
 * Security design: NEVER hardcodes a GitHub PAT inside the APK.
 * Uses either:
 *  1. A configured server-side relay endpoint (e.g. free Cloudflare Worker holding GITHUB_TOKEN), OR
 *  2. An optional user-entered GitHub token saved locally in SharedPreferences.
 */
object GitHubIssueReporter {
    private const val PREFS_NAME = "github_relay_prefs"
    private const val KEY_RELAY_URL = "relay_url"
    private const val KEY_PERSONAL_TOKEN = "personal_github_token"
    private const val GITHUB_ISSUES_API = "https://api.github.com/repos/VK2012K2012/Card-Game-App/issues"

    fun getRelayUrl(context: Context): String =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_RELAY_URL, "")
            .orEmpty()
            .trim()

    fun saveRelayUrl(context: Context, url: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_RELAY_URL, url.trim())
            .apply()
    }

    fun getPersonalToken(context: Context): String =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_PERSONAL_TOKEN, "")
            .orEmpty()
            .trim()

    fun savePersonalToken(context: Context, token: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_PERSONAL_TOKEN, token.trim())
            .apply()
    }

    fun buildDeviceDiagnostics(): String = buildString {
        append("\n\n---\n")
        append("**App version:** `${BuildConfig.VERSION_NAME}` (code `${BuildConfig.VERSION_CODE}`)\n")
        append("**Device:** `${Build.MANUFACTURER} ${Build.MODEL}`\n")
        append("**Android:** `${Build.VERSION.RELEASE}` (SDK `${Build.VERSION.SDK_INT}`)\n")
        append("**Locale:** `${Locale.getDefault().toLanguageTag()}`\n")
    }

    suspend fun submitIssue(
        context: Context,
        title: String,
        description: String,
        category: String = "bug",
    ): ReportSubmissionResult = withContext(Dispatchers.IO) {
        val cleanTitle = title.trim()
        val cleanDesc = description.trim()
        if (cleanTitle.isEmpty() || cleanDesc.isEmpty()) {
            return@withContext ReportSubmissionResult(ok = false, message = "Title and description are required.")
        }

        val fullBody = cleanDesc + buildDeviceDiagnostics()
        val relayUrl = getRelayUrl(context)
        val personalToken = getPersonalToken(context)

        val targetUrl: String
        val authHeader: String?
        val payloadJson: String

        when {
            relayUrl.isNotBlank() -> {
                targetUrl = relayUrl.trimEnd('/') + "/report"
                authHeader = null
                payloadJson = """{"title":"${esc(cleanTitle)}","body":"${esc(fullBody)}","category":"${esc(category)}"}"""
            }
            personalToken.isNotBlank() -> {
                targetUrl = GITHUB_ISSUES_API
                authHeader = "Bearer $personalToken"
                payloadJson = """{"title":"${esc(cleanTitle)}","body":"${esc(fullBody)}","labels":["${esc(category)}","in-app"]}"""
            }
            else -> {
                return@withContext ReportSubmissionResult(
                    ok = false,
                    message = "Configure Relay URL or GitHub Token in About → Report Settings.",
                )
            }
        }

        runCatching {
            val conn = (URL(targetUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 10_000
                readTimeout = 12_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("User-Agent", "Card-Game-Hub/${BuildConfig.VERSION_NAME}")
                if (authHeader != null) {
                    setRequestProperty("Authorization", authHeader)
                }
            }
            OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { it.write(payloadJson) }
            val code = conn.responseCode
            val responseText = runCatching {
                (if (code in 200..299) conn.inputStream else conn.errorStream)
                    ?.bufferedReader(Charsets.UTF_8)
                    ?.use { it.readText() }
                    .orEmpty()
            }.getOrDefault("")
            conn.disconnect()

            if (code in 200..299) {
                val urlMatch = Regex(""""html_url"\s*:\s*"([^"]+)"""").find(responseText)?.groupValues?.getOrNull(1)
                ReportSubmissionResult(ok = true, issueUrl = urlMatch, message = "Report sent automatically!")
            } else {
                ReportSubmissionResult(ok = false, message = "Server error HTTP $code")
            }
        }.getOrElse { err ->
            ReportSubmissionResult(ok = false, message = err.message ?: "Network error")
        }
    }


    suspend fun submitLeaderboardScore(
        context: Context,
        nickname: String,
        score: Int,
        wins: Int,
    ): ReportSubmissionResult = withContext(Dispatchers.IO) {
        val relayUrl = getRelayUrl(context)
        if (relayUrl.isBlank()) {
            return@withContext ReportSubmissionResult(
                ok = false,
                message = "Configure Relay URL in About → Report a bug first.",
            )
        }
        val cleanNick = nickname.trim().take(32)
        if (cleanNick.isEmpty()) {
            return@withContext ReportSubmissionResult(ok = false, message = "Nickname is required.")
        }
        val payload = """{"nickname":"${esc(cleanNick)}","score":$score,"wins":$wins}"""
        runCatching {
            val conn = (URL(relayUrl.trimEnd('/') + "/leaderboard").openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 10_000
                readTimeout = 12_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                setRequestProperty("User-Agent", "Card-Game-Hub/${BuildConfig.VERSION_NAME}")
            }
            OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { it.write(payload) }
            val code = conn.responseCode
            conn.disconnect()
            if (code in 200..299) {
                ReportSubmissionResult(ok = true, message = "Score submitted to leaderboard!")
            } else {
                ReportSubmissionResult(ok = false, message = "Server error HTTP $code")
            }
        }.getOrElse { err ->
            ReportSubmissionResult(ok = false, message = err.message ?: "Network error")
        }
    }

    private fun esc(s: String): String = buildString(s.length + 16) {
        for (ch in s) {
            when (ch) {
                '\\' -> append("\\\\")
                '"' -> append("\\\"")
                '\n' -> append("\\n")
                '\r' -> append("\\r")
                '\t' -> append("\\t")
                else -> append(ch)
            }
        }
    }
}
