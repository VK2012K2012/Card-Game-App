package com.example.ui.theme

import android.content.SharedPreferences
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import org.json.JSONArray
import org.json.JSONObject


data class SavedCustomPalette(
    val id: String,
    val name: String,
    val palette: CustomPalette,
)

object ThemePreferences {
    const val THEME_MODE_KEY = "theme_mode_v2"
    const val COLOR_PRESET_KEY = "color_preset_v2"
    const val PALETTE_ID_KEY = "palette_id_v1"
    const val CUSTOM_PRIMARY_KEY = "custom_primary_v1"
    const val CUSTOM_SECONDARY_KEY = "custom_secondary_v1"
    const val CUSTOM_TERTIARY_KEY = "custom_tertiary_v1"
    const val CUSTOM_ENABLED_KEY = "custom_palette_enabled_v1"
    const val SYSTEM_THEME_KEY = "system_theme_v3"
    const val AMOLED_BLACK_KEY = "amoled_black_v1"
    const val MONOCHROME_KEY = "monochrome_theme_v1"
    const val HAPTIC_LEVEL_KEY = "haptic_level_v1"
    const val APP_LANGUAGE_KEY = "app_language_v1"
    const val SOUND_ENABLED_KEY = "sound_enabled_v1"
    const val AI_COACH_ENABLED_KEY = "ai_coach_enabled_v1"
    const val TRAINING_MODE_KEY = "training_mode_v1"
    const val ANIMATION_SPEED_KEY = "animation_speed_v1"
    const val CARD_BACK_STYLE_KEY = "card_back_style_v1"
    const val FOUR_COLOR_SUITS_KEY = "four_color_suits_v1"
    const val SAVED_CUSTOM_PALETTES_KEY = "saved_custom_palettes_v1"

    fun readMode(prefs: SharedPreferences): ThemeMode =
        ThemeMode.fromKey(prefs.getString(THEME_MODE_KEY, ThemeMode.SYSTEM.key))

    fun writeMode(prefs: SharedPreferences, value: ThemeMode) {
        prefs.edit().putString(THEME_MODE_KEY, value.key).apply()
    }


    fun readSystemTheme(prefs: SharedPreferences): Boolean =
        if (prefs.contains(SYSTEM_THEME_KEY)) {
            prefs.getBoolean(SYSTEM_THEME_KEY, false)
        } else {
            readMode(prefs) == ThemeMode.SYSTEM
        }

    fun writeSystemTheme(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(SYSTEM_THEME_KEY, enabled).apply()
    }

    fun readAmoledBlack(prefs: SharedPreferences): Boolean =
        prefs.getBoolean(AMOLED_BLACK_KEY, false)

    fun writeAmoledBlack(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(AMOLED_BLACK_KEY, enabled).apply()
    }

    fun readMonochrome(prefs: SharedPreferences): Boolean =
        prefs.getBoolean(MONOCHROME_KEY, false)

    fun writeMonochrome(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(MONOCHROME_KEY, enabled).apply()
    }

    fun readHapticLevel(prefs: SharedPreferences): Int =
        prefs.getInt(HAPTIC_LEVEL_KEY, 2).coerceIn(0, 3)

    fun writeHapticLevel(prefs: SharedPreferences, level: Int) {
        prefs.edit().putInt(HAPTIC_LEVEL_KEY, level.coerceIn(0, 3)).apply()
    }

    fun readLanguage(prefs: SharedPreferences): String =
        prefs.getString(APP_LANGUAGE_KEY, "") ?: ""

    fun writeLanguage(prefs: SharedPreferences, tag: String) {
        prefs.edit().putString(APP_LANGUAGE_KEY, tag).apply()
    }

    fun readSoundEnabled(prefs: SharedPreferences): Boolean =
        prefs.getBoolean(SOUND_ENABLED_KEY, true)

    fun writeSoundEnabled(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(SOUND_ENABLED_KEY, enabled).apply()
    }

    fun readAiCoachEnabled(prefs: SharedPreferences): Boolean =
        prefs.getBoolean(AI_COACH_ENABLED_KEY, true)

    fun writeAiCoachEnabled(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(AI_COACH_ENABLED_KEY, enabled).apply()
    }

    fun readTrainingMode(prefs: SharedPreferences): Boolean =
        prefs.getBoolean(TRAINING_MODE_KEY, false)

    fun writeTrainingMode(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(TRAINING_MODE_KEY, enabled).apply()
    }

    // 0 = Fast, 1 = Normal, 2 = Slow
    fun readAnimationSpeed(prefs: SharedPreferences): Int =
        prefs.getInt(ANIMATION_SPEED_KEY, 1).coerceIn(0, 2)

    fun writeAnimationSpeed(prefs: SharedPreferences, speed: Int) {
        prefs.edit().putInt(ANIMATION_SPEED_KEY, speed.coerceIn(0, 2)).apply()
    }

