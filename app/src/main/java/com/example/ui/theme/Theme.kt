package com.example.ui.theme

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CardGameTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = true,
    colorPreset: ThemeColorPreset = ThemeColorPreset.SYSTEM,
    paletteOption: PaletteOption? = null,
    customPalette: CustomPalette? = null,
    amoledBlack: Boolean = false,
    monochrome: Boolean = false,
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
        monochrome,
        context,
    ) {
        when {
            monochrome -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                if (effectiveDark) {
                    dynamicDarkColorScheme(context).withManualDarkBackground(amoledBlack)
                } else {
                    dynamicLightColorScheme(context).withManualLightBackground()
                }
            } else {
                monochromeScheme(effectiveDark, amoledBlack)
            }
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
            themeMode == ThemeMode.SYSTEM && dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                if (effectiveDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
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
    val animatedSecondary by animateColorAsState(
        targetValue = colorScheme.secondary,
        animationSpec = effectsSpec,
        label = "themeSecondary",
    )
    val animatedSurfaceContainer by animateColorAsState(
        targetValue = colorScheme.surfaceContainer,
        animationSpec = effectsSpec,
        label = "themeSurfaceContainer",
    )
    val animatedSurfaceContainerLow by animateColorAsState(
        targetValue = colorScheme.surfaceContainerLow,
        animationSpec = effectsSpec,
        label = "themeSurfaceContainerLow",
    )
    val animatedPrimaryContainer by animateColorAsState(
        targetValue = colorScheme.primaryContainer,
        animationSpec = effectsSpec,
        label = "themePrimaryContainer",
    )
    val animatedOnPrimaryContainer by animateColorAsState(
        targetValue = colorScheme.onPrimaryContainer,
        animationSpec = effectsSpec,
        label = "themeOnPrimaryContainer",
    )
    val animatedSecondaryContainer by animateColorAsState(
        targetValue = colorScheme.secondaryContainer,
        animationSpec = effectsSpec,
        label = "themeSecondaryContainer",
    )
    val animatedOnSecondaryContainer by animateColorAsState(
        targetValue = colorScheme.onSecondaryContainer,
        animationSpec = effectsSpec,
        label = "themeOnSecondaryContainer",
    )
    val resolvedScheme = remember(
        colorScheme,
        animatedPrimary,
        animatedSecondary,
        animatedBackground,
        animatedSurface,
        animatedSurfaceContainer,
        animatedSurfaceContainerLow,
        animatedPrimaryContainer,
        animatedOnPrimaryContainer,
        animatedSecondaryContainer,
        animatedOnSecondaryContainer,
    ) {
        colorScheme.copy(
            primary = animatedPrimary,
            secondary = animatedSecondary,
            background = animatedBackground,
            surface = animatedSurface,
            surfaceContainer = animatedSurfaceContainer,
            surfaceContainerLow = animatedSurfaceContainerLow,
            primaryContainer = animatedPrimaryContainer,
            onPrimaryContainer = animatedOnPrimaryContainer,
            secondaryContainer = animatedSecondaryContainer,
            onSecondaryContainer = animatedOnSecondaryContainer,
        )
    }

    MaterialExpressiveTheme(
        colorScheme = resolvedScheme,
        motionScheme = motionScheme,
        typography = if (useRobotoFlex) GoogleSansFlexTypography else CardGameTypography,
        shapes = CardGameShapes,
        content = content,
    )
}

private fun ColorScheme.withManualLightBackground(): ColorScheme = copy(
    surfaceContainerLowest = Color(0xFFFFFFFF),
)

private fun ColorScheme.withManualDarkBackground(amoledBlack: Boolean): ColorScheme = if (amoledBlack) {
    copy(
        background = Color.Black,
        surface = Color.Black,
        surfaceContainerLowest = Color.Black,
        surfaceContainerLow = tintSurface(Color(0xFF0A0A0A), primary, 0.04f),
        surfaceContainer = tintSurface(Color(0xFF141414), primary, 0.06f),
        surfaceContainerHigh = tintSurface(Color(0xFF1E1E1E), primary, 0.08f),
        surfaceContainerHighest = tintSurface(Color(0xFF282828), primary, 0.10f),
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
