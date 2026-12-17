package com.example.ui.theme

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CardGameTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    visualStyle: AppVisualStyle = AppVisualStyle.MATERIAL_3_EXPRESSIVE,
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = true,
    colorPreset: ThemeColorPreset = ThemeColorPreset.SYSTEM,
    paletteOption: PaletteOption? = null,
    customPalette: CustomPalette? = null,
    amoledBlack: Boolean = false,
    useRobotoFlex: Boolean = false,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val effectiveDark = when (themeMode) {
        ThemeMode.SYSTEM -> darkTheme
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val colorScheme = remember(
        themeMode,
        effectiveDark,
        dynamicColor,
        colorPreset,
        paletteOption?.id,
        customPalette,
        amoledBlack,
        context,
    ) {
        when {
            themeMode == ThemeMode.SYSTEM && dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                if (effectiveDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }
            themeMode == ThemeMode.SYSTEM -> if (effectiveDark) DeepForestDarkColors else DeepForestLightColors
            customPalette != null -> if (effectiveDark) {
                darkSchemeForCustom(customPalette).withManualDarkBackground(amoledBlack)
            } else {
                lightSchemeForCustom(customPalette).withManualLightBackground()
            }
            paletteOption != null -> if (effectiveDark) {
                darkSchemeForPalette(paletteOption).withManualDarkBackground(amoledBlack)
            } else {
                lightSchemeForPalette(paletteOption).withManualLightBackground()
            }
            effectiveDark -> darkColorsFor(colorPreset).withManualDarkBackground(amoledBlack)
            else -> lightColorsFor(colorPreset).withManualLightBackground()
        }
    }

    val motionScheme = remember { MotionScheme.expressive() }
    val effectsSpec = motionScheme.defaultEffectsSpec<Color>()
    val animatedPrimary by animateColorAsState(
        targetValue = colorScheme.primary,
        animationSpec = effectsSpec,
        label = "themePrimary",
    )
    val animatedBackground by animateColorAsState(
        targetValue = colorScheme.background,
        animationSpec = effectsSpec,
        label = "themeBackground",
    )
    val animatedSurface by animateColorAsState(
        targetValue = colorScheme.surface,
        animationSpec = effectsSpec,
        label = "themeSurface",
    )
    val resolvedScheme = remember(colorScheme, animatedPrimary, animatedBackground, animatedSurface) {
        colorScheme.copy(
            primary = animatedPrimary,
            background = animatedBackground,
            surface = animatedSurface,
        )
    }

    CompositionLocalProvider(LocalAppVisualStyle provides visualStyle) {
        val typography = if (useRobotoFlex) GoogleSansFlexTypography else CardGameTypography
        if (visualStyle == AppVisualStyle.MATERIAL_3_EXPRESSIVE) {
            MaterialExpressiveTheme(
                colorScheme = resolvedScheme,
                motionScheme = motionScheme,
                typography = typography,
                shapes = CardGameShapes,
                content = content,
            )
        } else {
            MaterialTheme(
                colorScheme = resolvedScheme,
                typography = typography,
                shapes = OneUiShapes,
                content = content,
            )
        }
    }
}

private fun ColorScheme.withManualLightBackground(): ColorScheme = copy(
    surfaceContainerLowest = background,
)

private fun ColorScheme.withManualDarkBackground(amoledBlack: Boolean): ColorScheme = if (amoledBlack) {
    copy(
        background = Color.Black,
        surface = Color.Black,
        surfaceContainerLowest = Color.Black,
        surfaceContainerLow = tintSurface(Color(0xFF080808), primary, 0.05f),
        surfaceContainer = tintSurface(Color(0xFF121212), primary, 0.07f),
        surfaceContainerHigh = tintSurface(Color(0xFF1C1C1C), primary, 0.08f),
        surfaceContainerHighest = tintSurface(Color(0xFF252525), primary, 0.10f),
    )
} else {
    this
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

object CardGameThemeTokens {
    val trumpGold: Color
        @Composable get() = TrumpGold
}
