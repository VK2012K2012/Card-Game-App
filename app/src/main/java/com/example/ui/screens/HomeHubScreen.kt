package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.example.ui.i18n.LocalAppStrings
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.cardgames.CardGameCatalog
import com.example.cardgames.CardGameId
import com.example.cardgames.GameType
import com.example.data.GameStatsEntity
import com.example.durak.model.BotDifficulty
import com.example.durak.model.GameMode
import com.example.durak.model.LocalMatchSetup
import com.example.durak.model.OpponentEngine
import com.example.ui.components.ExpressiveBackButton
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class SettingsOption(val key: String, val label: String, val selected: Boolean)
private data class SettingsCategory(val section: SettingsSection, val title: String, val value: String)

private enum class SettingsSection(val title: String, val supportingText: String) {
    GAME("Game", "Choose the card game for this table"),
    TYPE("Type", "Choose the rules variant for this game"),
    PLAYERS("Players", "Choose how many players join the table"),
    DECK("Deck", "Choose the deck size for this table"),
    DIFFICULTY("Bot difficulty", "Choose how sharply local bots play")
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun HomeHubScreen(
    stats: GameStatsEntity,
    onStartDurak: (LocalMatchSetup) -> Unit,
    onStartCardGame: (CardGameId, Int) -> Unit,
) {
    var modeMenuExpanded by remember { mutableStateOf(false) }
    var selectedGame by remember { mutableStateOf(CardGameId.DURAK) }
    var showLearnSheet by remember { mutableStateOf(false) }
    var activeGuide by remember { mutableStateOf<GameGuideContent?>(null) }
    var gameMode by remember { mutableStateOf(GameMode.PODKIDNOY) }
    var playerCount by remember { mutableIntStateOf(2) }
    var deckSize by remember { mutableIntStateOf(36) }
    var botDifficulty by remember { mutableStateOf(BotDifficulty.MEDIUM) }
    val strings = LocalAppStrings.current
    var settingsSection by remember { mutableStateOf<SettingsSection?>(null) }
    val buttonScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        run {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp)
                    .size(260.dp)
                    .background(
                        brush = Brush.radialGradient(
                            listOf(
                                MaterialTheme.colorScheme.tertiary.copy(alpha = 0.18f),
                                MaterialTheme.colorScheme.tertiary.copy(alpha = 0.05f),
                                Color.Transparent,
                            ),
                        ),
                        shape = CircleShape,
                    ),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(bottom = 132.dp)
                    .size(210.dp)
                    .background(
                        brush = Brush.radialGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.03f),
                                Color.Transparent,
                            ),
                        ),
                        shape = CircleShape,
                    ),
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(start = 24.dp, end = 24.dp, top = 20.dp, bottom = 84.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "CARD GAME HUB",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )
            Text(
                text = String.format(strings.homeReadySubtitle, selectedGame.title),
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = if (stats.totalGamesPlayed == 0) {
                    strings.homeFirstGame
                } else {
                    String.format(strings.homeGamesPlayedFmt, stats.totalGamesPlayed)
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 22.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp),
                    shape = RoundedCornerShape(32.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    tonalElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 22.dp, vertical = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = strings.homeReadyBadge,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.2.sp
                        )
                        Text(
                            text = strings.homeNextTable,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = strings.homeTableDesc,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ModePill(String.format(strings.playersFmt, playerCount), Modifier.weight(1f))
                            ModePill(if (selectedGame == CardGameId.DURAK) String.format(strings.cardsFmt, deckSize) else strings.standardDeck, Modifier.weight(1f))
                            ModePill(
                                if (selectedGame == CardGameId.DURAK) {
                                    when (gameMode) {
                                        GameMode.CLASSIC -> strings.modeClassic
                                        GameMode.PEREVODNOY -> strings.modeTransfer
                                        GameMode.PODKIDNOY -> strings.modeStandard
                                        GameMode.NO_TRUMP -> strings.modeNoTrump
                                    }
                                } else strings.modeStandard,
                                Modifier.weight(1f)
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 520.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(76.dp),
                                contentAlignment = Alignment.Center
                            ) {
                            val leadingInteractionSource = remember { MutableInteractionSource() }
                            val trailingInteractionSource = remember { MutableInteractionSource() }
                            val leadingPressed by leadingInteractionSource.collectIsPressedAsState()
                            val trailingPressed by trailingInteractionSource.collectIsPressedAsState()
                            val leadingActive = leadingPressed
                            val trailingActive = trailingPressed
                            val fastSpatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
                            val fastSpatialDp = MaterialTheme.motionScheme.fastSpatialSpec<Dp>()
                            val leadingScale by animateFloatAsState(
                                targetValue = if (leadingActive) 0.95f else 1f,
                                animationSpec = fastSpatialFloat,
                                label = "leadingButtonPress"
                            )
                            val trailingScale by animateFloatAsState(
                                targetValue = if (trailingActive) 0.94f else 1f,
                                animationSpec = fastSpatialFloat,
                                label = "trailingButtonPress"
                            )
                            val leadingOuterCorner by animateDpAsState(
                                targetValue = if (leadingActive) 14.dp else 38.dp,
                                animationSpec = fastSpatialDp,
                                label = "leadingButtonOuterCorner"
                            )
                            val leadingInnerCorner by animateDpAsState(
                                targetValue = if (leadingActive) 10.dp else 12.dp,
                                animationSpec = fastSpatialDp,
                                label = "leadingButtonInnerCorner"
                            )
                            val trailingOuterCorner by animateDpAsState(
                                targetValue = if (modeMenuExpanded) 38.dp else if (trailingActive) 12.dp else 38.dp,
                                animationSpec = fastSpatialDp,
                                label = "trailingButtonOuterCorner"
                            )
                            val trailingInnerCorner by animateDpAsState(
                                targetValue = if (modeMenuExpanded) 38.dp else if (trailingActive) 12.dp else 12.dp,
                                animationSpec = fastSpatialDp,
                                label = "trailingButtonInnerCorner"
                            )
                            val arrowRotation by animateFloatAsState(
                                targetValue = if (modeMenuExpanded) 180f else 0f,
                                animationSpec = fastSpatialFloat,
                                label = "playMenuArrowRotation"
                            )
                                Row(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                Button(
                                    modifier = Modifier
                                        .weight(2f)
                                        .fillMaxHeight()
                                        .testTag("primary-play")
                                        .graphicsLayer {
                                            scaleX = leadingScale
                                            scaleY = leadingScale
                                        },
                                    onClick = {
                                        if (selectedGame == CardGameId.DURAK) {
                                            onStartDurak(
                                                LocalMatchSetup(
                                                    playerCount = playerCount,
                                                    deckSize = deckSize,
                                                    gameMode = gameMode,
                                                    botDifficulty = botDifficulty,
                                                    opponentEngine = OpponentEngine.CLASSIC
                                                ).normalized()
                                            )
                                        } else {
                                            onStartCardGame(selectedGame, playerCount)
                                        }
                                    },
                                    shape = RoundedCornerShape(
                                        topStart = leadingOuterCorner,
                                        bottomStart = leadingOuterCorner,
                                        topEnd = leadingInnerCorner,
                                        bottomEnd = leadingInnerCorner
                                    ),
                                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 18.dp),
                                    interactionSource = leadingInteractionSource
                                ) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                                    Spacer(Modifier.size(8.dp))
                                    Text(LocalAppStrings.current.navPlay, fontWeight = FontWeight.ExtraBold)
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .graphicsLayer {
                                            scaleX = trailingScale
                                            scaleY = trailingScale
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Button(
                                        modifier = Modifier.fillMaxSize().testTag("play-menu-arrow"),
                                        onClick = {
                                            if (modeMenuExpanded) settingsSection = null
                                            modeMenuExpanded = !modeMenuExpanded
                                        },
                                        shape = RoundedCornerShape(
                                            topStart = trailingInnerCorner,
                                            bottomStart = trailingInnerCorner,
                                            topEnd = trailingOuterCorner,
                                            bottomEnd = trailingOuterCorner
                                        ),
                                        contentPadding = PaddingValues(0.dp),
                                        interactionSource = trailingInteractionSource
                                    ) {
                                        Icon(
                                            Icons.Default.ArrowDropDown,
                                            contentDescription = if (modeMenuExpanded) "Close game menu" else "Open game menu",
                                            modifier = Modifier.graphicsLayer {
                                                rotationZ = arrowRotation
                                            }
                                        )
                                    }
                                }
                                }
                            }
                            val menuSizeSpec = MaterialTheme.motionScheme.defaultSpatialSpec<IntSize>()
                            val menuOffsetSpec = MaterialTheme.motionScheme.defaultSpatialSpec<IntOffset>()
                            val menuFadeIn = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
                            val menuFadeOut = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
                            AnimatedVisibility(
                                visible = modeMenuExpanded,
                                enter = fadeIn(menuFadeIn) + expandVertically(
                                    animationSpec = menuSizeSpec,
                                    expandFrom = Alignment.Top
                                ),
                                exit = fadeOut(menuFadeOut) + shrinkVertically(
                                    animationSpec = menuSizeSpec,
                                    shrinkTowards = Alignment.Top
                                )
                            ) {
                                AnimatedContent(
                                    targetState = settingsSection,
                                    transitionSpec = {
                                        if (targetState == null) {
                                            (slideInHorizontally(
                                                initialOffsetX = { -it },
                                                animationSpec = menuOffsetSpec
                                            ) + fadeIn(menuFadeIn)) togetherWith
                                                (slideOutHorizontally(
                                                    targetOffsetX = { it },
                                                    animationSpec = menuOffsetSpec
                                                ) + fadeOut(menuFadeOut))
                                        } else {
                                            (slideInHorizontally(
                                                initialOffsetX = { it },
                                                animationSpec = menuOffsetSpec
                                            ) + fadeIn(menuFadeIn)) togetherWith
                                                (slideOutHorizontally(
                                                    targetOffsetX = { -it },
                                                    animationSpec = menuOffsetSpec
                                                ) + fadeOut(menuFadeOut))
                                        }
                                    },
                                    label = "settingsListDetailTransition"
                                ) { section ->
                                    if (section == null) {
                                        InlineSettingsMenu(
                                            selectedGame = selectedGame,
                                            playerCount = playerCount,
                                            deckSize = deckSize,
                                            gameMode = gameMode,
                                            botDifficulty = botDifficulty,
                                            onOpen = { settingsSection = it },
                                            onGameChange = { game ->
                                                selectedGame = game
                                                playerCount = playerCount.coerceIn(game.minPlayers, game.maxPlayers)
                                                if (game != CardGameId.DURAK) gameMode = GameMode.PODKIDNOY
                                            }
                                        )
                                    } else {
                                        SettingsDetailView(
                                            section = section,
                                            selectedGame = selectedGame,
                                            playerCount = playerCount,
                                            deckSize = deckSize,
                                            gameMode = gameMode,
                                            botDifficulty = botDifficulty,
                                            onBack = { settingsSection = null },
                                            onPlayerCountChange = { count ->
                                                val minimum = if (selectedGame == CardGameId.DURAK && gameMode == GameMode.PEREVODNOY) 3 else selectedGame.minPlayers
                                                playerCount = count.coerceIn(minimum, selectedGame.maxPlayers)
                                            },
                                            onDeckSizeChange = { deckSize = it },
                                            onTypeChange = { type ->
                                                gameMode = when (type) {
                                                    GameType.CLASSIC -> GameMode.CLASSIC
                                                    GameType.TRANSFER -> GameMode.PEREVODNOY
                                                    GameType.NO_TRUMP -> GameMode.NO_TRUMP
                                                    else -> GameMode.PODKIDNOY
                                                }
                                                if (gameMode == GameMode.PEREVODNOY) playerCount = playerCount.coerceAtLeast(3)
                                            },
                                            onDifficultyChange = { botDifficulty = it },
                                                                                            onGameChange = { game ->
                                                    selectedGame = game
                                                    playerCount = playerCount.coerceIn(game.minPlayers, game.maxPlayers)
                                                    if (game != CardGameId.DURAK) gameMode = GameMode.PODKIDNOY
                                                    settingsSection = null
                                                }

                                        )
                                    }
                                }
                            }
                        }
                        Text(
                            text = "Use the arrow to choose a game and tune the table before you deal.",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        // Bottom native "Learn how to play" button opening the game guide bottom sheet
        val isUkHome = strings.navPlay == "Грати"
        OutlinedButton(
            onClick = { showLearnSheet = true },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 14.dp)
                .fillMaxWidth()
                .height(48.dp),
            shapes = androidx.compose.material3.ButtonDefaults.shapes(),
        ) {
            Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.size(8.dp))
            Text(
                text = if (isUkHome) "Як грати · Посібник" else "Learn how to play",
                fontWeight = FontWeight.SemiBold,
            )
        }
    }

    if (showLearnSheet) {
        LearnGamesBottomSheet(
            onDismiss = { showLearnSheet = false },
            onSelectGame = { guide ->
                showLearnSheet = false
                activeGuide = guide
            },
        )
    }

    activeGuide?.let { guide ->
        GameGuideDetailScreen(
            guide = guide,
            onBack = { activeGuide = null },
            onPlayNow = { gameId ->
                activeGuide = null
                selectedGame = gameId
                if (gameId == CardGameId.DURAK) {
                    onStartDurak(
                        LocalMatchSetup(
                            playerCount = playerCount,
                            deckSize = deckSize,
                            gameMode = gameMode,
                            botDifficulty = botDifficulty,
                            opponentEngine = OpponentEngine.CLASSIC,
                        ).normalized(),
                    )
                } else {
                    onStartCardGame(gameId, gameId.minPlayers.coerceAtLeast(1))
                }
            },
        )
    }

}


