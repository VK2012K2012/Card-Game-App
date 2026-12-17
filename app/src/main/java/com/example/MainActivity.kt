package com.example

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
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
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
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailDefaults
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.ThemePreferences
import com.example.ui.viewmodel.GameViewModel

enum class RootDestination(val label: String) {
    PLAY("Play"),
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
                ThemePreferences.readMode(appearancePreferences).let { mode ->
                    if (mode == ThemeMode.SYSTEM) ThemeMode.LIGHT else mode
                }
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
            var activeCardGame by remember { mutableStateOf<CardGameId?>(null) }
            var activeCardGamePlayerCount by remember { mutableIntStateOf(2) }
            var settingsPage by remember { mutableStateOf(SettingsPage.DIRECTORY) }
            var navigationAppearance by remember { mutableStateOf(savedAppearance) }
            var themeMode by remember { mutableStateOf(savedThemeMode) }
            var systemTheme by remember { mutableStateOf(savedSystemTheme) }
            var amoledBlack by remember { mutableStateOf(savedAmoledBlack) }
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

            fun updateThemeMode(mode: ThemeMode) {
                val manualMode = if (mode == ThemeMode.DARK) ThemeMode.DARK else ThemeMode.LIGHT
                themeMode = manualMode
                systemTheme = false
                if (manualMode == ThemeMode.LIGHT) amoledBlack = false
                ThemePreferences.writeMode(appearancePreferences, manualMode)
                ThemePreferences.writeSystemTheme(appearancePreferences, false)
                ThemePreferences.writeAmoledBlack(appearancePreferences, amoledBlack)
            }

            fun updateSystemTheme(enabled: Boolean) {
                systemTheme = enabled
                if (enabled) amoledBlack = false
                ThemePreferences.writeSystemTheme(appearancePreferences, enabled)
                ThemePreferences.writeAmoledBlack(appearancePreferences, amoledBlack)
            }

