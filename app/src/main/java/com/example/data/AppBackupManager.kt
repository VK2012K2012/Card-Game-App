package com.example.data

import android.content.Context
import android.content.SharedPreferences
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

object AppBackupManager {
    private const val BACKUP_FORMAT = "card_game_hub_backup"
    private const val BACKUP_VERSION = 1

    suspend fun exportToUri(context: Context, uri: Uri, prefs: SharedPreferences): Result<Unit> =
        withContext(Dispatchers.IO) {
            runCatching {
                val root = JSONObject().apply {
                    put("format", BACKUP_FORMAT)
                    put("version", BACKUP_VERSION)
                    val entries = JSONObject()
                    prefs.all.forEach { (key, value) ->
                        when (value) {
                            is Boolean -> entries.put(key, value)
                            is Int -> entries.put(key, value)
                            is Long -> entries.put(key, value)
                            is Float -> entries.put(key, value.toDouble())
                            is String -> entries.put(key, value)
                        }
                    }
                    put("preferences", entries)
                }
                context.contentResolver.openOutputStream(uri)?.use { stream ->
                    stream.write(root.toString(2).toByteArray(Charsets.UTF_8))
                } ?: error("Unable to open destination file")
            }
        }

    suspend fun importFromUri(context: Context, uri: Uri, prefs: SharedPreferences): Result<Int> =
        withContext(Dispatchers.IO) {
            runCatching {
                val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                    stream.bufferedReader(Charsets.UTF_8).readText()
                } ?: error("Unable to open backup file")
                val root = JSONObject(text)
                require(root.optString("format") == BACKUP_FORMAT) {
                    "Not a valid Card Game Hub backup (.cghbackup) file"
                }
                val entries = root.optJSONObject("preferences") ?: JSONObject()
                val editor = prefs.edit()
                var count = 0
                val keys = entries.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    when (val value = entries.opt(key)) {
                        is Boolean -> { editor.putBoolean(key, value); count++ }
                        is Int -> { editor.putInt(key, value); count++ }
                        is Long -> { editor.putLong(key, value); count++ }
                        is Double -> { editor.putFloat(key, value.toFloat()); count++ }
                        is String -> { editor.putString(key, value); count++ }
                    }
                }
                editor.apply()
                count
            }
        }
}