@Composable
private fun InlineSettingsMenu(
    selectedGame: CardGameId,
    playerCount: Int,
    deckSize: Int,
    gameMode: GameMode,
    botDifficulty: BotDifficulty,
    onOpen: (SettingsSection) -> Unit,
    onGameChange: (CardGameId) -> Unit,
) {
    val menuStrings = LocalAppStrings.current
    val categories = buildList {
        add(SettingsCategory(SettingsSection.GAME, menuStrings.gameLabel, selectedGame.title))
        val selectedType = if (selectedGame == CardGameId.DURAK) {
            when (gameMode) {
                GameMode.CLASSIC -> GameType.CLASSIC
                GameMode.PEREVODNOY -> GameType.TRANSFER
                GameMode.NO_TRUMP -> GameType.NO_TRUMP
                GameMode.PODKIDNOY -> GameType.STANDARD
            }
        } else GameType.STANDARD
        add(SettingsCategory(SettingsSection.TYPE, menuStrings.typeLabel, selectedType.title))
        add(SettingsCategory(SettingsSection.PLAYERS, menuStrings.playersLabel, String.format(menuStrings.playersCountFmt, playerCount)))
        if (selectedGame == CardGameId.DURAK) {
            add(SettingsCategory(SettingsSection.DECK, menuStrings.deckLabel, String.format(menuStrings.cardsFmt, deckSize)))
            add(SettingsCategory(SettingsSection.DIFFICULTY, menuStrings.botDifficultyLabel, botDifficulty.displayName))
        }
    }
    val colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)
    ) {
        categories.forEachIndexed { index, category ->
            SegmentedListItem(
                onClick = { onOpen(category.section) },
                shapes = ListItemDefaults.segmentedShapes(index = index, count = categories.size),
                colors = colors,
                leadingContent = {
                    when (category.section) {
                        SettingsSection.GAME -> Icon(Icons.Default.Style, contentDescription = null)
                        SettingsSection.TYPE -> Icon(Icons.Default.Tune, contentDescription = null)
                        SettingsSection.PLAYERS -> Icon(Icons.Default.Group, contentDescription = null)
                        SettingsSection.DECK -> Icon(Icons.Default.Layers, contentDescription = null)
                        SettingsSection.DIFFICULTY -> Icon(Icons.Default.SmartToy, contentDescription = null)
                    }
                },
                supportingContent = { Text(category.value) },
                trailingContent = {
                    Icon(
                        Icons.Default.ChevronRight,
                        contentDescription = "Change ${category.title}"
                    )
                },
                content = { Text(category.title) }
            )
        }
    }
}

