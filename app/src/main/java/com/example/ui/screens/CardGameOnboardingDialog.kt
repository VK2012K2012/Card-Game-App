package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.HapticsUtil
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.palettePreviewTones
import com.example.ui.theme.previewOnColor
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CardGameOnboardingDialog(
    initialMode: ThemeMode,
    initialSystemTheme: Boolean,
    initialAmoledBlack: Boolean,
    initialPalette: PaletteOption,
    onModeChange: (ThemeMode) -> Unit,
    onSystemThemeChange: (Boolean) -> Unit,
    onAmoledBlackChange: (Boolean) -> Unit,
    onPaletteChange: (PaletteOption) -> Unit,
    onFinish: () -> Unit,
) {
    val context = LocalContext.current
    var step by remember { mutableIntStateOf(0) }
    var selectedMode by remember { mutableStateOf(initialMode) }
    var selectedSystemColors by remember { mutableStateOf(initialSystemTheme) }
    var selectedAmoledBlack by remember { mutableStateOf(initialAmoledBlack) }
    var selectedPalette by remember { mutableStateOf(initialPalette) }

    fun setMode(mode: ThemeMode) {
        selectedMode = mode
        if (mode == ThemeMode.LIGHT) selectedAmoledBlack = false
        onModeChange(mode)
    }

    fun setSystemColors(enabled: Boolean) {
        selectedSystemColors = enabled
        onSystemThemeChange(enabled)
    }

    fun setAmoledBlack(enabled: Boolean) {
        selectedAmoledBlack = enabled
        onAmoledBlackChange(enabled)
    }

    fun setPalette(palette: PaletteOption) {
        selectedPalette = palette
        selectedSystemColors = false
        onSystemThemeChange(false)
        onPaletteChange(palette)
    }

    BackHandler(enabled = step > 0) { step = 0 }

    // Inline full-screen Material 3 Expressive surface (shows immediately on Frame 1, no delayed Dialog window)
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                ) {
                    Text(
                        text = "CARD GAME HUB",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp,
                    )
                }
                OnboardingStepIndicator(currentStep = step, totalSteps = 2)
            }

            val stepOffsetSpec = MaterialTheme.motionScheme.defaultSpatialSpec<IntOffset>()
            val stepFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
            val stepFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
            AnimatedContent(
                targetState = step,
                modifier = Modifier.weight(1f),
                transitionSpec = {
                    val forward = targetState > initialState
                    (slideInHorizontally(
                        initialOffsetX = { width -> if (forward) width / 3 else -width / 3 },
                        animationSpec = stepOffsetSpec,
                    ) + fadeIn(stepFadeIn)).togetherWith(
                        slideOutHorizontally(
                            targetOffsetX = { width -> if (forward) -width / 3 else width / 3 },
                            animationSpec = stepOffsetSpec,
                        ) + fadeOut(stepFadeOut),
                    )
                },
                label = "onboarding-step",
            ) { currentStep ->
                when (currentStep) {
                    0 -> WelcomeStep()
                    else -> CustomizeStep(
                        selectedMode = selectedMode,
                        selectedPalette = selectedPalette,
                        systemColors = selectedSystemColors,
                        amoledBlack = selectedAmoledBlack,
                        onModeChange = ::setMode,
                        onSystemColorsChange = ::setSystemColors,
                        onAmoledBlackChange = ::setAmoledBlack,
                        onPaletteChange = ::setPalette,
                    )
                }
            }

            OnboardingActions(
                step = step,
                onBack = {
                    HapticsUtil.click(context)
                    step = 0
                },
                onContinue = {
                    HapticsUtil.click(context)
                    if (step == 0) step = 1 else onFinish()
                },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun OnboardingStepIndicator(currentStep: Int, totalSteps: Int) {
    val spatialDp = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(totalSteps) { index ->
            val active = index == currentStep
            val width by animateDpAsState(
                targetValue = if (active) 28.dp else 10.dp,
                animationSpec = spatialDp,
                label = "step-pill-width",
            )
            Surface(
                modifier = Modifier.height(10.dp).width(width),
                shape = CircleShape,
                color = if (active) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                },
            ) {}
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun OnboardingActions(
    step: Int,
    onBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val continueInteractions = remember { MutableInteractionSource() }
    val backInteractions = remember { MutableInteractionSource() }
    val continuePressed by continueInteractions.collectIsPressedAsState()
    val backPressed by backInteractions.collectIsPressedAsState()
    val fastSpatialDp = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    val fastSpatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()

    val continueScale by animateFloatAsState(
        targetValue = if (continuePressed) 0.96f else 1f,
        animationSpec = fastSpatialFloat,
        label = "continue-scale",
    )
    // Fully rounded pill by default (36.dp), tight contrasting corners on press (14.dp) — Pixel Setup feel
    val continueCorner by animateDpAsState(
        targetValue = if (continuePressed) 14.dp else 36.dp,
        animationSpec = fastSpatialDp,
        label = "continue-corner",
    )
    val continueBg by animateColorAsState(
        targetValue = if (continuePressed) {
            MaterialTheme.colorScheme.onBackground
        } else {
            MaterialTheme.colorScheme.primary
        },
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "continue-bg",
    )
    val continueFg by animateColorAsState(
        targetValue = if (continuePressed) {
            MaterialTheme.colorScheme.background
        } else {
            MaterialTheme.colorScheme.onPrimary
        },
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "continue-fg",
    )
    val backCorner by animateDpAsState(
        targetValue = if (backPressed) 14.dp else 36.dp,
        animationSpec = fastSpatialDp,
        label = "back-corner",
    )

    Row(
        modifier = Modifier.fillMaxWidth().height(68.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (step > 0) {
            Button(
                modifier = Modifier.weight(0.72f).fillMaxHeight(),
                onClick = onBack,
                shape = RoundedCornerShape(backCorner),
                colors = ButtonDefaults.filledTonalButtonColors(),
                contentPadding = PaddingValues(0.dp),
                interactionSource = backInteractions,
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        }
        Button(
            modifier = Modifier
                .weight(if (step > 0) 2f else 1f)
                .fillMaxHeight()
                .graphicsLayer { scaleX = continueScale; scaleY = continueScale },
            onClick = onContinue,
            shape = RoundedCornerShape(continueCorner),
            colors = ButtonDefaults.buttonColors(
                containerColor = continueBg,
                contentColor = continueFg,
            ),
            contentPadding = PaddingValues(horizontal = 24.dp),
            interactionSource = continueInteractions,
        ) {
            Text(
                text = if (step == 0) "Continue" else "Start playing",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun WelcomeStep() {
    var entered by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { entered = true }
    val copyProgress by animateFloatAsState(
        targetValue = if (entered) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "welcome-copy-entrance",
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        PixelExpressiveCardHero(entered = entered)
        Spacer(Modifier.height(26.dp))
        Column(
            modifier = Modifier.graphicsLayer {
                alpha = copyProgress.coerceIn(0f, 1f)
                translationY = (1f - copyProgress) * 20f
            },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "Your table\nis ready.",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                lineHeight = 46.sp,
            )
            Text(
                text = "Durak, Hearts, Spades, Blackjack and more — offline, crisp, and built for Material 3 Expressive.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 10.dp),
            )
            Spacer(Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FeaturePill(icon = Icons.Default.Style, label = "7 games")
                FeaturePill(icon = Icons.Default.SmartToy, label = "Smart bots")
                FeaturePill(icon = Icons.Default.Palette, label = "Your colors")
            }
        }
    }
}

@Composable
private fun FeaturePill(icon: ImageVector, label: String) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PixelExpressiveCardHero(entered: Boolean) {
    val fanProgress by animateFloatAsState(
        targetValue = if (entered) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "hero-fan",
    )
    val infinite = rememberInfiniteTransition(label = "hero-ambient")
    val breath by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "hero-breath",
    )
    val sealShape = remember(breath) {
        GenericShape { size, _ ->
            val cx = size.width / 2f
            val cy = size.height / 2f
            val baseR = minOf(cx, cy) * 0.90f
            val amp = minOf(cx, cy) * (0.07f + 0.05f * breath)
            val steps = 96
            for (i in 0..steps) {
                val theta = (i.toFloat() / steps) * (2.0 * PI)
                val r = baseR + amp * cos(10 * theta).toFloat()
                val x = cx + r * cos(theta).toFloat()
                val y = cy + r * sin(theta).toFloat()
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }
    }
    val glowPrimary = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
    val glowSecondary = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.48f)

    Box(
        modifier = Modifier.size(268.dp),
        contentAlignment = Alignment.Center,
    ) {
        // Large Pixel-style scalloped expressive medallion backdrop
        Box(
            modifier = Modifier
                .size(252.dp)
                .graphicsLayer {
                    val s = 0.90f + 0.10f * fanProgress + 0.02f * breath
                    scaleX = s
                    scaleY = s
                    rotationZ = breath * 8f
                }
                .clip(sealShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(glowPrimary, glowSecondary),
                        center = Offset(120f, 120f),
                        radius = 360f,
                    )
                )
        )

        // Left fanned card (Spades)
        Surface(
            modifier = Modifier
                .size(width = 116.dp, height = 166.dp)
                .graphicsLayer {
                    translationX = -54f * fanProgress * density * 0.35f
                    translationY = 14f * fanProgress
                    rotationZ = -18f * fanProgress
                },
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            shadowElevation = 4.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("Q", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
                Text("♠", modifier = Modifier.align(Alignment.CenterHorizontally), style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
                Text("♠", modifier = Modifier.align(Alignment.End), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSecondaryContainer)
            }
        }

        // Right fanned card (Clubs)
        Surface(
            modifier = Modifier
                .size(width = 116.dp, height = 166.dp)
                .graphicsLayer {
                    translationX = 54f * fanProgress * density * 0.35f
                    translationY = 16f * fanProgress
                    rotationZ = 18f * fanProgress
                },
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.tertiaryContainer,
            shadowElevation = 4.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("K", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onTertiaryContainer)
                Text("♣", modifier = Modifier.align(Alignment.CenterHorizontally), style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.onTertiaryContainer)
                Text("♣", modifier = Modifier.align(Alignment.End), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onTertiaryContainer)
            }
        }

        // Center hero card (Ace of Hearts)
        Surface(
            modifier = Modifier
                .size(width = 138.dp, height = 194.dp)
                .graphicsLayer {
                    translationY = (-6f + breath * -5f) * fanProgress
                },
            shape = RoundedCornerShape(26.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            shadowElevation = 10.dp,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(15.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("A", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                    Text("♥", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                }
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("♥", fontSize = 34.sp, color = MaterialTheme.colorScheme.primary)
                }
                Text(
                    text = "A",
                    modifier = Modifier.align(Alignment.End),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CustomizeStep(
    selectedMode: ThemeMode,
    systemColors: Boolean,
    amoledBlack: Boolean,
    selectedPalette: PaletteOption,
    onModeChange: (ThemeMode) -> Unit,
    onSystemColorsChange: (Boolean) -> Unit,
    onAmoledBlackChange: (Boolean) -> Unit,
    onPaletteChange: (PaletteOption) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Make it yours",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Theme mode and colors stay separate — change anytime in Settings.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        // Theme Mode (separate from colors)
        Text("THEME", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
        ) {
            val hapticCtx = LocalContext.current
            val modes = listOf(ThemeMode.SYSTEM to "Auto", ThemeMode.LIGHT to "Light", ThemeMode.DARK to "Dark")
            modes.forEachIndexed { index, (mode, label) ->
                ToggleButton(
                    checked = selectedMode == mode,
                    onCheckedChange = {
                        HapticsUtil.click(hapticCtx)
                        onModeChange(mode)
                    },
                    shapes = when (index) {
                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                        modes.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                    },
                    colors = ToggleButtonDefaults.colors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .semantics { role = Role.RadioButton },
                ) {
                    Text(label)
                }
            }
        }
        SegmentedListItem(
            onClick = { onAmoledBlackChange(!amoledBlack) },
            shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            leadingContent = { Icon(Icons.Default.DarkMode, contentDescription = null) },
            supportingContent = { Text("True black #000000 when dark theme is active") },
            trailingContent = { Switch(checked = amoledBlack, onCheckedChange = null) },
            content = { Text("AMOLED black") },
        )

        // Colors (separate from theme mode!)
        Text("COLORS", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        SegmentedListItem(
            onClick = { onSystemColorsChange(!systemColors) },
            shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            supportingContent = { Text("Use system default colors") },
            trailingContent = { Switch(checked = systemColors, onCheckedChange = null) },
            content = { Text("Default colors") },
        )
        if (!systemColors) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.heightIn(min = 140.dp, max = 210.dp),
                contentPadding = PaddingValues(vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(PaletteCatalog.featured.take(6), key = { it.id }) { option ->
                    OnboardingPaletteTile(
                        option = option,
                        selected = selectedPalette.id == option.id,
                        onClick = { onPaletteChange(option) },
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun OnboardingPaletteTile(
    option: PaletteOption,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val spatialDp = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    val spatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val corner by animateDpAsState(
        targetValue = if (selected) 14.dp else 24.dp,
        animationSpec = spatialDp,
        label = "onboarding-swatch-corner",
    )
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.04f else 1f,
        animationSpec = spatialFloat,
        label = "onboarding-swatch-scale",
    )
    val container by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Color>(),
        label = "onboarding-swatch-bg",
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(corner))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(corner),
        color = container,
        border = if (selected) {
            BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.50f))
        } else {
            null
        },
    ) {
        Box(contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(44.dp)) {
                val tones = palettePreviewTones(option)
                val sweep = 360f / tones.size
                tones.forEachIndexed { index, color ->
                    drawArc(
                        color = color,
                        startAngle = index * sweep - 90f,
                        sweepAngle = sweep,
                        useCenter = true,
                    )
                }
            }
            if (selected) {
                Surface(shape = CircleShape, color = previewOnColor(option.seed)) {
                    Icon(Icons.Default.Check, contentDescription = "Selected", modifier = Modifier.padding(6.dp))
                }
            }
        }
    }
}
