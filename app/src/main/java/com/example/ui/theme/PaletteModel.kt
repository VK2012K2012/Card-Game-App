package com.example.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

enum class ThemeMode(val key: String, val title: String) {
    SYSTEM("system", "System"),
    LIGHT("light", "Light"),
    DARK("dark", "Dark");

    companion object {
        fun fromKey(value: String?): ThemeMode = entries.firstOrNull { it.key == value } ?: SYSTEM
    }
}

data class CustomPalette(
    val primary: Color,
    val secondary: Color,
    val tertiary: Color,
)

data class PaletteOption(
    val id: String,
    val title: String,
    val seed: Color,
    val secondarySeed: Color,
    val tertiarySeed: Color,
    val lightScheme: ColorScheme,
    val darkScheme: ColorScheme,
)

private val curatedPaletteOptions = listOf(
    materialPalette("pixel-blue", "Blue", 0xFF1A73E8, 0xFF545F71, 0xFF006874),
    materialPalette("lavender", "Lavender", 0xFF7C52D6, 0xFF625B71, 0xFF7D5260),
    materialPalette("sage-green", "Sage", 0xFF1B8A3C, 0xFF4F6352, 0xFF3A6470),
    materialPalette("ocean-teal", "Teal", 0xFF008989, 0xFF4A6363, 0xFF4B607C),
    materialPalette("terracotta", "Terracotta", 0xFFC84B28, 0xFF77574D, 0xFF6B5D2F),
    materialPalette("sunset-gold", "Amber", 0xFFB87900, 0xFF6D5C3F, 0xFF4C6545),
    materialPalette("berry-rose", "Rose", 0xFFC2386E, 0xFF74565F, 0xFF7C5635),
    materialPalette("obsidian", "Obsidian", 0xFF5C6B7A, 0xFF4B5563, 0xFF6B7280),
)

private fun materialPalette(
    id: String,
    title: String,
    primarySeed: Long,
    secondarySeed: Long,
    tertiarySeed: Long,
): PaletteOption {
    val primary = Color(primarySeed)
    val secondary = Color(secondarySeed)
    val tertiary = Color(tertiarySeed)
    return PaletteOption(
        id = id,
        title = title,
        seed = primary,
        secondarySeed = secondary,
        tertiarySeed = tertiary,
        lightScheme = schemeFromSeeds(primary, secondary, tertiary, dark = false),
        darkScheme = schemeFromSeeds(primary, secondary, tertiary, dark = true),
    )
}

object PaletteCatalog {
    val featured: List<PaletteOption> = curatedPaletteOptions
    val all: List<PaletteOption> = curatedPaletteOptions

    fun byId(id: String?): PaletteOption {
        val legacyId = when (id) {
            "auto", "ocean", "indigo", "tech-dashboard", "royal-blue" -> "pixel-blue"
            "violet", "iris-violet" -> "lavender"
            "forest", "modern-library", "vineyard-evergreen", "winter-evergreen", "emerald-felt" -> "sage-green"
            "coral", "sunset", "autumn-terrace", "burgundy-gold", "crimson-club" -> "terracotta"
            "amber", "amber-gold" -> "sunset-gold"
            "teal", "museum-velvet", "botanical-foil", "teal-lagoon" -> "ocean-teal"
            "pink", "coastal-wedding", "rose-quartz" -> "berry-rose"
            else -> id
        }
        return all.firstOrNull { it.id == legacyId } ?: featured.first()
    }
}

fun palettePreviewTones(option: PaletteOption): List<Color> = listOf(
    option.seed,
    option.secondarySeed,
    option.tertiarySeed,
    option.lightScheme.surfaceVariant,
)

fun lightSchemeForPalette(palette: PaletteOption): ColorScheme = palette.lightScheme

fun darkSchemeForPalette(palette: PaletteOption): ColorScheme = palette.darkScheme

fun lightSchemeForCustom(palette: CustomPalette): ColorScheme = schemeFromSeeds(
    palette.primary,
    palette.secondary,
    palette.tertiary,
    dark = false,
)

