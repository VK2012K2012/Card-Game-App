package com.example

import com.example.ui.components.SoundManager
import com.example.ui.components.MotionScale
import android.app.Activity
import android.content.Context
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.outlined.EmojiEvents
import com.example.ui.screens.LeaderboardScreen
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailDefaults
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.ShortNavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cardgames.CardGameId
import com.example.ui.screens.AboutAppScreen
import com.example.ui.screens.CardGameOnboardingDialog
import com.example.ui.screens.CardGameSessionScreen
import com.example.ui.screens.DesignCustomizationScreen
import com.example.ui.screens.DurakGameScreen
import com.example.ui.screens.HomeHubScreen
import com.example.ui.screens.SettingsCustomizerScreen
import com.example.ui.screens.StatisticsScreen
import com.example.ui.theme.CardGameTheme
import com.example.ui.theme.CustomPalette
import com.example.ui.theme.PaletteCatalog
import com.example.ui.theme.PaletteOption
import com.example.ui.theme.ThemeColorPreset
import com.example.durak.model.LocalMatchSetup
import com.example.ui.theme.ThemeMode
import com.example.ui.i18n.AppStrings
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.ThemePreferences
import com.example.ui.viewmodel.GameViewModel

enum class RootDestination(val label: String) {
    PLAY("Play"),
    LEADERBOARD("Ranks"),
    STATS("Stats"),
    SETTINGS("Settings")
}

enum class NavigationAppearance {
    STANDARD,
    COMPACT
}