            fun updateAmoledBlack(enabled: Boolean) {
                amoledBlack = enabled
                if (enabled) {
                    themeMode = ThemeMode.DARK
                    systemTheme = false
                    ThemePreferences.writeMode(appearancePreferences, ThemeMode.DARK)
                    ThemePreferences.writeSystemTheme(appearancePreferences, false)
                }
                ThemePreferences.writeAmoledBlack(appearancePreferences, enabled)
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

            CardGameTheme(
                themeMode = if (systemTheme) ThemeMode.SYSTEM else themeMode,
                colorPreset = themeColorPreset,
                paletteOption = paletteOption,
                customPalette = customPalette,
                amoledBlack = amoledBlack,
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

                if (activeCardGame != null) {
                    CardGameSessionScreen(
                        gameId = activeCardGame!!,
                        playerCount = activeCardGamePlayerCount,
                        onBack = { activeCardGame = null },
                    )
                } else if (isInMatch) {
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
                                            viewModel.startNewGame(setup)
                                            isInMatch = true
                                        },
                                        onStartCardGame = { id, count ->
                                            activeCardGame = id
                                            activeCardGamePlayerCount = count
                                        },
                                    )
                                    RootDestination.STATS -> StatisticsScreen(stats, history)
                                    RootDestination.SETTINGS -> when (currentSettingsPage) {
                                        SettingsPage.DIRECTORY -> SettingsCustomizerScreen(
                                            themeSummary = buildThemeSummary(
                                                systemTheme = systemTheme,
                                                mode = themeMode,
                                                amoledBlack = amoledBlack,
                                                palette = paletteOption,
                                                hasCustom = customPalette != null,
                                            ),
                                            currentAppearance = navigationAppearance,
                                            useGoogleSansFlex = useGoogleSansFlex,
                                            onOpenDesign = { settingsPage = SettingsPage.DESIGN },
                                            onOpenAbout = { settingsPage = SettingsPage.ABOUT },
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
                                        )
                                        SettingsPage.DESIGN -> DesignCustomizationScreen(
                                            currentMode = themeMode,
                                            systemTheme = systemTheme,
                                            amoledBlack = amoledBlack,
                                            currentPalette = paletteOption ?: PaletteCatalog.featured.first(),
                                            currentCustom = customPalette,
                                            currentAppearance = navigationAppearance,
                                            useGoogleSansFlex = useGoogleSansFlex,
                                            onModeChange = ::updateThemeMode,
                                            onSystemThemeChange = ::updateSystemTheme,
                                            onAmoledBlackChange = ::updateAmoledBlack,
                                            onPaletteChange = ::updatePalette,
                                            onCustomApply = ::updateCustomPalette,
                                            onAppearanceChange = ::updateAppearance,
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
                        onFinish = {
                            appearancePreferences.edit().putBoolean(ONBOARDING_SEEN_KEY, true).apply()
                            showOnboarding = false
                        },
                    )
                }
                if (showExitMatchDialog) {
                    AlertDialog(
                        onDismissRequest = { showExitMatchDialog = false },
                        title = { Text("Leave this match?") },
                        text = {
                            Text("Your current table will be abandoned and will not be added to statistics.")
                        },
                        confirmButton = {
                            TextButton(onClick = ::returnToLobby) { Text("Leave match") }
                        },
                        dismissButton = {
                            TextButton(onClick = { showExitMatchDialog = false }) { Text("Keep playing") }
                        },
                    )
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
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        windowInsets = NavigationRailDefaults.windowInsets,
    ) {
        RootDestination.entries.forEach { item ->
            val selected = destination == item
            NavigationRailItem(
                selected = selected,
                onClick = { onDestinationChange(item) },
                icon = {
                    Icon(
                        imageVector = iconFor(item, selected),
                        contentDescription = item.label,
                    )
                },
                label = if (appearance == NavigationAppearance.STANDARD) ({ Text(item.label) }) else null,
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
 * Play Store / official M3 Expressive Short Navigation Bar:
 * - Standard: 64dp content height with crisp 12sp labels
 * - Compact: 52dp icon-only slim bar
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ShortExpressiveNavigationBar(
    destination: RootDestination,
    appearance: NavigationAppearance,
    onDestinationChange: (RootDestination) -> Unit,
) {
    val isCompact = appearance == NavigationAppearance.COMPACT
    val barHeight = if (isCompact) 52.dp else 64.dp
    val pillWidthSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 0.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth().navigationBarsPadding()) {
            HorizontalDivider(
                thickness = 0.5.dp,
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(barHeight)
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                RootDestination.entries.forEach { item ->
                    val selected = destination == item
                    val pillWidth by animateDpAsState(
                        targetValue = if (selected) 56.dp else 0.dp,
                        animationSpec = pillWidthSpec,
                        label = "navPillWidth",
                    )
                    val interactionSource = remember { MutableInteractionSource() }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .semantics {
                                this.selected = selected
                            }
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                role = Role.Tab,
                                onClick = { onDestinationChange(item) },
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Box(
                            modifier = Modifier.height(if (isCompact) 32.dp else 28.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (pillWidth > 0.dp) {
                                Box(
                                    modifier = Modifier
                                        .width(pillWidth)
                                        .height(if (isCompact) 32.dp else 28.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.secondaryContainer),
                                )
                            }
                            Icon(
                                imageVector = iconFor(item, selected),
                                contentDescription = item.label,
                                modifier = Modifier.size(22.dp),
                                tint = if (selected) {
                                    MaterialTheme.colorScheme.onSecondaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                            )
                        }
                        if (!isCompact) {
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = item.label,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 11.5.sp,
                                    lineHeight = 14.sp,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                                ),
                                color = if (selected) {
                                    MaterialTheme.colorScheme.onSurface
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun iconFor(item: RootDestination, selected: Boolean): ImageVector = when (item) {
    RootDestination.PLAY -> if (selected) Icons.Filled.Style else Icons.Outlined.Style
    RootDestination.STATS -> if (selected) Icons.Filled.BarChart else Icons.Outlined.BarChart
    RootDestination.SETTINGS -> if (selected) Icons.Filled.Settings else Icons.Outlined.Settings
}