    // 0 = Classic, 1 = Geometric, 2 = Pixel Dots, 3 = Royal
    fun readCardBackStyle(prefs: SharedPreferences): Int =
        prefs.getInt(CARD_BACK_STYLE_KEY, 0).coerceIn(0, 3)

    fun writeCardBackStyle(prefs: SharedPreferences, style: Int) {
        prefs.edit().putInt(CARD_BACK_STYLE_KEY, style.coerceIn(0, 3)).apply()
    }

    fun readFourColorSuits(prefs: SharedPreferences): Boolean =
        prefs.getBoolean(FOUR_COLOR_SUITS_KEY, false)

    fun writeFourColorSuits(prefs: SharedPreferences, enabled: Boolean) {
        prefs.edit().putBoolean(FOUR_COLOR_SUITS_KEY, enabled).apply()
    }

    fun readPreset(prefs: SharedPreferences): ThemeColorPreset {
        val legacy = prefs.getString("color_preset_v1", ThemeColorPreset.SYSTEM.name)
        return prefs.getString(COLOR_PRESET_KEY, legacy)
            ?.let { runCatching { ThemeColorPreset.valueOf(it) }.getOrNull() }
            ?: ThemeColorPreset.SYSTEM
    }

    fun writePreset(prefs: SharedPreferences, value: ThemeColorPreset) {
        prefs.edit()
            .putString(COLOR_PRESET_KEY, value.name)
            .putString(PALETTE_ID_KEY, value.name.lowercase())
            .putBoolean(CUSTOM_ENABLED_KEY, false)
            .apply()
    }

    fun readPalette(prefs: SharedPreferences): PaletteOption? =
        prefs.getString(PALETTE_ID_KEY, null)?.let { PaletteCatalog.byId(it) }

    fun writePalette(prefs: SharedPreferences, value: PaletteOption) {
        prefs.edit()
            .putString(PALETTE_ID_KEY, value.id)
            .putBoolean(CUSTOM_ENABLED_KEY, false)
            .apply()
    }

    fun readCustom(prefs: SharedPreferences): CustomPalette? {
        if (!prefs.getBoolean(CUSTOM_ENABLED_KEY, false)) return null
        val primary = prefs.getInt(CUSTOM_PRIMARY_KEY, Int.MIN_VALUE)
        val secondary = prefs.getInt(CUSTOM_SECONDARY_KEY, Int.MIN_VALUE)
        val tertiary = prefs.getInt(CUSTOM_TERTIARY_KEY, Int.MIN_VALUE)
        if (primary == Int.MIN_VALUE || secondary == Int.MIN_VALUE || tertiary == Int.MIN_VALUE) return null
        return CustomPalette(Color(primary), Color(secondary), Color(tertiary))
    }

    fun writeCustom(prefs: SharedPreferences, value: CustomPalette) {
        prefs.edit()
            .putInt(CUSTOM_PRIMARY_KEY, value.primary.toArgb())
            .putInt(CUSTOM_SECONDARY_KEY, value.secondary.toArgb())
            .putInt(CUSTOM_TERTIARY_KEY, value.tertiary.toArgb())
            .putBoolean(CUSTOM_ENABLED_KEY, true)
            .apply()
    }

    fun readSavedCustomPalettes(prefs: SharedPreferences): List<SavedCustomPalette> {
        val raw = prefs.getString(SAVED_CUSTOM_PALETTES_KEY, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { i ->
                val obj = arr.getJSONObject(i)
                SavedCustomPalette(
                    id = obj.getString("id"),
                    name = obj.optString("name", "Custom ${i + 1}"),
                    palette = CustomPalette(
                        primary = Color(obj.getInt("p")),
                        secondary = Color(obj.getInt("s")),
                        tertiary = Color(obj.getInt("t")),
                    ),
                )
            }
        }.getOrDefault(emptyList())
    }

    fun writeSavedCustomPalettes(prefs: SharedPreferences, items: List<SavedCustomPalette>) {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject()
                    .put("id", item.id)
                    .put("name", item.name)
                    .put("p", item.palette.primary.toArgb())
                    .put("s", item.palette.secondary.toArgb())
                    .put("t", item.palette.tertiary.toArgb())
            )
        }
        prefs.edit().putString(SAVED_CUSTOM_PALETTES_KEY, arr.toString()).apply()
    }

    fun addSavedCustomPalette(prefs: SharedPreferences, palette: CustomPalette): List<SavedCustomPalette> {
        val current = readSavedCustomPalettes(prefs)
        val id = "custom_${System.currentTimeMillis()}"
        val entry = SavedCustomPalette(
            id = id,
            name = "Custom ${current.size + 1}",
            palette = palette,
        )
        val updated = current + entry
        writeSavedCustomPalettes(prefs, updated)
        return updated
    }

    fun deleteSavedCustomPalette(prefs: SharedPreferences, id: String): List<SavedCustomPalette> {
        val updated = readSavedCustomPalettes(prefs).filterNot { it.id == id }
        writeSavedCustomPalettes(prefs, updated)
        return updated
    }
}