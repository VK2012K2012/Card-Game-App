package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Language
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.HapticsUtil
import com.example.ui.components.MotionScale
import com.example.ui.components.SoundManager
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.palettePreviewTones
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private const val TOTAL_ONBOARDING_STEPS = 3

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
    initialLanguage: String = "",
    onLanguageChange: (String) -> Unit = {},
) {
    val context = LocalContext.current
    var step by remember { mutableIntStateOf(0) }
    var selectedMode by remember { mutableStateOf(initialMode) }
    var selectedSystemColors by remember { mutableStateOf(initialSystemTheme) }
    var selectedAmoledBlack by remember { mutableStateOf(initialAmoledBlack) }
    var selectedPalette by remember { mutableStateOf(initialPalette) }
    var selectedLanguage by remember { mutableStateOf(initialLanguage) }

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

    fun setLanguage(tag: String) {
        selectedLanguage = tag
        onLanguageChange(tag)
    }

    BackHandler(enabled = step > 0) { step = (step - 1).coerceAtLeast(0) }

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
                OnboardingStepIndicator(currentStep = step, totalSteps = TOTAL_ONBOARDING_STEPS)
            }

            val slideDuration = MotionScale.durationMs(340)
            val fadeDuration = MotionScale.durationMs(240)
            AnimatedContent(
                targetState = step,
                modifier = Modifier.weight(1f),
                transitionSpec = {
                    val forward = targetState > initialState
                    (slideInHorizontally(
                        initialOffsetX = { width -> if (forward) width / 2 else -width / 2 },
                        animationSpec = tween(slideDuration, easing = FastOutSlowInEasing),
                    ) + fadeIn(tween(fadeDuration))).togetherWith(
                        slideOutHorizontally(
                            targetOffsetX = { width -> if (forward) -width / 2 else width / 2 },
                            animationSpec = tween(slideDuration, easing = FastOutSlowInEasing),
                        ) + fadeOut(tween(fadeDuration / 2)),
                    )
                },
                label = "onboarding-step",
            ) { currentStep ->
                when (currentStep) {
                    0 -> WelcomeStep()
                    1 -> LanguageStep(
                        selectedLanguage = selectedLanguage,
                        onLanguageSelect = { tag ->
                            HapticsUtil.click(context)
                            SoundManager.playTap()
                            setLanguage(tag)
                        },
                    )
                    else -> CustomizeStep(
                        selectedMode = selectedMode,
                        selectedPalette = selectedPalette,
                        systemColors = selectedSystemColors,
                        amoledBlack = selectedAmoledBlack,
                        onModeChange = {
                            HapticsUtil.click(context)
                            SoundManager.playTap()
                            setMode(it)
                        },
                        onSystemColorsChange = {
                            HapticsUtil.click(context)
                            SoundManager.playTap()
                            setSystemColors(it)
                        },
                        onAmoledBlackChange = {
                            HapticsUtil.click(context)
                            SoundManager.playTap()
                            setAmoledBlack(it)
                        },
                        onPaletteChange = {
                            HapticsUtil.click(context)
                            SoundManager.playTap()
                            setPalette(it)
                        },
                    )
                }
            }

            OnboardingActions(
                step = step,
                totalSteps = TOTAL_ONBOARDING_STEPS,
                onBack = {
                    HapticsUtil.click(context)
                    SoundManager.playTap()
                    step = (step - 1).coerceAtLeast(0)
                },
                onContinue = {
                    HapticsUtil.click(context)
                    if (step < TOTAL_ONBOARDING_STEPS - 1) {
                        SoundManager.playCardDeal()
                        step += 1
                    } else {
                        SoundManager.playWin()
                        onFinish()
                    }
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
    totalSteps: Int,
    onBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val continueInteractions = remember { MutableInteractionSource() }
    val backInteractions = remember { MutableInteractionSource() }
    val continuePressed by continueInteractions.collectIsPressedAsState()
    val backPressed by backInteractions.collectIsPressedAsState()
    val fastSpatialDp = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    val fastSpatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()

    val continueScale by animateFloatAsState(
        targetValue = if (continuePressed) 0.97f else 1f,
        animationSpec = fastSpatialFloat,
        label = "continue-scale",
    )
    // Morph corners gently on press while keeping primary brand colors (no white flash!)
    val continueCorner by animateDpAsState(
        targetValue = if (continuePressed) 16.dp else 36.dp,
        animationSpec = fastSpatialDp,
        label = "continue-corner",
    )
    val backCorner by animateDpAsState(
        targetValue = if (backPressed) 16.dp else 36.dp,
        animationSpec = fastSpatialDp,
        label = "back-corner",
    )
    val isLastStep = step == totalSteps - 1

    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp),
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
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.onboardingBack)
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
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
            contentPadding = PaddingValues(horizontal = 24.dp),
            interactionSource = continueInteractions,
        ) {
            Text(
                text = if (isLastStep) strings.onboardingStartPlaying else strings.onboardingContinue,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun WelcomeStep() {
    val strings = LocalAppStrings.current
    var entered by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { entered = true }
    val copyProgress by animateFloatAsState(
        targetValue = if (entered) 1f else 0f,
        animationSpec = tween(MotionScale.durationMs(480), easing = FastOutSlowInEasing),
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
                translationY = (1f - copyProgress) * 24f
            },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = strings.onboardingWelcomeTitle,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                lineHeight = 46.sp,
            )
            Text(
                text = strings.onboardingWelcomeSubtitle,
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
                FeaturePill(icon = Icons.Default.Style, label = strings.onboardingPillGames)
                FeaturePill(icon = Icons.Default.SmartToy, label = strings.onboardingPillBots)
                FeaturePill(icon = Icons.Default.Palette, label = strings.onboardingPillColors)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LanguageStep(
    selectedLanguage: String,
    onLanguageSelect: (String) -> Unit,
) {
    val strings = LocalAppStrings.current
    val languages = remember(strings) {
        listOf(
            "" to strings.themeSystem,
            "en" to "English",
            "uk" to "Українська",
            "pl" to "Polski",
            "de" to "Deutsch",
            "es" to "Español",
            "fr" to "Français",
            "it" to "Italiano",
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Surface(
            modifier = Modifier.size(52.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp),
                )
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = strings.onboardingLanguageTitle,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = strings.onboardingLanguageSubtitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.height(4.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            languages.forEachIndexed { index, (tag, name) ->
                val selected = selectedLanguage == tag
                SegmentedListItem(
                    onClick = { onLanguageSelect(tag) },
                    shapes = ListItemDefaults.segmentedShapes(index = index, count = languages.size),
                    colors = ListItemDefaults.colors(
                        containerColor = if (selected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                    ),
                    trailingContent = {
                        if (selected) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    },
                    content = {
                        Text(
                            text = name,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                        )
                    },
                )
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
        animationSpec = tween(MotionScale.durationMs(580), easing = FastOutSlowInEasing),
        label = "hero-fan",
    )
    val infinite = rememberInfiniteTransition(label = "hero-ambient")
    val breath by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = MotionScale.durationMs(3200), easing = FastOutSlowInEasing),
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
        modifier = Modifier.size(252.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(236.dp)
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

        Surface(
            modifier = Modifier
                .size(width = 110.dp, height = 158.dp)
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

        Surface(
            modifier = Modifier
                .size(width = 110.dp, height = 158.dp)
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

        Surface(
            modifier = Modifier
                .size(width = 132.dp, height = 186.dp)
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
                        .size(54.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("♥", fontSize = 32.sp, color = MaterialTheme.colorScheme.primary)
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
    val strings = LocalAppStrings.current
    val itemColors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    val modeOptions = remember(strings) {
        listOf(
            Triple(ThemeMode.SYSTEM, strings.themeSystem, Icons.Default.BrightnessAuto),
            Triple(ThemeMode.LIGHT, strings.themeLight, Icons.Default.LightMode),
            Triple(ThemeMode.DARK, strings.themeDark, Icons.Default.DarkMode),
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = strings.onboardingCustomizeTitle,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = strings.onboardingCustomizeSubtitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        // Exact connected Theme Mode + AMOLED block copied from SettingsCustomizerScreen
        Text(strings.themeModeLabel, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            Surface(
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 12.dp, bottomEnd = 12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
                ) {
                    modeOptions.forEachIndexed { index, (mode, label, icon) ->
                        ToggleButton(
                            checked = selectedMode == mode,
                            onCheckedChange = { onModeChange(mode) },
                            shapes = when (index) {
                                0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                                modeOptions.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                            },
                            colors = ToggleButtonDefaults.colors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            ),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .semantics { role = Role.RadioButton },
                        ) {
                            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
                            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
            SegmentedListItem(
                onClick = { onAmoledBlackChange(!amoledBlack) },
                shapes = ListItemDefaults.segmentedShapes(index = 1, count = 2),
                colors = itemColors,
                leadingContent = {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.DarkMode,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                },
                supportingContent = { Text(strings.amoledSubtitle) },
                trailingContent = { Switch(checked = amoledBlack, onCheckedChange = null) },
                content = { Text(strings.amoledTitle, fontWeight = FontWeight.Medium) },
            )
        }

        // Exact connected Default colors + ALL palettes grid copied from SettingsCustomizerScreen
        Text(strings.colorsLabel, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            SegmentedListItem(
                onClick = { onSystemColorsChange(!systemColors) },
                shapes = if (systemColors) {
                    ListItemDefaults.segmentedShapes(index = 0, count = 1)
                } else {
                    ListItemDefaults.segmentedShapes(index = 0, count = 2)
                },
                colors = itemColors,
                leadingContent = {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                },
                supportingContent = { Text(strings.useDefaultColorsSubtitle) },
                trailingContent = { Switch(checked = systemColors, onCheckedChange = null) },
                content = { Text(strings.useDefaultColors, fontWeight = FontWeight.Medium) },
            )
            AnimatedVisibility(
                visible = !systemColors,
                enter = expandVertically(tween(MotionScale.durationMs(320), easing = FastOutSlowInEasing)) +
                    fadeIn(tween(MotionScale.durationMs(240))),
                exit = shrinkVertically(tween(MotionScale.durationMs(260), easing = FastOutSlowInEasing)) +
                    fadeOut(tween(MotionScale.durationMs(180))),
            ) {
                Surface(
                    shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomStart = 24.dp, bottomEnd = 24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        PaletteCatalog.featured.chunked(4).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                rowItems.forEach { option ->
                                    OnboardingPaletteTile(
                                        option = option,
                                        selected = selectedPalette.id == option.id,
                                        onClick = { onPaletteChange(option) },
                                        modifier = Modifier.weight(1f),
                                    )
                                }
                                repeat(4 - rowItems.size) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }
                    }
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
    modifier: Modifier = Modifier,
) {
    val tones = remember(option.id) { palettePreviewTones(option) }
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val cornerRadius by animateDpAsState(
        targetValue = when {
            pressed -> 12.dp
            selected -> 22.dp
            else -> 18.dp
        },
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
        label = "onboardingSwatchCorner",
    )
    val tileBg by animateColorAsState(
        targetValue = if (selected) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f)
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "onboardingSwatchBg",
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(tileBg)
            .then(
                if (selected) {
                    Modifier.border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(cornerRadius))
                } else {
                    Modifier
                }
            )
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier.size(44.dp),
            contentAlignment = Alignment.Center,
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val p = tones.getOrElse(0) { option.seed }
                val s = tones.getOrElse(1) { option.secondarySeed }
                val t = tones.getOrElse(2) { option.tertiarySeed }
                drawArc(color = p, startAngle = 180f, sweepAngle = 180f, useCenter = true)
                drawArc(color = s, startAngle = 90f, sweepAngle = 90f, useCenter = true)
                drawArc(color = t, startAngle = 0f, sweepAngle = 90f, useCenter = true)
            }
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(13.dp),
                    )
                }
            }
        }
        Text(
            text = option.title.substringBefore(" "),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
        )
    }
}