fun darkSchemeForCustom(palette: CustomPalette): ColorScheme = schemeFromSeeds(
    palette.primary,
    palette.secondary,
    palette.tertiary,
    dark = true,
)

fun contrastRatio(foreground: Color, background: Color): Double {
    val first = relativeLuminance(foreground)
    val second = relativeLuminance(background)
    return (max(first, second) + 0.05) / (min(first, second) + 0.05)
}

fun isContrastAccessible(foreground: Color, background: Color, minimum: Double = 4.5): Boolean =
    contrastRatio(foreground, background) >= minimum

fun hsvColorForThemeEditor(hue: Float, saturation: Float, value: Float): Color =
    hsvToColor(hue, saturation, value)

fun previewOnColor(background: Color): Color = bestOnColor(background)

fun ColorScheme.hasAccessiblePrimaryRoles(): Boolean =
    isContrastAccessible(onPrimary, primary) &&
        isContrastAccessible(onPrimaryContainer, primaryContainer) &&
        isContrastAccessible(onSurface, surface) &&
        contrastRatio(onSurfaceVariant, surfaceVariant) >= 3.0

private fun schemeFromSeeds(
    primarySeed: Color,
    secondarySeed: Color,
    tertiarySeed: Color,
    dark: Boolean,
): ColorScheme {
    val primary = if (dark) tintSurface(primarySeed, Color(0xFFFFFFFF), 0.44f) else primarySeed
    val secondary = if (dark) tintSurface(secondarySeed, Color(0xFFFFFFFF), 0.42f) else secondarySeed
    val tertiary = if (dark) tintSurface(tertiarySeed, Color(0xFFFFFFFF), 0.46f) else tertiarySeed
    val primaryContainer = if (dark) tintSurface(Color(0xFF16181F), primarySeed, 0.42f) else tintSurface(Color(0xFFFFFFFF), primarySeed, 0.16f)
    val secondaryContainer = if (dark) tintSurface(Color(0xFF16181F), secondarySeed, 0.36f) else tintSurface(Color(0xFFFFFFFF), secondarySeed, 0.14f)
    val tertiaryContainer = if (dark) tintSurface(Color(0xFF16181F), tertiarySeed, 0.38f) else tintSurface(Color(0xFFFFFFFF), tertiarySeed, 0.16f)
    val darkBackground = tintSurface(Color(0xFF111216), primarySeed, 0.05f)
    val darkSurface = tintSurface(Color(0xFF15161B), primarySeed, 0.06f)
    val darkSurfaceLow = tintSurface(Color(0xFF1B1C22), primarySeed, 0.07f)
    val darkSurfaceContainer = tintSurface(Color(0xFF212229), primarySeed, 0.08f)
    val darkSurfaceHigh = tintSurface(Color(0xFF2B2C35), primarySeed, 0.09f)
    val darkSurfaceHighest = tintSurface(Color(0xFF353742), primarySeed, 0.10f)

    return if (dark) {
        darkColorScheme(
            primary = primary,
            onPrimary = bestOnColor(primary),
            primaryContainer = primaryContainer,
            onPrimaryContainer = bestOnColor(primaryContainer),
            secondary = secondary,
            onSecondary = bestOnColor(secondary),
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = bestOnColor(secondaryContainer),
            tertiary = tertiary,
            onTertiary = bestOnColor(tertiary),
            tertiaryContainer = tertiaryContainer,
            onTertiaryContainer = bestOnColor(tertiaryContainer),
            background = darkBackground,
            onBackground = Color(0xFFE6E5DC),
            surface = darkSurface,
            onSurface = Color(0xFFE6E5DC),
            surfaceVariant = darkSurfaceHigh,
            onSurfaceVariant = Color(0xFFD6DBE3),
            outline = Color(0xFFB2B9B0),
            outlineVariant = tintSurface(Color(0xFF474B5A), primarySeed, 0.12f),
            surfaceDim = darkBackground,
            surfaceBright = darkSurfaceHighest,
            surfaceContainerLowest = Color(0xFF0B0A0D),
            surfaceContainerLow = darkSurfaceLow,
            surfaceContainer = darkSurfaceContainer,
            surfaceContainerHigh = darkSurfaceHigh,
            surfaceContainerHighest = darkSurfaceHighest,
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = bestOnColor(primary),
            primaryContainer = primaryContainer,
            onPrimaryContainer = bestOnColor(primaryContainer),
            secondary = secondary,
            onSecondary = bestOnColor(secondary),
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = bestOnColor(secondaryContainer),
            tertiary = tertiary,
            onTertiary = bestOnColor(tertiary),
            tertiaryContainer = tertiaryContainer,
            onTertiaryContainer = bestOnColor(tertiaryContainer),
            background = tintSurface(Color(0xFFF8F9FC), primarySeed, 0.02f),
            onBackground = Color(0xFF191C22),
            surface = tintSurface(Color(0xFFFFFFFF), primarySeed, 0.015f),
            onSurface = Color(0xFF191C22),
            surfaceVariant = tintSurface(Color(0xFFE5E8F0), primarySeed, 0.04f),
            onSurfaceVariant = Color(0xFF444854),
            outline = Color(0xFF737784),
            outlineVariant = Color(0xFFC4C8D4),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = tintSurface(Color(0xFFF3F5FA), primarySeed, 0.025f),
            surfaceContainer = tintSurface(Color(0xFFECEFF6), primarySeed, 0.035f),
            surfaceContainerHigh = tintSurface(Color(0xFFE6EAF3), primarySeed, 0.045f),
            surfaceContainerHighest = tintSurface(Color(0xFFDFE4EF), primarySeed, 0.055f),
        )
    }
}