@Composable
private fun SettingsDetailView(
    section: SettingsSection,
    selectedGame: CardGameId,
    playerCount: Int,
    deckSize: Int,
    gameMode: GameMode,
    botDifficulty: BotDifficulty,
    onBack: () -> Unit,
    onPlayerCountChange: (Int) -> Unit,
    onDeckSizeChange: (Int) -> Unit,
    onTypeChange: (GameType) -> Unit,
    onDifficultyChange: (BotDifficulty) -> Unit,
    onGameChange: (CardGameId) -> Unit,
) {
    val colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    val options = when (section) {
        SettingsSection.GAME -> CardGameCatalog.playable.map { game ->
            SettingsOption(
                game.name,
                game.title,
                selectedGame == game,
            )
        }
        SettingsSection.TYPE -> CardGameCatalog.typesFor(selectedGame).map { type ->
            SettingsOption(type.name, type.title, when (type) {
                GameType.CLASSIC -> selectedGame == CardGameId.DURAK && gameMode == GameMode.CLASSIC
                GameType.TRANSFER -> selectedGame == CardGameId.DURAK && gameMode == GameMode.PEREVODNOY
                GameType.NO_TRUMP -> selectedGame == CardGameId.DURAK && gameMode == GameMode.NO_TRUMP
                GameType.STANDARD -> selectedGame != CardGameId.DURAK || gameMode == GameMode.PODKIDNOY
            })
        }
        SettingsSection.PLAYERS -> {
            val minimum = if (selectedGame == CardGameId.DURAK && gameMode == GameMode.PEREVODNOY) 3 else selectedGame.minPlayers
            (minimum..selectedGame.maxPlayers).map { count ->
                SettingsOption(count.toString(), "$count players", playerCount == count)
            }
        }
        SettingsSection.DECK -> listOf(24, 36, 52).map { size ->
            SettingsOption(size.toString(), "$size cards", deckSize == size)
        }
        SettingsSection.DIFFICULTY -> BotDifficulty.entries.map { difficulty ->
            SettingsOption(difficulty.name, difficulty.displayName, botDifficulty == difficulty)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ExpressiveBackButton(onClick = onBack, contentDescription = LocalAppStrings.current.backToPlay)
            Column(
                modifier = Modifier.padding(start = 8.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = if (section == SettingsSection.PLAYERS && selectedGame == CardGameId.DURAK && gameMode == GameMode.PEREVODNOY) {
                        "Transfer Durak needs at least three players."
                    } else {
                        section.supportingText
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)
        ) {
            options.forEachIndexed { index, option ->
                SegmentedListItem(
                    selected = option.selected,
                    onClick = {
                        when (section) {
                            SettingsSection.GAME -> CardGameCatalog.find(option.key)
                                ?.takeIf { it.status != com.example.cardgames.GameAvailability.PLANNED }
                                ?.let(onGameChange)
                            SettingsSection.TYPE -> onTypeChange(GameType.valueOf(option.key))
                            SettingsSection.PLAYERS -> onPlayerCountChange(option.key.toInt())
                            SettingsSection.DECK -> onDeckSizeChange(option.key.toInt())
                            SettingsSection.DIFFICULTY -> onDifficultyChange(BotDifficulty.valueOf(option.key))
                        }
                    },
                    shapes = ListItemDefaults.segmentedShapes(index = index, count = options.size),
                    colors = colors,
                    trailingContent = {
                        RadioButton(selected = option.selected, onClick = null)
                    },
                    content = { Text(option.label) }
                )
            }
        }
    }
}

@Composable
private fun ModePill(label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = label,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 7.dp),
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MorphAction(
    title: String,
    subtitle: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val corner by animateDpAsState(
        targetValue = if (pressed) 18.dp else 32.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "cornerMorph"
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>(),
        label = "pressScale"
    )
    val shape = RoundedCornerShape(corner)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(if (compact) 54.dp else 88.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(shape)
            .background(containerColor)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .padding(horizontal = if (compact) 16.dp else 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier.size(if (compact) 34.dp else 46.dp),
            contentAlignment = Alignment.Center
        ) { icon() }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = contentColor)
            if (!compact) Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = contentColor.copy(alpha = 0.82f))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DurakMatchSetupSheet(
    gameMode: GameMode,
    onDismiss: () -> Unit,
    onStart: (LocalMatchSetup) -> Unit
) {
    var playerCount by remember { mutableIntStateOf(2) }
    var deckSize by remember { mutableIntStateOf(36) }
    var difficulty by remember { mutableStateOf(BotDifficulty.MEDIUM) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        LazyColumn(
            contentPadding = PaddingValues(start = 24.dp, top = 8.dp, end = 24.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(LocalAppStrings.current.hubBuildTable, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text(LocalAppStrings.current.hubOnDeviceHint, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            item {
                SetupGroup("Players") {
                    SetupOption("2 players", playerCount == 2) { playerCount = 2 }
                    SetupOption("3 players", playerCount == 3) { playerCount = 3 }
                    SetupOption("4 players", playerCount == 4) { playerCount = 4 }
                }
            }
            item {
                SetupGroup("Deck") {
                    SetupOption("24 cards", deckSize == 24) { deckSize = 24 }
                    SetupOption("36 cards", deckSize == 36) { deckSize = 36 }
                    SetupOption("52 cards", deckSize == 52) { deckSize = 52 }
                }
            }
            item {
                SetupGroup("Bot difficulty") {
                    BotDifficulty.entries.forEach { level -> SetupOption(level.displayName, difficulty == level) { difficulty = level } }
                }
            }
            item {
                MorphAction(
                    title = LocalAppStrings.current.hubStartMatch,
                    subtitle = "",
                    icon = { Icon(Icons.Default.PlayArrow, contentDescription = null) },
                    onClick = {
                        onStart(
                            LocalMatchSetup(
                                playerCount = playerCount,
                                deckSize = deckSize,
                                botDifficulty = difficulty,
                                gameMode = gameMode,
                                opponentEngine = OpponentEngine.CLASSIC
                            ).normalized()
                        )
                    },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    compact = true
                )
            }
        }
    }
}

@Composable
private fun SetupGroup(title: String, content: @Composable androidx.compose.foundation.layout.RowScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun androidx.compose.foundation.layout.RowScope.SetupOption(label: String, selected: Boolean, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val corner by animateDpAsState(
        targetValue = if (pressed) 10.dp else 18.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "choiceMorph"
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>(),
        label = "choicePress"
    )
    val shape = RoundedCornerShape(corner)
    Box(
        modifier = Modifier
            .weight(1f)
            .height(46.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(shape)
            .background(if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