private enum class SettingsPage {
    DIRECTORY,
    DESIGN,
    ABOUT
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
class MainActivity : ComponentActivity() {
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val crashPrefs = getSharedPreferences("crash_guard_prefs", Context.MODE_PRIVATE)
        val previousHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            runCatching {
                val trace = android.util.Log.getStackTraceString(throwable).take(6000)
                crashPrefs.edit().putString("last_crash", "${throwable::class.java.name}: ${throwable.message}\n\n$trace").commit()
            }
            previousHandler?.uncaughtException(thread, throwable)
        }
        val lastCrash = crashPrefs.getString("last_crash", null)
        if (!lastCrash.isNullOrBlank()) {
            crashPrefs.edit().remove("last_crash").apply()
            android.app.AlertDialog.Builder(this)
                .setTitle("Previous Crash Log")
                .setMessage(lastCrash.take(3500))
                .setPositiveButton("Copy") { _, _ ->
                    val cm = getSystemService(Context.CLIPBOARD_SERVICE) as? android.content.ClipboardManager
                    cm?.setPrimaryClip(android.content.ClipData.newPlainText("Crash Log", lastCrash))
                }
                .setNegativeButton("Continue") { _, _ -> recreate() }
                .setCancelable(false)
                .show()
            return
        }
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT),
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }

        setContent {
            val context = LocalContext.current
            val appearancePreferences = remember(context) {
                context.getSharedPreferences(NAVIGATION_PREFERENCES, Context.MODE_PRIVATE)
            }
            val savedAppearance = remember {
                appearancePreferences.getString(NAVIGATION_STYLE_KEY, NavigationAppearance.STANDARD.name)
                    ?.let { runCatching { NavigationAppearance.valueOf(it) }.getOrNull() }
                    ?: NavigationAppearance.STANDARD
            }
            val savedThemeMode = remember {
                ThemePreferences.readMode(appearancePreferences)
            }
            val savedSystemTheme = remember { ThemePreferences.readSystemTheme(appearancePreferences) }
            val savedAmoledBlack = remember { ThemePreferences.readAmoledBlack(appearancePreferences) }
            val savedColorPreset = remember { ThemePreferences.readPreset(appearancePreferences) }
            val savedPalette = remember { ThemePreferences.readPalette(appearancePreferences) }
            val savedCustomPalette = remember { ThemePreferences.readCustom(appearancePreferences) }
            val savedGoogleSansFlex = remember { appearancePreferences.getBoolean(GOOGLE_SANS_FLEX_KEY, true) }
            val stats by viewModel.statsFlow.collectAsStateWithLifecycle()
            val history by viewModel.historyFlow.collectAsStateWithLifecycle()
            val gameState by viewModel.gameState.collectAsStateWithLifecycle()
            val hasRestoredMatch by viewModel.hasRestoredMatch.collectAsStateWithLifecycle()
            val selectedCard by viewModel.selectedCard.collectAsStateWithLifecycle()

            var destination by remember { mutableStateOf(RootDestination.PLAY) }
            var isInMatch by remember { mutableStateOf(false) }
            var isLaunchingGame by remember { mutableStateOf(false) }
            var pendingDurakSetup by remember { mutableStateOf<LocalMatchSetup?>(null) }
            var activeCardGame by remember { mutableStateOf<CardGameId?>(null) }
            var activeCardGamePlayerCount by remember { mutableIntStateOf(2) }
            var settingsPage by remember { mutableStateOf(SettingsPage.DIRECTORY) }
            var navigationAppearance by remember { mutableStateOf(savedAppearance) }
            var themeMode by remember { mutableStateOf(savedThemeMode) }
            var systemTheme by remember { mutableStateOf(savedSystemTheme) }
            var amoledBlack by remember { mutableStateOf(savedAmoledBlack) }
            var monochrome by remember { mutableStateOf(ThemePreferences.readMonochrome(appearancePreferences)) }
            var themeColorPreset by remember { mutableStateOf(savedColorPreset) }
            var paletteOption by remember { mutableStateOf(savedPalette) }
            var customPalette by remember { mutableStateOf(savedCustomPalette) }
            var useGoogleSansFlex by remember { mutableStateOf(savedGoogleSansFlex) }
            var showExitMatchDialog by remember { mutableStateOf(false) }
            var showOnboarding by remember {
                mutableStateOf(!appearancePreferences.getBoolean(ONBOARDING_SEEN_KEY, false))
            }

            LaunchedEffect(hasRestoredMatch) {
                if (hasRestoredMatch) isInMatch = true
            }

            fun returnToLobby() {
                showExitMatchDialog = false
                viewModel.abandonMatch()
                isInMatch = false
                destination = RootDestination.PLAY
                settingsPage = SettingsPage.DIRECTORY
            }

            fun updateAppearance(appearance: NavigationAppearance) {
                navigationAppearance = appearance
                appearancePreferences.edit().putString(NAVIGATION_STYLE_KEY, appearance.name).apply()
            }

            var appLanguageTag by remember { mutableStateOf(ThemePreferences.readLanguage(appearancePreferences)) }
            LaunchedEffect(Unit) {
                SoundManager.enabled = ThemePreferences.readSoundEnabled(appearancePreferences)
                MotionScale.speedLevel = ThemePreferences.readAnimationSpeed(appearancePreferences)
            }

            fun updateLanguage(tag: String) {
                appLanguageTag = tag
                ThemePreferences.writeLanguage(appearancePreferences, tag)
            }

            fun updateThemeMode(mode: ThemeMode) {
                themeMode = mode
                val useSystem = mode == ThemeMode.SYSTEM
                systemTheme = useSystem
                ThemePreferences.writeMode(appearancePreferences, mode)
                ThemePreferences.writeSystemTheme(appearancePreferences, useSystem)
            }

            fun updateSystemTheme(enabled: Boolean) {
                systemTheme = enabled
                ThemePreferences.writeSystemTheme(appearancePreferences, enabled)
            }

            fun updateAmoledBlack(enabled: Boolean) {
                amoledBlack = enabled
                ThemePreferences.writeAmoledBlack(appearancePreferences, enabled)
            }

            fun updateMonochrome(enabled: Boolean) {
                monochrome = enabled
                ThemePreferences.writeMonochrome(appearancePreferences, enabled)
            }

            fun updatePalette(option: PaletteOption) {
                paletteOption = option
                customPalette = null
                ThemePreferences.writePalette(appearancePreferences, option)
            }

            fun updateCustomPalette(palette: CustomPalette) {
                customPalette = palette
                paletteOption = null
                ThemePreferences.writeCustom(appearancePreferences, palette)
            }

            fun updateGoogleSansFlex(enabled: Boolean) {
                useGoogleSansFlex = enabled
                appearancePreferences.edit().putBoolean(GOOGLE_SANS_FLEX_KEY, enabled).apply()
            }

            BackHandler(enabled = isInMatch) {
                if (gameState.isGameOver) returnToLobby() else showExitMatchDialog = true
            }

            BackHandler(enabled = !isInMatch && (destination != RootDestination.PLAY || settingsPage != SettingsPage.DIRECTORY)) {
                if (destination == RootDestination.SETTINGS && settingsPage != SettingsPage.DIRECTORY) {
                    settingsPage = SettingsPage.DIRECTORY
                } else {
                    destination = RootDestination.PLAY
                    settingsPage = SettingsPage.DIRECTORY
                }
            }

            BackHandler(enabled = activeCardGame != null) {
                activeCardGame = null
            }

            CompositionLocalProvider(LocalAppStrings provides AppStrings.forTag(appLanguageTag)) {
            CardGameTheme(
                themeMode = if (systemTheme) ThemeMode.SYSTEM else themeMode,
                colorPreset = themeColorPreset,
                paletteOption = paletteOption,
                customPalette = customPalette,
                amoledBlack = amoledBlack,
                monochrome = monochrome,
                useRobotoFlex = useGoogleSansFlex,
            ) {
                val view = LocalView.current
                val backgroundColor = MaterialTheme.colorScheme.background
                SideEffect {
                    val window = (view.context as? Activity)?.window ?: return@SideEffect
                    val lightBars = backgroundColor.luminance() > 0.5f
                    val controller = WindowCompat.getInsetsController(window, view)
                    controller.isAppearanceLightStatusBars = lightBars
                    controller.isAppearanceLightNavigationBars = lightBars
                }

                LaunchedEffect(pendingDurakSetup) {
                    val setup = pendingDurakSetup ?: return@LaunchedEffect
                    delay(120)
                    viewModel.startNewGame(setup)
                    delay(180)
                    isInMatch = true
                    isLaunchingGame = false
                    pendingDurakSetup = null
                }

                val rootViewKey = when {
                    activeCardGame != null -> "card:${activeCardGame?.name}"
                    isInMatch -> "durak"
                    else -> "hub"
                }
                val fadeInSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
                val fadeOutSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
                val spatialSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()
                AnimatedContent(
                    targetState = rootViewKey,
                    transitionSpec = {
                        val enteringGame = targetState != "hub"
                        if (enteringGame) {
                            (slideInVertically(initialOffsetY = { it / 16 }) +
                                scaleIn(initialScale = 0.96f, animationSpec = spatialSpec) +
                                fadeIn(fadeInSpec))
                                .togetherWith(
                                    scaleOut(targetScale = 0.97f, animationSpec = spatialSpec) +
                                        fadeOut(fadeOutSpec)
                                )
                        } else {
                            (scaleIn(initialScale = 0.97f, animationSpec = spatialSpec) + fadeIn(fadeInSpec))
                                .togetherWith(
                                    scaleOut(targetScale = 0.96f, animationSpec = spatialSpec) + fadeOut(fadeOutSpec)
                                )
                        }
                    },
                    label = "rootGameTransition",
                ) { viewKey ->
                    val cardGameId = activeCardGame
                    if (viewKey.startsWith("card:") && cardGameId != null) {
                        CardGameSessionScreen(
                            gameId = cardGameId,
                            playerCount = activeCardGamePlayerCount,
                            onRecordMatch = { gameTitle, opponents, won, isDraw, rounds ->
                                viewModel.recordCardGameMatch(
                                    gameType = gameTitle,
                                    opponentCount = opponents,
                                    humanWon = won,
                                    isDraw = isDraw,
                                    roundsPlayed = rounds,
                                )
                            },
                            onBack = { activeCardGame = null },
                        )
                    } else if (viewKey == "durak") {
                        DurakGameScreen(
                            gameState = gameState,
                            selectedCard = selectedCard,
                            onSelectCard = viewModel::selectCard,
                            onPlayAttack = viewModel::playHumanAttack,
                            onPlayDefend = viewModel::playHumanDefend,
                            onTransferCard = viewModel::playHumanTransfer,
                            onFinishRound = viewModel::humanFinishRound,
                            onPassThrowIn = viewModel::humanPassThrowIn,
                            onTakeTable = viewModel::humanTakeTable,
                            onExitGame = {
                                if (gameState.isGameOver) returnToLobby() else showExitMatchDialog = true
                            },
                        )
                    } else {
                    AppRootScaffold(
                        destination = destination,
                        appearance = navigationAppearance,
                        onDestinationChange = {
                            destination = it
                            if (it != RootDestination.SETTINGS) settingsPage = SettingsPage.DIRECTORY
                        },
                    ) { contentPadding ->
                        val spatialSpec = MaterialTheme.motionScheme.defaultSpatialSpec<IntOffset>()
                        val fadeInSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
                        val fadeOutSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>()

                        AnimatedContent(
                            targetState = destination to settingsPage,
                            transitionSpec = {
                                val isBackNavigation =
                                    (initialState.first == RootDestination.SETTINGS &&
                                        targetState.first == RootDestination.SETTINGS &&
                                        initialState.second != SettingsPage.DIRECTORY &&
                                        targetState.second == SettingsPage.DIRECTORY) ||
                                        (targetState.first == RootDestination.PLAY && initialState.first != RootDestination.PLAY)
                                if (isBackNavigation) {
                                    (slideInHorizontally(
                                        animationSpec = spatialSpec,
                                        initialOffsetX = { -it / 10 },
                                    ) + fadeIn(fadeInSpec)).togetherWith(
                                        slideOutHorizontally(
                                            animationSpec = spatialSpec,
                                            targetOffsetX = { it / 10 },
                                        ) + fadeOut(fadeOutSpec),
                                    )
                                } else {
                                    (slideInHorizontally(
                                        animationSpec = spatialSpec,
                                        initialOffsetX = { it / 14 },
                                    ) + fadeIn(fadeInSpec)).togetherWith(fadeOut(fadeOutSpec))
                                }
                            },
                            label = "rootDestination",
                        ) { (currentDestination, currentSettingsPage) ->
                            Box(Modifier.fillMaxSize().padding(contentPadding)) {
                                when (currentDestination) {
                                    RootDestination.PLAY -> HomeHubScreen(
                                        stats = stats,
                                        onStartDurak = { setup ->
                                            if (!isLaunchingGame) {
                                                pendingDurakSetup = setup
                                                isLaunchingGame = true
                                            }
                                        },
                                        onStartCardGame = { id, count ->
                                            activeCardGame = id
                                            activeCardGamePlayerCount = count
                                        },
                                    )
                                    RootDestination.LEADERBOARD -> LeaderboardScreen(stats, history)
                                    RootDestination.STATS -> StatisticsScreen(stats, history)
                                    RootDestination.SETTINGS -> when (currentSettingsPage) {
                                        SettingsPage.DIRECTORY -> SettingsCustomizerScreen(
                                            themeSummary = buildThemeSummary(
                                                systemTheme = systemTheme,
                                                mode = themeMode,
                                                amoledBlack = amoledBlack,
                                                palette = paletteOption,
                                                hasCustom = customPalette != null,
                                            ) + if (monochrome) " · B&W" else "",
                                            onOpenDesign = { settingsPage = SettingsPage.DESIGN },
                                            onOpenAbout = { settingsPage = SettingsPage.ABOUT },
                                            onLanguageChange = ::updateLanguage,
                                        )
                                        SettingsPage.DESIGN -> DesignCustomizationScreen(
                                            currentMode = if (systemTheme) ThemeMode.SYSTEM else themeMode,
                                            systemTheme = systemTheme,
                                            amoledBlack = amoledBlack,
                                            monochrome = monochrome,
                                            currentPalette = paletteOption ?: PaletteCatalog.featured.first(),
                                            currentCustom = customPalette,
                                            currentAppearance = navigationAppearance,
                                            useGoogleSansFlex = useGoogleSansFlex,
                                            onModeChange = ::updateThemeMode,
                                            onAmoledBlackChange = ::updateAmoledBlack,
                                            onMonochromeChange = ::updateMonochrome,
                                            onPaletteChange = ::updatePalette,
                                            onCustomApply = ::updateCustomPalette,
                                            onToggleCompactNav = {
                                                updateAppearance(
                                                    if (navigationAppearance == NavigationAppearance.COMPACT) {
                                                        NavigationAppearance.STANDARD
                                                    } else {
                                                        NavigationAppearance.COMPACT
                                                    }
                                                )
                                            },
                                            onGoogleSansFlexChange = ::updateGoogleSansFlex,
                                            onBack = { settingsPage = SettingsPage.DIRECTORY },
                                        )
                                        SettingsPage.ABOUT -> AboutAppScreen(
                                            onBack = { settingsPage = SettingsPage.DIRECTORY },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                }

                if (showOnboarding && !isInMatch && activeCardGame == null) {
                    CardGameOnboardingDialog(
                        initialMode = themeMode,
                        initialSystemTheme = systemTheme,
                        initialAmoledBlack = amoledBlack,
                        initialPalette = paletteOption ?: PaletteCatalog.featured.first(),
                        onModeChange = ::updateThemeMode,
                        onSystemThemeChange = ::updateSystemTheme,
                        onAmoledBlackChange = ::updateAmoledBlack,
                        onPaletteChange = ::updatePalette,
                        initialLanguage = appLanguageTag,
                        onLanguageChange = ::updateLanguage,
                        onFinish = {
                            appearancePreferences.edit().putBoolean(ONBOARDING_SEEN_KEY, true).apply()
                            showOnboarding = false
                        },
                    )
                }
                AnimatedVisibility(
                    visible = isLaunchingGame,
                    enter = fadeIn(fadeInSpec),
                    exit = fadeOut(fadeOutSpec),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.88f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            LoadingIndicator(modifier = Modifier.size(56.dp))
                            Text(
                                text = com.example.ui.i18n.LocalAppStrings.current.dealingCards,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                }

                if (showExitMatchDialog) {
                    val dialogStrings = com.example.ui.i18n.LocalAppStrings.current
                    AlertDialog(
                        onDismissRequest = { showExitMatchDialog = false },
                        shape = RoundedCornerShape(28.dp),
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                            )
                        },
                        title = {
                            Text(
                                text = dialogStrings.leaveMatchTitle,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                            )
                        },
                        text = {
                            Text(
                                text = dialogStrings.leaveMatchBody,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                        },
                        confirmButton = {
                            Button(
                                onClick = ::returnToLobby,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                                ),
                            ) {
                                Text(dialogStrings.leaveMatchConfirm, fontWeight = FontWeight.SemiBold)
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showExitMatchDialog = false }) {
                                Text(dialogStrings.leaveMatchDismiss, fontWeight = FontWeight.SemiBold)
                            }
                        },
                    )
                }
            }
        }
    }
    }

    private companion object {
        const val NAVIGATION_PREFERENCES = "navigation_preferences"
        const val NAVIGATION_STYLE_KEY = "navigation_style_v2"
        const val ONBOARDING_SEEN_KEY = "onboarding_seen_v2"
        const val GOOGLE_SANS_FLEX_KEY = "google_sans_flex"
    }
}

private fun buildThemeSummary(
    systemTheme: Boolean,
    mode: ThemeMode,
    amoledBlack: Boolean,
    palette: PaletteOption?,
    hasCustom: Boolean,
): String {
    val modeLabel = when {
        systemTheme -> "System"
        amoledBlack -> "AMOLED"
        mode == ThemeMode.DARK -> "Dark"
        else -> "Light"
    }
    val colorLabel = when {
        systemTheme -> "Dynamic"
        hasCustom -> "Custom"
        else -> palette?.title ?: "Forest"
    }
    return "$modeLabel · $colorLabel"
}

@Composable
private fun AppRootScaffold(
    destination: RootDestination,
    appearance: NavigationAppearance,
    onDestinationChange: (RootDestination) -> Unit,
    content: @Composable (PaddingValues) -> Unit,
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (!useNavigationRail) {
                    ShortExpressiveNavigationBar(destination, appearance, onDestinationChange)
                }
            },
            content = { innerPadding ->
                if (useNavigationRail) {
                    Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                        Material3ExpressiveNavigationRail(destination, appearance, onDestinationChange)
                        Box(
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            contentAlignment = Alignment.TopCenter,
                        ) {
                            Box(
                                modifier = Modifier
                                    .widthIn(max = 960.dp)
                                    .fillMaxWidth()
                                    .fillMaxHeight(),
                            ) {
                                content(PaddingValues(0.dp))
                            }
                        }
                    }
                } else {
                    content(innerPadding)
                }
            },
        )
    }
}