private fun tintSurface(base: Color, tint: Color, amount: Float): Color {
    val fraction = amount.coerceIn(0f, 1f)
    return Color(
        red = base.red + (tint.red - base.red) * fraction,
        green = base.green + (tint.green - base.green) * fraction,
        blue = base.blue + (tint.blue - base.blue) * fraction,
        alpha = 1f,
    )
}

private fun bestOnColor(background: Color): Color =
    if (contrastRatio(Color.White, background) >= contrastRatio(Color.Black, background)) {
        Color.White
    } else {
        Color.Black
    }

private fun accessibleTone(color: Color, preferred: Float): Color {
    val candidates = (0..100)
        .map { it.toFloat() }
        .sortedBy { abs(it - preferred) }
    return candidates
        .map { tone(color, it) }
        .firstOrNull { contrastRatio(bestOnColor(it), it) >= 4.5 }
        ?: tone(color, preferred)
}

private fun tone(color: Color, valuePercent: Float): Color {
    val hsv = colorToHsv(color)
    hsv[2] = (valuePercent / 100f).coerceIn(0f, 1f)
    return hsvToColor(hsv[0], hsv[1], hsv[2])
}

private fun rotateHue(color: Color, degrees: Float): Color {
    val hsv = colorToHsv(color)
    hsv[0] = (hsv[0] + degrees).mod(360f)
    return hsvToColor(hsv[0], hsv[1], hsv[2])
}

private fun colorToHsv(color: Color): FloatArray {
    val red = color.red
    val green = color.green
    val blue = color.blue
    val maximum = maxOf(red, green, blue)
    val minimum = minOf(red, green, blue)
    val delta = maximum - minimum
    val hue = when {
        delta == 0f -> 0f
        maximum == red -> (60f * ((green - blue) / delta)).mod(360f)
        maximum == green -> 60f * ((blue - red) / delta + 2f)
        else -> 60f * ((red - green) / delta + 4f)
    }
    val saturation = if (maximum == 0f) 0f else delta / maximum
    return floatArrayOf(if (hue < 0f) hue + 360f else hue, saturation, maximum)
}

