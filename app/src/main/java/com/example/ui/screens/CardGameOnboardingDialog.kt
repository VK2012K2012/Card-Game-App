package com.example.ui.screens

import android.graphics.Color as AndroidColor
import android.graphics.drawable.ColorDrawable
import android.os.Build

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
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
import androidx.compose.foundation.layout.offset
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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.view.WindowCompat
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.palettePreviewTones
import com.example.ui.theme.previewOnColor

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
    var step by remember { mutableIntStateOf(0) }
    var selectedMode by remember {
        mutableStateOf(if (initialMode == ThemeMode.DARK) ThemeMode.DARK else ThemeMode.LIGHT)
    }
    var selectedSystemTheme by remember { mutableStateOf(initialSystemTheme) }
    var selectedAmoledBlack by remember { mutableStateOf(initialAmoledBlack) }
    var selectedPalette by remember { mutableStateOf(initialPalette) }

    fun setMode(mode: ThemeMode) {
        selectedMode = mode
        selectedSystemTheme = false
        if (mode == ThemeMode.LIGHT) selectedAmoledBlack = false
        onModeChange(mode)
        onSystemThemeChange(false)
    }

    fun setSystemTheme(enabled: Boolean) {
        selectedSystemTheme = enabled
        if (enabled) selectedAmoledBlack = false
        onSystemThemeChange(enabled)
        if (enabled) onAmoledBlackChange(false)
    }

    fun setAmoledBlack(enabled: Boolean) {
        selectedAmoledBlack = enabled
        if (enabled) {
            selectedMode = ThemeMode.DARK
            selectedSystemTheme = false
            onModeChange(ThemeMode.DARK)
            onSystemThemeChange(false)
        }
        onAmoledBlackChange(enabled)
    }

    fun setPalette(palette: PaletteOption) {
        selectedPalette = palette
        onPaletteChange(palette)
    }

    BackHandler(enabled = step > 0) { step = 0 }

    Dialog(
        onDismissRequest = onFinish,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        val dialogView = LocalView.current
        val dialogWindow = (dialogView.parent as? DialogWindowProvider)?.window
        val dialogBackground = MaterialTheme.colorScheme.background
        DisposableEffect(dialogWindow, dialogBackground) {
            dialogWindow?.let { window ->
                WindowCompat.setDecorFitsSystemWindows(window, false)
                window.setBackgroundDrawable(ColorDrawable(AndroidColor.TRANSPARENT))
                window.statusBarColor = AndroidColor.TRANSPARENT
                window.navigationBarColor = AndroidColor.TRANSPARENT
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    window.navigationBarDividerColor = AndroidColor.TRANSPARENT
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    window.isNavigationBarContrastEnforced = false
                }
                val controller = WindowCompat.getInsetsController(window, dialogView)
                val lightBars = dialogBackground.luminance() > 0.5f
                controller.isAppearanceLightStatusBars = lightBars
                controller.isAppearanceLightNavigationBars = lightBars
            }
            onDispose { }
        }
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
                // Expressive top bar with morphing step dots
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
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
                            initialOffsetX = { width -> if (forward) width / 4 else -width / 4 },
                            animationSpec = stepOffsetSpec,
                        ) + fadeIn(stepFadeIn)).togetherWith(
                            slideOutHorizontally(
                                targetOffsetX = { width -> if (forward) -width / 4 else width / 4 },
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
                            onModeChange = ::setMode,
                            systemTheme = selectedSystemTheme,
                            amoledBlack = selectedAmoledBlack,
                            onSystemThemeChange = ::setSystemTheme,
                            onAmoledBlackChange = ::setAmoledBlack,
                            onPaletteChange = ::setPalette,
                        )
                    }
                }

                OnboardingActions(
                    step = step,
                    onBack = { step = 0 },
                    onContinue = { if (step == 0) step = 1 else onFinish() },
                )
            }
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
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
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
    val groupActive = continuePressed || backPressed
    val fastSpatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val fastSpatialDp = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
    val groupScale by animateFloatAsState(
        targetValue = if (groupActive) 0.96f else 1f,
        animationSpec = fastSpatialFloat,
        label = "onboarding-group-scale",
    )
    val outerCorner by animateDpAsState(
        targetValue = if (groupActive) 30.dp else 38.dp,
        animationSpec = fastSpatialDp,
        label = "onboarding-group-outer-corner",
    )
    val innerCorner by animateDpAsState(
        targetValue = if (groupActive) 10.dp else 16.dp,
        animationSpec = fastSpatialDp,
        label = "onboarding-group-inner-corner",
    )

    Row(
        modifier = Modifier.fillMaxWidth().height(72.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (step > 0) {
            Button(
                modifier = Modifier
                    .weight(0.82f)
                    .fillMaxHeight()
                    .graphicsLayer { scaleX = groupScale; scaleY = groupScale },
                onClick = onBack,
                shape = RoundedCornerShape(
                    topStart = outerCorner,
                    bottomStart = outerCorner,
                    topEnd = innerCorner,
                    bottomEnd = innerCorner,
                ),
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
                .graphicsLayer { scaleX = groupScale; scaleY = groupScale },
            onClick = onContinue,
            shape = if (step > 0) {
                RoundedCornerShape(
                    topStart = innerCorner,
                    bottomStart = innerCorner,
                    topEnd = outerCorner,
                    bottomEnd = outerCorner,
                )
            } else {
                RoundedCornerShape(outerCorner)
            },
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 18.dp),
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
        WelcomeHero(entered = entered)
        Spacer(Modifier.height(24.dp))
        Column(
            modifier = Modifier.graphicsLayer {
                alpha = copyProgress.coerceIn(0f, 1f)
                translationY = (1f - copyProgress) * 24f
            },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "Welcome to\nCard Game Hub",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                lineHeight = 42.sp,
            )
            Text(
                text = "Seven classic card games on a crisp, offline-ready Material 3 Expressive table.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp),
            )
            Spacer(Modifier.height(6.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FeaturePill(icon = Icons.Default.Style, label = "7 games")
                FeaturePill(icon = Icons.Default.SmartToy, label = "Smart bots")
                FeaturePill(icon = Icons.Default.Palette, label = "Custom theme")
            }
        }
    }
}

@Composable
private fun FeaturePill(icon: ImageVector, label: String) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(15.dp),
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun WelcomeHero(entered: Boolean) {
    val spatialFloat = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()
    val fanProgress by animateFloatAsState(
        targetValue = if (entered) 1f else 0f,
        animationSpec = spatialFloat,
        label = "welcome-fan-entrance",
    )
    val infiniteTransition = rememberInfiniteTransition(label = "welcome-hero-ambient")
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "hero-float-y",
    )
    val morphProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "hero-badge-morph",
    )
    val badgeShape = remember(morphProgress) {
    GenericShape { size, _ ->
        val cx = size.width / 2f
        val cy = size.height / 2f
        val baseR = minOf(cx, cy) * 0.88f
        val amp = minOf(cx, cy) * (0.09f + 0.05f * morphProgress)
        val steps = 96
        for (i in 0..steps) {
            val theta = (i.toFloat() / steps) * (2.0 * PI)
            val r = baseR + amp * cos(8 * theta).toFloat()
            val x = cx + r * cos(theta).toFloat()
            val y = cy + r * sin(theta).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
}

    val primaryGlow = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
    val tertiaryGlow = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(310.dp),
        contentAlignment = Alignment.Center,
    ) {
        // Soft layered ambient radial glow behind the fanned deck
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(primaryGlow, Color.Transparent),
                    center = Offset(size.width * 0.44f, size.height * 0.50f),
                    radius = size.minDimension * 0.55f,
                ),
                radius = size.minDimension * 0.55f,
                center = Offset(size.width * 0.44f, size.height * 0.50f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(tertiaryGlow, Color.Transparent),
                    center = Offset(size.width * 0.62f, size.height * 0.44f),
                    radius = size.minDimension * 0.42f,
                ),
                radius = size.minDimension * 0.42f,
                center = Offset(size.width * 0.62f, size.height * 0.44f),
            )
        }

        // Left fanned card (Clubs)
        Surface(
            modifier = Modifier
                .size(width = 138.dp, height = 196.dp)
                .graphicsLayer {
                    translationX = -68f * fanProgress * density * 0.35f
                    translationY = (20f + floatOffset * 0.5f) * fanProgress
                    rotationZ = -15f * fanProgress
                    val s = 0.85f + 0.15f * fanProgress
                    scaleX = s
                    scaleY = s
                    alpha = fanProgress.coerceIn(0f, 1f)
                }
                .clip(RoundedCornerShape(26.dp)),
            color = MaterialTheme.colorScheme.tertiaryContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)),
            tonalElevation = 1.dp,
            shadowElevation = 4.dp,
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "K",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                )
                Text(
                    text = "♣",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f),
                )
                Text(
                    text = "♣",
                    modifier = Modifier.align(Alignment.End),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                )
            }
        }

        // Right fanned card (Spades)
        Surface(
            modifier = Modifier
                .size(width = 138.dp, height = 196.dp)
                .graphicsLayer {
                    translationX = 68f * fanProgress * density * 0.35f
                    translationY = (22f - floatOffset * 0.45f) * fanProgress
                    rotationZ = 15f * fanProgress
                    val s = 0.85f + 0.15f * fanProgress
                    scaleX = s
                    scaleY = s
                    alpha = fanProgress.coerceIn(0f, 1f)
                }
                .clip(RoundedCornerShape(26.dp)),
            color = MaterialTheme.colorScheme.secondaryContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)),
            tonalElevation = 2.dp,
            shadowElevation = 4.dp,
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Q",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                Text(
                    text = "♠",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.9f),
                )
                Text(
                    text = "♠",
                    modifier = Modifier.align(Alignment.End),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
            }
        }

        // Center hero card (Ace of Hearts)
        Surface(
            modifier = Modifier
                .size(width = 164.dp, height = 228.dp)
                .graphicsLayer {
                    translationY = floatOffset - (1f - fanProgress) * 32f
                    val s = 0.88f + 0.12f * fanProgress
                    scaleX = s
                    scaleY = s
                }
                .clip(RoundedCornerShape(30.dp)),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.30f)),
            tonalElevation = 6.dp,
            shadowElevation = 10.dp,
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(18.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "A",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = "♥",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    ) {
                        Text(
                            text = "♦",
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }
                Text(
                    text = "♥",
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    style = MaterialTheme.typography.displayLarge,
                    fontSize = 64.sp,
                    color = MaterialTheme.colorScheme.primary,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Text(
                        text = "A",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                    )
                }
            }
        }

        // Morphing Expressive Polygon seal floating at top-right of the hero card
        Surface(
            modifier = Modifier
                .offset(x = 76.dp, y = (-104).dp)
                .size(54.dp)
                .graphicsLayer {
                    translationY = -floatOffset * 0.8f
                    rotationZ = morphProgress * 18f
                    val s = fanProgress.coerceIn(0f, 1f)
                    scaleX = s
                    scaleY = s
                },
            shape = badgeShape,
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 6.dp,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onPrimary,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CustomizeStep(
    selectedMode: ThemeMode,
    systemTheme: Boolean,
    amoledBlack: Boolean,
    selectedPalette: PaletteOption,
    onModeChange: (ThemeMode) -> Unit,
    onSystemThemeChange: (Boolean) -> Unit,
    onAmoledBlackChange: (Boolean) -> Unit,
    onPaletteChange: (PaletteOption) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Choose your look",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "You can change this later in Settings.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        SegmentedListItem(
            onClick = { onSystemThemeChange(!systemTheme) },
            shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            supportingContent = { Text("Follow your phone appearance and colors") },
            trailingContent = { Switch(checked = systemTheme, onCheckedChange = null) },
            content = { Text("Adaptive theme") },
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
        ) {
            val modes = listOf(ThemeMode.LIGHT, ThemeMode.DARK)
            modes.forEachIndexed { index, mode ->
                ToggleButton(
                    checked = !systemTheme && selectedMode == mode,
                    onCheckedChange = { onModeChange(mode) },
                    shapes = if (index == 0) {
                        ButtonGroupDefaults.connectedLeadingButtonShapes()
                    } else {
                        ButtonGroupDefaults.connectedTrailingButtonShapes()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .semantics { role = Role.RadioButton },
                ) {
                    Text(mode.title)
                }
            }
        }
        SegmentedListItem(
            onClick = { onAmoledBlackChange(!amoledBlack) },
            shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
            supportingContent = { Text("Use a true black background") },
            trailingContent = { Switch(checked = amoledBlack, onCheckedChange = null) },
            content = { Text("AMOLED black") },
        )
        if (!systemTheme) {
            Text("Palette", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.heightIn(min = 170.dp, max = 250.dp),
                contentPadding = PaddingValues(vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(PaletteCatalog.all, key = { it.id }) { option ->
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

@Composable
private fun OnboardingPaletteTile(
    option: PaletteOption,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(76.dp)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = if (selected) {
            BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        } else {
            null
        },
    ) {
        Box(contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(48.dp)) {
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
                    Icon(Icons.Default.Check, contentDescription = "Selected", modifier = Modifier.padding(7.dp))
                }
            }
        }
    }
}