@Composable
private fun Material3ExpressiveNavigationRail(
    destination: RootDestination,
    appearance: NavigationAppearance,
    onDestinationChange: (RootDestination) -> Unit,
) {
    val hapticContext = LocalContext.current
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        windowInsets = NavigationRailDefaults.windowInsets,
    ) {
        RootDestination.entries.forEach { item ->
            val selected = destination == item
            val localizedLabel = when (item) {
                RootDestination.PLAY -> LocalAppStrings.current.navPlay
                RootDestination.LEADERBOARD -> LocalAppStrings.current.navLeaderboard
                RootDestination.STATS -> LocalAppStrings.current.navStats
                RootDestination.SETTINGS -> LocalAppStrings.current.navSettings
            }
            NavigationRailItem(
                selected = selected,
                onClick = {
                    com.example.ui.components.HapticsUtil.click(hapticContext)
                    onDestinationChange(item)
                },
                icon = {
                    Icon(
                        imageVector = iconFor(item, selected),
                        contentDescription = localizedLabel,
                    )
                },
                label = if (appearance == NavigationAppearance.STANDARD) ({ Text(localizedLabel) }) else null,
                alwaysShowLabel = appearance == NavigationAppearance.STANDARD,
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            )
        }
    }
}

/**
 * Official Material 3 Expressive 1.5.0 native ShortNavigationBar.
 * - Standard: icons and labels
 * - Compact: icons only
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ShortExpressiveNavigationBar(
    destination: RootDestination,
    appearance: NavigationAppearance,
    onDestinationChange: (RootDestination) -> Unit,
) {
    val isCompact = appearance == NavigationAppearance.COMPACT
    val iconSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val hapticContext = LocalContext.current
    ShortNavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        windowInsets = NavigationBarDefaults.windowInsets,
    ) {
        RootDestination.entries.forEach { item ->
            val selected = destination == item
            val iconScale by animateFloatAsState(
                targetValue = if (selected) 1.1f else 1f,
                animationSpec = iconSpec,
                label = "navIconScale_${item.name}",
            )
            ShortNavigationBarItem(
                selected = selected,
                colors = ShortNavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    selectedTextColorTopIconPosition = MaterialTheme.colorScheme.onSurface,
                    selectedTextColorStartIconPosition = MaterialTheme.colorScheme.onSurface,
                    selectedIndicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                onClick = {
                    com.example.ui.components.HapticsUtil.click(hapticContext)
                    onDestinationChange(item)
                },
                icon = {
                    val localizedLabel = when (item) {
                        RootDestination.PLAY -> LocalAppStrings.current.navPlay
                        RootDestination.LEADERBOARD -> LocalAppStrings.current.navLeaderboard
                        RootDestination.STATS -> LocalAppStrings.current.navStats
                        RootDestination.SETTINGS -> LocalAppStrings.current.navSettings
                    }
                    Icon(
                        imageVector = iconFor(item, selected),
                        contentDescription = localizedLabel,
                        modifier = Modifier.graphicsLayer {
                            scaleX = iconScale
                            scaleY = iconScale
                        },
                    )
                },
                label = if (isCompact) null else ({
                    val localizedLabel = when (item) {
                        RootDestination.PLAY -> LocalAppStrings.current.navPlay
                        RootDestination.LEADERBOARD -> LocalAppStrings.current.navLeaderboard
                        RootDestination.STATS -> LocalAppStrings.current.navStats
                        RootDestination.SETTINGS -> LocalAppStrings.current.navSettings
                    }
                    Text(localizedLabel)
                }),
            )
        }
    }
}

private fun iconFor(item: RootDestination, selected: Boolean): ImageVector = when (item) {
    RootDestination.PLAY -> if (selected) Icons.Filled.Style else Icons.Outlined.Style
    RootDestination.LEADERBOARD -> if (selected) Icons.Filled.EmojiEvents else Icons.Outlined.EmojiEvents
    RootDestination.STATS -> if (selected) Icons.Filled.BarChart else Icons.Outlined.BarChart
    RootDestination.SETTINGS -> if (selected) Icons.Filled.Settings else Icons.Outlined.Settings
}