private fun hsvToColor(hue: Float, saturation: Float, value: Float): Color {
    val normalizedHue = hue.coerceIn(0f, 360f) / 60f
    val chroma = value * saturation
    val x = chroma * (1f - abs(normalizedHue % 2f - 1f))
    val match = value - chroma
    val rgb = when (normalizedHue.toInt()) {
        0 -> floatArrayOf(chroma, x, 0f)
        1 -> floatArrayOf(x, chroma, 0f)
        2 -> floatArrayOf(0f, chroma, x)
        3 -> floatArrayOf(0f, x, chroma)
        4 -> floatArrayOf(x, 0f, chroma)
        else -> floatArrayOf(chroma, 0f, x)
    }
    return Color(rgb[0] + match, rgb[1] + match, rgb[2] + match, 1f)
}

private fun relativeLuminance(color: Color): Double {
    fun channel(value: Float): Double = if (value <= 0.04045f) {
        value / 12.92
    } else {
        ((value + 0.055) / 1.055).toDouble().pow(2.4)
    }
    return 0.2126 * channel(color.red) + 0.7152 * channel(color.green) + 0.0722 * channel(color.blue)
}

fun monochromeScheme(dark: Boolean, amoledBlack: Boolean = false): ColorScheme =
    if (dark) {
        val bg = if (amoledBlack) Color.Black else Color(0xFF121212)
        val surf = if (amoledBlack) Color.Black else Color(0xFF161616)
        darkColorScheme(
            primary = Color(0xFFE5E5E5),
            onPrimary = Color(0xFF141414),
            primaryContainer = Color(0xFF333333),
            onPrimaryContainer = Color(0xFFF2F2F2),
            secondary = Color(0xFFCFCFCF),
            onSecondary = Color(0xFF1B1B1B),
            secondaryContainer = Color(0xFF2B2B2B),
            onSecondaryContainer = Color(0xFFE8E8E8),
            tertiary = Color(0xFFB8B8B8),
            onTertiary = Color(0xFF1C1C1C),
            tertiaryContainer = Color(0xFF2E2E2E),
            onTertiaryContainer = Color(0xFFEDEDED),
            background = bg,
            onBackground = Color(0xFFECECEC),
            surface = surf,
            onSurface = Color(0xFFECECEC),
            surfaceVariant = Color(0xFF2F2F2F),
            onSurfaceVariant = Color(0xFFD0D0D0),
            outline = Color(0xFF9A9A9A),
            outlineVariant = Color(0xFF4E4E4E),
            surfaceDim = bg,
            surfaceBright = Color(0xFF383838),
            surfaceContainerLowest = if (amoledBlack) Color.Black else Color(0xFF0C0C0C),
            surfaceContainerLow = if (amoledBlack) Color(0xFF0B0B0B) else Color(0xFF1A1A1A),
            surfaceContainer = if (amoledBlack) Color(0xFF141414) else Color(0xFF202020),
            surfaceContainerHigh = if (amoledBlack) Color(0xFF1E1E1E) else Color(0xFF2A2A2A),
            surfaceContainerHighest = if (amoledBlack) Color(0xFF282828) else Color(0xFF343434),
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF222222),
            onPrimary = Color.White,
            primaryContainer = Color(0xFFE2E2E2),
            onPrimaryContainer = Color(0xFF121212),
            secondary = Color(0xFF4F4F4F),
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFEBEBEB),
            onSecondaryContainer = Color(0xFF1E1E1E),
            tertiary = Color(0xFF636363),
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFE6E6E6),
            onTertiaryContainer = Color(0xFF202020),
            background = Color(0xFFF7F7F7),
            onBackground = Color(0xFF161616),
            surface = Color(0xFFFFFFFF),
            onSurface = Color(0xFF161616),
            surfaceVariant = Color(0xFFE6E6E6),
            onSurfaceVariant = Color(0xFF4A4A4A),
            outline = Color(0xFF777777),
            outlineVariant = Color(0xFFC9C9C9),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF2F2F2),
            surfaceContainer = Color(0xFFECECEC),
            surfaceContainerHigh = Color(0xFFE5E5E5),
            surfaceContainerHighest = Color(0xFFDFDFDF),
        )
    }
