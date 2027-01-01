package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexDirection
import androidx.compose.foundation.layout.FlexJustifyContent
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cardgames.BlackjackEngine
import com.example.cardgames.BlackjackStatus
import com.example.cardgames.CardGameId
import com.example.cardgames.CrazyEightsEngine
import com.example.cardgames.GameDeck
import com.example.cardgames.GoFishEngine
import com.example.cardgames.HeartsEngine
import com.example.cardgames.LastCardEngine
import com.example.cardgames.FreeCellEngine
import com.example.cardgames.SolitaireEngine
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.collectAsState
import com.example.cardgames.DebertzEngine
import com.example.cardgames.DebertzPhase
import com.example.cardgames.SpiderSolitaireEngine
import com.example.cardgames.ThousandEngine
import com.example.cardgames.ThousandPhase
import com.example.multiplayer.OnlineGameRoomManager
import com.example.multiplayer.UniversalGameAction
import com.example.cardgames.SpadesEngine
import com.example.cardgames.WarEngine
import com.example.durak.model.Card
import com.example.durak.model.Rank
import com.example.durak.model.Suit
import com.example.ui.components.CardBackGraphic
import com.example.ui.components.ExpressiveBackButton
import com.example.ui.components.HapticsUtil
import com.example.ui.components.SoundManager
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.components.PlayingCardView
import com.example.ui.components.TableChoiceChip
import com.example.ui.components.TableFeltBackground
import com.example.ui.components.TableFilledAction
import com.example.ui.components.TableOutlinedAction
import com.example.ui.components.tableAccentTextColor
import com.example.ui.components.tablePrimaryTextColor
import com.example.ui.components.tableSecondaryTextColor
import com.example.ui.theme.ExpressiveCorners
import kotlinx.coroutines.delay

private val PillShape = RoundedCornerShape(999.dp)
private val StatusPillShape = RoundedCornerShape(16.dp)
private val SlotShape = RoundedCornerShape(12.dp)

private data class OpponentSeat(
    val name: String,
    val stat: String,
    val isActive: Boolean = false,
)

@Composable
fun CardGameSessionScreen(
    gameId: CardGameId,
    playerCount: Int,
    onRecordMatch: (gameTitle: String, opponentCount: Int, humanWon: Boolean, isDraw: Boolean, roundsPlayed: Int) -> Unit = { _, _, _, _, _ -> },
    onBack: () -> Unit,
) {
    val sStrings = LocalAppStrings.current
    val names = remember(playerCount, sStrings) { listOf(sStrings.sessionYou) + (2..playerCount).map { "${sStrings.sessionBotPrefix} ${it - 1}" } }
    LaunchedEffect(gameId) { SoundManager.playCardDeal() }
    val onlineStatus by OnlineGameRoomManager.status.collectAsState()
    var showOnlineDialog by remember { mutableStateOf(false) }

    val openOnline: () -> Unit = { showOnlineDialog = true }
    val onlineLabel = if (onlineStatus.active) "${sStrings.onlineRoomBtn} · ${onlineStatus.roomCode}" else sStrings.onlineRoomBtn

    androidx.compose.runtime.CompositionLocalProvider(
        LocalOnlineAction provides OnlineHeaderState(
            label = onlineLabel,
            active = onlineStatus.active,
            onClick = openOnline,
        ),
        LocalMatchRecorder provides onRecordMatch,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            when (gameId) {
                CardGameId.CRAZY_EIGHTS -> CrazyEightsSession(names, onBack)
                CardGameId.WAR -> WarSession(names, onBack)
                CardGameId.GO_FISH -> GoFishSession(names, onBack)
                CardGameId.BLACKJACK -> BlackjackSession(names, onBack)
                CardGameId.HEARTS -> HeartsSession(names, onBack)
                CardGameId.SPADES -> SpadesSession(names, onBack)
                CardGameId.SOLITAIRE -> SolitaireSession(onBack)
                CardGameId.LAST_CARD -> LastCardSession(names, onBack)
                CardGameId.FREECELL -> FreeCellSession(onBack)
                CardGameId.SPIDER -> SpiderSession(onBack)
                CardGameId.DEBERTZ -> DebertzSession(names, onBack)
                CardGameId.THOUSAND -> ThousandSession(names, onBack)
                CardGameId.RUMMY -> RummySession(names, onBack)
                CardGameId.TEXAS_HOLDEM -> TexasHoldemSession(names, onBack)
                else -> TableFeltBackground(Modifier.fillMaxSize()) {
                    Column(Modifier.fillMaxSize().statusBarsPadding().padding(24.dp)) {
                        ExpressiveBackButton(onClick = onBack, contentDescription = sStrings.sessionLeaveMatch)
                    }
                }
            }
        }
    }

    if (showOnlineDialog) {
        UniversalOnlineRoomDialog(
            gameId = gameId,
            onDismiss = { showOnlineDialog = false },
        )
    }
}

private data class OnlineHeaderState(
    val label: String = "",
    val active: Boolean = false,
    val onClick: () -> Unit = {},
)

private val LocalOnlineAction = androidx.compose.runtime.compositionLocalOf { OnlineHeaderState() }
private val LocalMatchRecorder = androidx.compose.runtime.compositionLocalOf<(String, Int, Boolean, Boolean, Int) -> Unit> { { _, _, _, _, _ -> } }

/** Shared Material 3 Expressive top bar for all card game tables with non-overlapping Online button. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SessionHeader(title: String, subtitle: String, onBack: () -> Unit) {
    val hapticContext = LocalContext.current
    val onlineState = LocalOnlineAction.current
    val isCompactHeight = LocalConfiguration.current.screenHeightDp < 500
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 14.dp, vertical = if (isCompactHeight) 4.dp else 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        ExpressiveBackButton(
            onClick = {
                HapticsUtil.click(hapticContext)
                SoundManager.playTap()
                onBack()
            },
            contentDescription = LocalAppStrings.current.sessionLeaveMatch,
            size = if (isCompactHeight) 38.dp else 44.dp,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(1.dp),
        ) {
            Surface(
                shape = PillShape,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.88f),
            ) {
                Text(
                    text = title.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 2.dp),
                )
            }
            Text(
                text = subtitle,
                style = if (isCompactHeight) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                color = tablePrimaryTextColor(),
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        if (onlineState.label.isNotBlank()) {
            Button(
                onClick = onlineState.onClick,
                shapes = ButtonDefaults.shapes(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier.height(if (isCompactHeight) 34.dp else 38.dp),
                colors = if (onlineState.active) {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    )
                } else {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                    )
                },
            ) {
                Text(
                    text = onlineState.label,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                )
            }
        }
    }
}

/** Zone 1 opponent pill strip matching the 3-zone portrait card table layout. */
@Composable
private fun OpponentStrip(
    seats: List<OpponentSeat>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
        seats.forEach { seat ->
            val containerColor = if (seat.isActive) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.88f)
            }
            val contentColor = if (seat.isActive) {
                MaterialTheme.colorScheme.onPrimaryContainer
            } else {
                MaterialTheme.colorScheme.onSurface
            }
            Surface(
                modifier = Modifier.weight(1f, fill = false),
                shape = MaterialTheme.shapes.medium,
                color = containerColor,
                border = if (seat.isActive) {
                    BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                } else {
                    BorderStroke(0.75.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))
                },
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = seat.name,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = contentColor,
                        maxLines = 1,
                    )
                    Text(
                        text = seat.stat,
                        style = MaterialTheme.typography.labelSmall,
                        color = contentColor.copy(alpha = 0.8f),
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

/** Zone 2 shared Material 3 Expressive table surface with crisp hairline border. */
@Composable
private fun SessionTable(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 560.dp),
        shape = ExpressiveCorners.ExtraExtraLarge,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        tonalElevation = 2.dp,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.42f),
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content,
        )
    }
}

/** Expressive status pill with smooth animated message transitions across all card games. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun StatusLine(message: String) {
    val fadeInSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
    val fadeOutSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
    Surface(
        shape = StatusPillShape,
        color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.72f),
        border = BorderStroke(
            width = 0.75.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f),
        ),
    ) {
        AnimatedContent(
            targetState = message,
            transitionSpec = { fadeIn(fadeInSpec) togetherWith fadeOut(fadeOutSpec) },
            label = "sessionStatus",
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
        ) { text ->
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

/** Zone 3 thumb-reachable player hand tray with clipped scrolling row. */
@Composable
private fun HandTrayForGame(
    title: String,
    cardCount: Int,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 3.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 12.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Surface(
                    shape = PillShape,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Text(
                        text = String.format(LocalAppStrings.current.sessionCardsFmt, cardCount),
                        style = MaterialTheme.typography.labelSmall,
                        color = tableAccentTextColor(),
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                    )
                }
            }
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun WinnerDialog(
    text: String,
    isWin: Boolean = true,
    isDraw: Boolean = false,
    gameId: CardGameId? = null,
    opponentCount: Int = 1,
    roundsPlayed: Int = 1,
    moves: Int = 0,
    isDailySeed: Boolean = false,
    onPlayAgain: (() -> Unit)? = null,
    onBack: () -> Unit,
) {
    val wStrings = LocalAppStrings.current
    val context = LocalContext.current
    val recordMatch = LocalMatchRecorder.current
    LaunchedEffect(text) {
        if (isWin) SoundManager.playWin() else if (!isDraw) SoundManager.playLose()
        if (gameId != null) {
            recordMatch(gameId.title, opponentCount, isWin, isDraw, roundsPlayed)
            if (isWin) {
                com.example.data.PersonalBestsManager.recordWin(context, gameId, moves = moves, isDailySeed = isDailySeed)
            }
        }
    }
    AlertDialog(
        onDismissRequest = {},
        title = { Text(wStrings.sessionMatchComplete, fontWeight = FontWeight.ExtraBold) },
        text = { Text(text) },
        dismissButton = if (onPlayAgain != null) {
            {
                Button(
                    onClick = { SoundManager.playTap(); onBack() },
                    shapes = ButtonDefaults.shapes(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                    ),
                ) { Text(wStrings.sessionLibrary) }
            }
        } else null,
        confirmButton = {
            Button(
                onClick = { SoundManager.playCardDeal(); (onPlayAgain ?: onBack)() },
                shapes = ButtonDefaults.shapes(),
            ) { Text(if (onPlayAgain != null) wStrings.sessionPlayAgain else wStrings.sessionBackToLibrary) }
        },
    )
}

@Composable
private fun SuitPickerDialog(
    title: String = LocalAppStrings.current.sessionChooseSuit,
    selectedSuit: Suit? = null,
    onPick: (Suit) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, fontWeight = FontWeight.ExtraBold) },
        text = {
            FlexBox(
                config = {
                    direction(FlexDirection.Row)
                    wrap(FlexWrap.Wrap)
                    justifyContent(FlexJustifyContent.Center)
                    gap(8.dp)
                }
            ) {
                Suit.entries.forEach { suit ->
                    TableChoiceChip(
                        title = "${suit.symbol} ${suit.suitName}",
                        selected = selectedSuit == suit,
                        onClick = { onPick(suit) },
                    )
                }
            }
        },
        confirmButton = {},
    )
}

@Composable
private fun ActiveSuitBadge(suit: Suit) {
    val tint = if (suit.isRed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, tint.copy(alpha = 0.35f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(suit.symbol, fontSize = 22.sp, color = tint)
            Column {
                val suitStrings = LocalAppStrings.current
                Text(suitStrings.activeSuitLabel, style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                Text(localizedSuitName(suit, suitStrings), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold, color = tint)
            }
        }
    }
}

private fun localizedSuitName(suit: Suit, strings: com.example.ui.i18n.AppStrings): String = when (suit) {
    Suit.SPADES -> strings.suitSpades
    Suit.HEARTS -> strings.suitHearts
    Suit.DIAMONDS -> strings.suitDiamonds
    Suit.CLUBS -> strings.suitClubs
}

private fun localizedSessionMessage(raw: String, strings: com.example.ui.i18n.AppStrings): String {
    val drewSuffix = " drew a card"
    if (raw.endsWith(drewSuffix)) {
        return String.format(strings.drewCardFmt, raw.removeSuffix(drewSuffix))
    }
    val passedSuffix = " passed"
    if (raw.endsWith(passedSuffix)) {
        return String.format(strings.passedFmt, raw.removeSuffix(passedSuffix))
    }
    val playedMarker = " played "
    if (raw.contains(playedMarker)) {
        val parts = raw.split(playedMarker, limit = 2)
        return String.format(strings.playedFmt, parts[0], parts[1])
    }
    val choseMarker = " chose "
    if (raw.contains(choseMarker)) {
        val parts = raw.split(choseMarker, limit = 2)
        val localizedSuit = when (parts[1].trim()) {
            "Spades" -> strings.suitSpades
            "Hearts" -> strings.suitHearts
            "Diamonds" -> strings.suitDiamonds
            "Clubs" -> strings.suitClubs
            else -> parts[1]
        }
        return String.format(strings.choseSuitFmt, parts[0], localizedSuit)
    }
    return raw
}

// ---------------------------------------------------------------------
// Crazy Eights
// ---------------------------------------------------------------------

@Composable
private fun CrazyEightsSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { CrazyEightsEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var suitPickerFor by remember { mutableStateOf<Card?>(null) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val currentPlayer = state.players[state.currentPlayerIndex]
    val humanPlayer = state.players[0]
    val humanTurn = state.currentPlayerIndex == 0 && !state.isGameOver

    LaunchedEffect(state.currentPlayerIndex, state.isGameOver, state.drawPile.size, state.discardPile.size) {
        if (!state.isGameOver && state.currentPlayerIndex != 0) {
            delay(560)
            val bot = state.players[state.currentPlayerIndex]
            val playable = bot.hand.filter { engine.canPlay(state, it) }
            val nonEight = playable.firstOrNull { it.rank != Rank.EIGHT }
            val choice = nonEight ?: playable.firstOrNull()
            if (choice != null) {
                val chosenSuit = if (choice.rank == Rank.EIGHT) {
                    Suit.entries.maxByOrNull { s -> bot.hand.count { it.id != choice.id && it.suit == s } } ?: Suit.SPADES
                } else null
                state = engine.playCard(state, choice, chosenSuit)
            } else {
                val afterDraw = engine.drawCard(state)
                if (afterDraw.currentPlayerIndex == state.currentPlayerIndex && !afterDraw.isGameOver) {
                    val botAfter = afterDraw.players[afterDraw.currentPlayerIndex]
                    val playableAfter = botAfter.hand.filter { engine.canPlay(afterDraw, it) }
                    val c2 = playableAfter.firstOrNull { it.rank != Rank.EIGHT } ?: playableAfter.firstOrNull()
                    state = if (c2 != null) {
                        val s2 = if (c2.rank == Rank.EIGHT) {
                            Suit.entries.maxByOrNull { s -> botAfter.hand.count { it.id != c2.id && it.suit == s } } ?: Suit.SPADES
                        } else null
                        engine.playCard(afterDraw, c2, s2)
                    } else {
                        engine.pass(afterDraw)
                    }
                } else {
                    state = afterDraw
                }
            }
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Crazy Eights",
                subtitle = if (humanTurn) strings.yourTurnLabel else String.format(strings.thinkingFmt, currentPlayer.name),
                onBack = onBack,
            )
            if (state.players.size > 1) {
                OpponentStrip(
                    seats = state.players.drop(1).mapIndexed { idx, p ->
                        OpponentSeat(p.name, String.format(strings.cardsFmt, p.hand.size), idx + 1 == state.currentPlayerIndex)
                    },
                )
            }
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(localizedSessionMessage(state.message, strings))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(if (isCompact) 12.dp else 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(String.format(strings.deckFmt, state.drawPile.size), style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            val dw = if (isCompact) 48.dp else 58.dp
                            val dh = if (isCompact) 68.dp else 86.dp
                            Box(
                                modifier = Modifier
                                    .size(width = dw, height = dh)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(enabled = humanTurn) { state = engine.drawCard(state) },
                            ) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(strings.discardLabel, style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            AnimatedContent(
                                targetState = state.topCard,
                                transitionSpec = {
                                    (slideInVertically { it / 3 } + scaleIn(initialScale = 0.86f) + fadeIn())
                                        .togetherWith(scaleOut(targetScale = 0.9f) + fadeOut())
                                },
                                label = "crazyEightsTopCard",
                            ) { topCard ->
                                PlayingCardView(
                                    card = topCard,
                                    width = if (isCompact) 54.dp else 68.dp,
                                    height = if (isCompact) 76.dp else 100.dp,
                                    isSelectable = false,
                                )
                            }
                        }
                        ActiveSuitBadge(state.activeSuit)
                    }
                }
            }
            HandTrayForGame(title = strings.yourHandUpper, cardCount = humanPlayer.hand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanPlayer.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val playable = humanTurn && engine.canPlay(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = if (isCompact) 48.dp else 60.dp,
                            height = if (isCompact) 68.dp else 88.dp,
                            isSelectable = playable,
                            onClick = if (playable) {
                                {
                                    SoundManager.playCardSnap()
                                    if (card.rank == Rank.EIGHT) suitPickerFor = card
                                    else state = engine.playCard(state, card)
                                }
                            } else null,
                        )
                    }
                }
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    TableOutlinedAction(
                        title = strings.drawAction,
                        enabled = humanTurn,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.drawCard(state) },
                    )
                    TableOutlinedAction(
                        title = strings.passAction,
                        enabled = humanTurn,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.pass(state) },
                    )
                }
            }
        }

        suitPickerFor?.let { card ->
            SuitPickerDialog(
                onPick = { suit ->
                    state = engine.playCard(state, card, suit)
                    suitPickerFor = null
                },
                onDismiss = { suitPickerFor = null },
            )
        }

        if (state.isGameOver) {
            val winnerIdx = state.winnerIndex
            WinnerDialog(
                text = String.format(strings.winnerGameFmt, winnerIdx?.let { state.players.getOrNull(it)?.name } ?: strings.sessionYou, "Crazy Eights"),
                isWin = winnerIdx == 0,
                gameId = CardGameId.CRAZY_EIGHTS,
                opponentCount = state.players.size - 1,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// War
// ---------------------------------------------------------------------

@Composable
private fun WarSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { WarEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("War", String.format(strings.roundFmt, state.round), onBack)
            OpponentStrip(
                seats = state.players.map { p ->
                    OpponentSeat(p.name, String.format(strings.cardsFmt, p.cards.size), false)
                },
            )
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(localizedSessionMessage(state.message, strings))
                    AnimatedVisibility(
                        visible = state.battleCards.isNotEmpty(),
                        enter = slideInVertically { it / 4 } + scaleIn(initialScale = 0.9f) + fadeIn(),
                        exit = scaleOut(targetScale = 0.9f) + fadeOut(),
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(strings.warBattlefield, style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
                            LazyRow(
                                modifier = Modifier.clipToBounds(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                items(state.battleCards, key = { it.id }, contentType = { "playingCard" }) { card ->
                                    PlayingCardView(
                                        card = card,
                                        modifier = Modifier.animateItem(),
                                        width = if (isCompact) 48.dp else 58.dp,
                                        height = if (isCompact) 68.dp else 84.dp,
                                        isSelectable = false,
                                    )
                                }
                            }
                        }
                    }
                    if (state.battleCards.isEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box(Modifier.size(if (isCompact) 48.dp else 58.dp, if (isCompact) 68.dp else 84.dp).clip(RoundedCornerShape(12.dp))) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                            Box(Modifier.size(if (isCompact) 48.dp else 58.dp, if (isCompact) 68.dp else 84.dp).clip(RoundedCornerShape(12.dp))) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                        }
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                TableFilledAction(
                    title = strings.warRevealBattle,
                    enabled = !state.isGameOver,
                    onClick = {
                        SoundManager.playCardSnap()
                        state = engine.playBattle(state)
                    },
                )
            }
        }

        if (state.isGameOver) {
            val winnerIdx = state.winnerIndex
            WinnerDialog(
                text = String.format(strings.winnerGameFmt, winnerIdx?.let { state.players.getOrNull(it)?.name } ?: strings.sessionYou, "War"),
                isWin = winnerIdx == 0,
                gameId = CardGameId.WAR,
                opponentCount = state.players.size - 1,
                roundsPlayed = state.round.coerceAtLeast(1),
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Go Fish (with bot auto-play)
// ---------------------------------------------------------------------

@Composable
private fun GoFishSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { GoFishEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var selectedRank by remember { mutableStateOf<Rank?>(null) }
    var selectedTarget by remember { mutableStateOf<Int?>(null) }
    val currentPlayer = state.players[state.currentPlayerIndex]
    val humanPlayer = state.players[0]
    val humanTurn = state.currentPlayerIndex == 0 && !state.isGameOver

    LaunchedEffect(state.currentPlayerIndex, state.isGameOver, state.drawPile.size, currentPlayer.hand.size) {
        if (!state.isGameOver && state.currentPlayerIndex != 0) {
            delay(650)
            val bot = state.players[state.currentPlayerIndex]
            val targetIdx = state.players.indices
                .filter { it != state.currentPlayerIndex && state.players[it].hand.isNotEmpty() }
                .randomOrNull()
                ?: state.players.indices.firstOrNull { it != state.currentPlayerIndex }
            val askRank = bot.hand.groupingBy { it.rank }.eachCount().maxByOrNull { it.value }?.key
            if (targetIdx != null && askRank != null) {
                state = engine.ask(state, targetIdx, askRank)
            }
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Go Fish",
                subtitle = "${if (humanTurn) strings.yourTurnLabel else String.format(strings.thinkingFmt, currentPlayer.name)} · ${String.format(strings.pondFmt, state.drawPile.size)}",
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.mapIndexed { idx, p ->
                    OpponentSeat(p.name, "${p.hand.size} · ★${p.books}", idx == state.currentPlayerIndex)
                },
            )
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(localizedSessionMessage(state.message, strings))
                    Text(strings.sortRank, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    FlexBox(
                        config = {
                            direction(FlexDirection.Row)
                            wrap(FlexWrap.Wrap)
                            justifyContent(FlexJustifyContent.Center)
                            gap(8.dp)
                        }
                    ) {
                        humanPlayer.hand.map { it.rank }.distinct().sortedBy { it.value }.forEach { rank ->
                            TableChoiceChip(
                                title = rank.label,
                                selected = selectedRank == rank,
                                onClick = { if (humanTurn) selectedRank = rank },
                            )
                        }
                    }
                    Text(strings.playersLabel, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    FlexBox(
                        config = {
                            direction(FlexDirection.Row)
                            wrap(FlexWrap.Wrap)
                            justifyContent(FlexJustifyContent.Center)
                            gap(8.dp)
                        }
                    ) {
                        state.players.indices.filter { it != 0 }.forEach { index ->
                            TableChoiceChip(
                                title = state.players[index].name,
                                selected = selectedTarget == index,
                                onClick = { if (humanTurn) selectedTarget = index },
                            )
                        }
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                TableFilledAction(
                    title = run {
                        val tIdx = selectedTarget
                        val rVal = selectedRank
                        if (rVal != null && tIdx != null && tIdx in state.players.indices) {
                            String.format(strings.askFmt, state.players[tIdx].name, rVal.label)
                        } else {
                            strings.selectRankAndPlayer
                        }
                    },
                    enabled = humanTurn && selectedRank != null && selectedTarget != null,
                    onClick = {
                        val tIdx = selectedTarget
                        val rVal = selectedRank
                        if (tIdx != null && rVal != null) {
                            SoundManager.playCardSnap()
                            state = engine.ask(state, tIdx, rVal)
                        }
                        selectedRank = null
                        selectedTarget = null
                    },
                )
            }
        }

        if (state.isGameOver) {
            val winnerPlayer = state.winnerIndex?.let { state.players.getOrNull(it) }
            val isDraw = state.winnerIndices.size > 1
            val isWin = !isDraw && state.winnerIndex == 0
            val text = if (isDraw) {
                String.format(strings.tieBetweenFmt, state.winnerIndices.mapNotNull { state.players.getOrNull(it)?.name }.joinToString())
            } else {
                String.format(strings.winnerBooksFmt, winnerPlayer?.name ?: strings.sessionYou, winnerPlayer?.books ?: 0)
            }
            WinnerDialog(
                text = text,
                isWin = isWin,
                isDraw = isDraw,
                gameId = CardGameId.GO_FISH,
                opponentCount = state.players.size - 1,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Blackjack (with bot & dealer auto-play)
// ---------------------------------------------------------------------

@Composable
private fun BlackjackSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { BlackjackEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val humanPlayer = state.players[0]
    val activeIdx = state.currentPlayerIndex.coerceIn(0, state.players.lastIndex)
    val activePlayer = state.players[activeIdx]
    val humanTurn = !state.dealerTurn && !state.isGameOver && activeIdx == 0 && humanPlayer.status == BlackjackStatus.ACTIVE
    val visibleDealerCards = state.dealerHand.filter { it.isFaceUp }
    val dealerScoreLabel = if (state.dealerTurn || state.isGameOver) {
        "${GameDeck.handValue(state.dealerHand)}"
    } else {
        "${GameDeck.handValue(visibleDealerCards)}+"
    }

    // Auto-play bots (< 17 hits, >= 17 stands) and dealer cleanly
    LaunchedEffect(state.currentPlayerIndex, state.dealerTurn, state.isGameOver, activePlayer.hand.size) {
        if (state.isGameOver) return@LaunchedEffect
        if (state.dealerTurn) {
            delay(550)
            state = engine.playDealer(state)
        } else if (activeIdx != 0) {
            delay(520)
            val total = GameDeck.handValue(activePlayer.hand)
            state = if (total < 17) engine.hit(state) else engine.stand(state)
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Blackjack",
                subtitle = if (state.dealerTurn) strings.dealerTurn else String.format(strings.turnFmt, activePlayer.name),
                onBack = onBack,
            )
            if (state.players.size > 1) {
                OpponentStrip(
                    seats = state.players.drop(1).mapIndexed { idx, p ->
                        OpponentSeat(
                            p.name,
                            "${GameDeck.handValue(p.hand)} · ${p.status.label(strings)}",
                            !state.dealerTurn && idx + 1 == state.currentPlayerIndex,
                        )
                    },
                )
            }
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    Surface(shape = PillShape, color = MaterialTheme.colorScheme.secondaryContainer) {
                        Text(
                            text = "${strings.dealerLabel} · $dealerScoreLabel",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        )
                    }
                    LazyRow(
                        modifier = Modifier.clipToBounds(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(state.dealerHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                            PlayingCardView(
                                card = card,
                                width = if (isCompact) 48.dp else 60.dp,
                                height = if (isCompact) 68.dp else 88.dp,
                                isSelectable = false,
                            )
                        }
                    }
                    StatusLine(localizedSessionMessage(state.message, strings))
                }
            }
            HandTrayForGame(
                title = "${humanPlayer.name.uppercase()} · ${GameDeck.handValue(humanPlayer.hand)}",
                cardCount = humanPlayer.hand.size,
            ) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanPlayer.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = if (isCompact) 50.dp else 62.dp,
                            height = if (isCompact) 72.dp else 90.dp,
                            isSelectable = false,
                        )
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                ) {
                    if (state.dealerTurn) {
                        TableFilledAction(
                            title = strings.dealerPlays,
                            enabled = !state.isGameOver,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { state = engine.playDealer(state) },
                        )
                    } else {
                        TableFilledAction(
                            title = strings.hitAction,
                            enabled = humanTurn,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                SoundManager.playCardSnap()
                                state = engine.hit(state)
                            },
                        )
                        TableOutlinedAction(
                            title = strings.standAction,
                            enabled = humanTurn,
                            modifier = Modifier.weight(1f),
                            onClick = { state = engine.stand(state) },
                        )
                    }
                }
            }
        }

        if (state.isGameOver) {
            val isWin = humanPlayer.status == BlackjackStatus.WIN
            val isDraw = humanPlayer.status == BlackjackStatus.PUSH
            WinnerDialog(
                text = state.players.joinToString("\n") { "${it.name}: ${it.status.label(strings)} (${GameDeck.handValue(it.hand)})" },
                isWin = isWin,
                isDraw = isDraw,
                gameId = CardGameId.BLACKJACK,
                opponentCount = state.players.size - 1,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

private fun BlackjackStatus.label(s: com.example.ui.i18n.AppStrings): String = when (this) {
    BlackjackStatus.WIN -> s.statsResultWin
    BlackjackStatus.LOSE -> s.statsResultLoss
    BlackjackStatus.PUSH -> s.blackjackPush
    BlackjackStatus.BUST -> "Bust"
    BlackjackStatus.STAND -> s.standAction
    BlackjackStatus.ACTIVE -> s.yourTurnLabel
}

// ---------------------------------------------------------------------
// Hearts (with bot auto-play)
// ---------------------------------------------------------------------

@Composable
private fun HeartsSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { HeartsEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val humanTurn = state.currentPlayerIndex == 0 && !state.isGameOver
    val humanHand = state.players[0].hand

    // Auto-play bot turns cleanly with brief pacing
    LaunchedEffect(state.currentPlayerIndex, state.isGameOver, state.currentTrick.size) {
        if (!state.isGameOver && state.currentPlayerIndex != 0) {
            delay(520)
            val bot = state.players[state.currentPlayerIndex]
            val choice = bot.hand
                .filter { engine.isLegalMove(state, it) }
                .minByOrNull { it.rank.value }
            if (choice != null) {
                state = engine.playCard(state, choice)
            }
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Hearts",
                subtitle = if (humanTurn) strings.yourTurnLabel else String.format(strings.thinkingFmt, state.players[state.currentPlayerIndex].name),
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.drop(1).mapIndexed { i, p ->
                    OpponentSeat(p.name, "${p.score} · ${p.hand.size}", state.currentPlayerIndex == i + 1)
                },
            )
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(localizedSessionMessage(state.message, strings))
                    if (state.currentTrick.isNotEmpty()) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            state.currentTrick.forEach { play ->
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    PlayingCardView(
                                        card = play.card,
                                        width = if (isCompact) 46.dp else 58.dp,
                                        height = if (isCompact) 66.dp else 84.dp,
                                        isSelectable = false,
                                    )
                                    Text(
                                        text = state.players[play.playerIndex].name,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = tableSecondaryTextColor(),
                                    )
                                }
                            }
                        }
                    }
                    Text(
                        text = "${state.players[0].name}: ${state.players[0].score} pts",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = tableSecondaryTextColor(),
                    )
                }
            }
            HandTrayForGame(title = strings.yourHandUpper, cardCount = humanHand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val legal = humanTurn && engine.isLegalMove(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = if (isCompact) 48.dp else 62.dp,
                            height = if (isCompact) 68.dp else 90.dp,
                            isSelectable = legal,
                            onClick = if (legal) {
                                {
                                    SoundManager.playCardSnap()
                                    state = engine.playCard(state, card)
                                }
                            } else null,
                        )
                    }
                }
            }
        }
        if (state.isGameOver) {
            val humanWon = state.winnerName == state.players[0].name
            WinnerDialog(
                text = "${String.format(strings.winnerLowestFmt, state.winnerName)}\n" +
                    state.players.joinToString("\n") { "${it.name}: ${it.score} pts" },
                isWin = humanWon,
                gameId = CardGameId.HEARTS,
                opponentCount = state.players.size - 1,
                roundsPlayed = state.trickNumber,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Spades (with bot auto-play)
// ---------------------------------------------------------------------

@Composable
private fun SpadesSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { SpadesEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val humanTurn = state.currentPlayerIndex == 0 && !state.isGameOver
    val humanHand = state.players[0].hand

    LaunchedEffect(state.currentPlayerIndex, state.isGameOver, state.currentTrick.size) {
        if (!state.isGameOver && state.currentPlayerIndex != 0) {
            delay(520)
            val bot = state.players[state.currentPlayerIndex]
            val choice = bot.hand
                .filter { engine.isLegalMove(state, it) }
                .maxByOrNull { (if (it.suit == Suit.SPADES) 100 else 0) + it.rank.value }
            if (choice != null) {
                state = engine.playCard(state, choice)
            }
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Spades",
                subtitle = if (humanTurn) strings.yourTurnLabel else String.format(strings.thinkingFmt, state.players[state.currentPlayerIndex].name),
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.drop(1).mapIndexed { i, p ->
                    OpponentSeat(p.name, "★${p.tricksWon} · ${p.hand.size}", state.currentPlayerIndex == i + 1)
                },
            )
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(localizedSessionMessage(state.message, strings))
                    if (state.currentTrick.isNotEmpty()) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            state.currentTrick.forEach { play ->
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    PlayingCardView(
                                        card = play.card,
                                        width = if (isCompact) 46.dp else 58.dp,
                                        height = if (isCompact) 66.dp else 84.dp,
                                        isSelectable = false,
                                    )
                                    Text(
                                        text = state.players[play.playerIndex].name,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = tableSecondaryTextColor(),
                                    )
                                }
                            }
                        }
                    }
                    Text(
                        text = "${state.players[0].name}: ★${state.players[0].tricksWon}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = tableSecondaryTextColor(),
                    )
                }
            }
            HandTrayForGame(title = strings.yourHandUpper, cardCount = humanHand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val legal = humanTurn && engine.isLegalMove(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = if (isCompact) 48.dp else 62.dp,
                            height = if (isCompact) 68.dp else 90.dp,
                            isSelectable = legal,
                            onClick = if (legal) {
                                {
                                    SoundManager.playCardSnap()
                                    state = engine.playCard(state, card)
                                }
                            } else null,
                        )
                    }
                }
            }
        }
        if (state.isGameOver) {
            val humanWon = state.winnerName == state.players[0].name
            WinnerDialog(
                text = String.format(strings.winnerGameFmt, state.winnerName ?: strings.sessionYou, "Spades") + "\n" +
                    state.players.joinToString("\n") { "${it.name}: ${it.tricksWon}" },
                isWin = humanWon,
                gameId = CardGameId.SPADES,
                opponentCount = state.players.size - 1,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Solitaire (Klondike: sub-stack selection, clickable foundations, responsive 7-col fit, Daily Deal)
// ---------------------------------------------------------------------

@Composable
private fun SolitaireSession(onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val isUk = strings.navPlay == "Грати"
    val engine = remember { SolitaireEngine() }
    var isDailyDeal by remember { mutableStateOf(false) }
    var state by remember { mutableStateOf(engine.startGame(drawCount = 1)) }
    // Selection: (colIndex, cardIndex) for any face-up sub-stack in a column, or (-1, -1) for waste
    var selectedRef by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SessionHeader(
                title = if (isDailyDeal) "Solitaire ★" else "Solitaire",
                subtitle = String.format(strings.solitaireMovesFmt, state.moves, state.foundationCardCount),
                onBack = onBack,
            )
            androidx.compose.foundation.layout.BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                val colSpacing = 4.dp
                val availW = maxWidth - 16.dp
                val cardW = ((availW - colSpacing * 6) / 7f).coerceIn(40.dp, 68.dp)
                val cardH = (cardW * 1.40f).coerceIn(58.dp, 96.dp)
                val stepY = if (cardH < 72.dp) 18.dp else 22.dp

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    // Top row: Stock + Waste on left, 4 clickable Foundations on right
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            // Stock pile
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(width = cardW, height = cardH)
                                        .clip(SlotShape)
                                        .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.5f))
                                        .clickable(enabled = !state.isGameOver) {
                                            selectedRef = null
                                            SoundManager.playCardDeal()
                                            state = engine.drawFromStock(state)
                                        },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    if (state.stock.isNotEmpty()) {
                                        CardBackGraphic(Modifier.fillMaxSize())
                                    } else {
                                        Text("↻", fontSize = 20.sp, color = tableSecondaryTextColor())
                                    }
                                }
                                Text("${state.stock.size}", style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            }
                            // Waste pile
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                val wasteTop = state.waste.lastOrNull()
                                val wasteSelected = selectedRef == (-1 to -1)
                                if (wasteTop != null) {
                                    PlayingCardView(
                                        card = wasteTop,
                                        width = cardW,
                                        height = cardH,
                                        isSelected = wasteSelected,
                                        isSelectable = true,
                                        onClick = {
                                            val toFoundation = engine.moveWasteToFoundation(state)
                                            if (toFoundation !== state) {
                                                SoundManager.playCardSnap()
                                                selectedRef = null
                                                state = toFoundation
                                            } else {
                                                val targetCol = state.tableau.indexOfFirst { col ->
                                                    engine.canPlaceOnTableau(col, wasteTop)
                                                }
                                                if (targetCol >= 0) {
                                                    SoundManager.playCardSnap()
                                                    selectedRef = null
                                                    state = engine.moveWasteToTableau(state, targetCol)
                                                } else {
                                                    selectedRef = if (wasteSelected) null else (-1 to -1)
                                                }
                                            }
                                        },
                                    )
                                } else {
                                    Box(
                                        Modifier
                                            .size(cardW, cardH)
                                            .clip(SlotShape)
                                            .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.28f)),
                                    )
                                }
                                Text(strings.solitaireWaste, style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor(), maxLines = 1)
                            }
                        }

                        // 4 Clickable Foundation piles
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Suit.entries.forEach { suit ->
                                val topFoundation = state.foundations[suit]?.lastOrNull()
                                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(cardW, cardH)
                                            .clip(SlotShape)
                                            .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.35f))
                                            .clickable {
                                                val sel = selectedRef
                                                val next = when {
                                                    sel == (-1 to -1) -> engine.moveWasteToFoundation(state)
                                                    sel != null && sel.first >= 0 -> engine.moveTableauToFoundation(state, sel.first)
                                                    else -> engine.moveWasteToFoundation(state)
                                                }
                                                if (next !== state) {
                                                    SoundManager.playCardSnap()
                                                    state = next
                                                }
                                                selectedRef = null
                                            },
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        if (topFoundation != null) {
                                            PlayingCardView(card = topFoundation, width = cardW, height = cardH, isSelectable = false)
                                        } else {
                                            Text(
                                                text = suit.symbol,
                                                fontSize = 18.sp,
                                                color = if (suit.isRed) MaterialTheme.colorScheme.error.copy(alpha = 0.7f) else tableSecondaryTextColor(),
                                            )
                                        }
                                    }
                                    Text("${state.foundations[suit]?.size ?: 0}", style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                                }
                            }
                        }
                    }

                    // 7 Responsive Tableau Columns fitting cleanly across the phone screen
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(colSpacing),
                        verticalAlignment = Alignment.Top,
                    ) {
                        state.tableau.forEachIndexed { colIndex, column ->
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                if (column.isEmpty()) {
                                    Surface(
                                        onClick = {
                                            val sel = selectedRef
                                            if (sel == (-1 to -1)) {
                                                val next = engine.moveWasteToTableau(state, colIndex)
                                                if (next !== state) SoundManager.playCardSnap()
                                                state = next
                                            } else if (sel != null && sel.first >= 0) {
                                                val next = engine.moveTableauStack(state, sel.first, sel.second, colIndex)
                                                if (next !== state) SoundManager.playCardSnap()
                                                state = next
                                            } else {
                                                val next = engine.moveWasteToTableau(state, colIndex)
                                                if (next !== state) SoundManager.playCardSnap()
                                                state = next
                                            }
                                            selectedRef = null
                                        },
                                        shape = SlotShape,
                                        color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.35f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
                                        modifier = Modifier.size(cardW, cardH),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text("K", style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
                                        }
                                    }
                                } else {
                                    val stackHeight = stepY * (column.size - 1) + cardH
                                    Box(
                                        modifier = Modifier
                                            .width(cardW)
                                            .height(stackHeight),
                                    ) {
                                        column.forEachIndexed { rowIdx, card ->
                                            val isTop = rowIdx == column.lastIndex
                                            val isCardSelected = selectedRef?.let { it.first == colIndex && rowIdx >= it.second } == true
                                            PlayingCardView(
                                                card = card,
                                                width = cardW,
                                                height = cardH,
                                                isSelected = isCardSelected,
                                                isSelectable = card.isFaceUp,
                                                modifier = Modifier.padding(top = stepY * rowIdx),
                                                onClick = if (card.isFaceUp) {
                                                    {
                                                        val sel = selectedRef
                                                        if (sel == null) {
                                                            if (isTop) {
                                                                val toFound = engine.moveTableauToFoundation(state, colIndex)
                                                                if (toFound !== state) {
                                                                    SoundManager.playCardSnap()
                                                                    state = toFound
                                                                } else {
                                                                    selectedRef = colIndex to rowIdx
                                                                }
                                                            } else {
                                                                selectedRef = colIndex to rowIdx
                                                            }
                                                        } else if (sel.first == colIndex && sel.second == rowIdx) {
                                                            selectedRef = null
                                                        } else if (sel == (-1 to -1)) {
                                                            val next = engine.moveWasteToTableau(state, colIndex)
                                                            if (next !== state) SoundManager.playCardSnap()
                                                            state = next
                                                            selectedRef = null
                                                        } else if (sel.first != colIndex) {
                                                            val next = engine.moveTableauStack(state, sel.first, sel.second, colIndex)
                                                            if (next !== state) SoundManager.playCardSnap()
                                                            state = next
                                                            selectedRef = null
                                                        } else {
                                                            selectedRef = colIndex to rowIdx
                                                        }
                                                    }
                                                } else null,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                    StatusLine(localizedSessionMessage(state.message, strings))
                }
            }

            // Bottom action bar with Daily Deal
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TableOutlinedAction(
                    title = strings.solitaireUndo,
                    enabled = state.canUndo,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedRef = null
                        state = engine.undo(state)
                    },
                )
                TableOutlinedAction(
                    title = if (isUk) "Денна" else "Daily",
                    modifier = Modifier.weight(0.9f),
                    onClick = {
                        selectedRef = null
                        isDailyDeal = true
                        SoundManager.playCardDeal()
                        state = engine.startGame(
                            drawCount = 1,
                            seed = OnlineGameRoomManager.dailySeedFor(CardGameId.SOLITAIRE),
                        )
                    },
                )
                TableFilledAction(
                    title = strings.solitaireNewDeal,
                    modifier = Modifier.weight(1.1f),
                    onClick = {
                        selectedRef = null
                        isDailyDeal = false
                        SoundManager.playCardDeal()
                        state = engine.startGame(drawCount = 1)
                    },
                )
            }
        }

        if (state.isGameOver) {
            WinnerDialog(
                text = String.format(strings.solitaireWonFmt, state.moves),
                isWin = true,
                gameId = CardGameId.SOLITAIRE,
                opponentCount = 0,
                moves = state.moves,
                isDailySeed = isDailyDeal,
                onPlayAgain = {
                    selectedRef = null
                    isDailyDeal = false
                    state = engine.startGame(drawCount = 1)
                },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Last Card (with real bot AI auto-play)
// ---------------------------------------------------------------------

@Composable
private fun LastCardSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { LastCardEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var pendingWildCard by remember { mutableStateOf<Card?>(null) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val current = state.players[state.currentPlayerIndex]
    val humanPlayer = state.players[0]
    val humanTurn = state.currentPlayerIndex == 0 && !state.isGameOver

    LaunchedEffect(state.currentPlayerIndex, state.isGameOver, state.discardPile.size, state.pendingDrawPenalty) {
        if (!state.isGameOver && state.currentPlayerIndex != 0) {
            delay(560)
            val bot = state.players[state.currentPlayerIndex]
            val playable = bot.hand.filter { engine.canPlay(state, it) }
            val choice = if (state.pendingDrawPenalty > 0) {
                playable.firstOrNull { it.rank == Rank.TWO }
            } else {
                playable.firstOrNull { it.rank != Rank.EIGHT } ?: playable.firstOrNull()
            }
            if (choice != null) {
                val chosenSuit = if (choice.rank == Rank.EIGHT) {
                    Suit.entries.maxByOrNull { s -> bot.hand.count { it.id != choice.id && it.suit == s } } ?: Suit.SPADES
                } else null
                state = engine.playCard(state, choice, declaredSuit = chosenSuit)
            } else {
                state = engine.draw(state)
            }
        }
    }

    pendingWildCard?.let { wildCard ->
        SuitPickerDialog(
            title = strings.lastCardChooseSuit8,
            selectedSuit = state.activeSuit,
            onPick = { suit ->
                state = engine.playCard(state, wildCard, declaredSuit = suit)
                pendingWildCard = null
            },
            onDismiss = { pendingWildCard = null },
        )
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Last Card",
                subtitle = when {
                    state.pendingDrawPenalty > 0 -> String.format(strings.drawPenaltySubFmt, state.pendingDrawPenalty)
                    humanTurn -> strings.yourTurnLabel
                    else -> String.format(strings.thinkingFmt, current.name)
                },
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.drop(1).mapIndexed { idx, p ->
                    OpponentSeat(p.name, String.format(strings.cardsFmt, p.hand.size), idx + 1 == state.currentPlayerIndex)
                },
            )
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(localizedSessionMessage(state.message, strings))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AnimatedContent(
                            targetState = state.topCard,
                            transitionSpec = {
                                (slideInVertically { it / 3 } + scaleIn(initialScale = 0.86f) + fadeIn())
                                    .togetherWith(scaleOut(targetScale = 0.9f) + fadeOut())
                            },
                            label = "lastCardTopCard",
                        ) { top ->
                            PlayingCardView(
                                card = top,
                                width = if (isCompact) 54.dp else 68.dp,
                                height = if (isCompact) 76.dp else 100.dp,
                                isSelectable = false,
                            )
                        }
                        ActiveSuitBadge(state.activeSuit)
                    }
                }
            }
            HandTrayForGame(title = strings.yourHandUpper, cardCount = humanPlayer.hand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanPlayer.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val playable = humanTurn && engine.canPlay(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = if (isCompact) 48.dp else 60.dp,
                            height = if (isCompact) 68.dp else 88.dp,
                            isSelectable = playable,
                            onClick = if (playable) {
                                {
                                    SoundManager.playCardSnap()
                                    if (card.rank == Rank.EIGHT) pendingWildCard = card
                                    else state = engine.playCard(state, card)
                                }
                            } else null,
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    TableFilledAction(
                        title = if (state.pendingDrawPenalty > 0) String.format(strings.drawPenaltyFmt, state.pendingDrawPenalty) else strings.drawAction,
                        enabled = humanTurn,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.draw(state) },
                    )
                    TableOutlinedAction(
                        title = strings.lastCardNew,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.startGame(names) },
                    )
                }
            }
        }
        if (state.isGameOver) {
            val winnerIdx = state.winnerIndex ?: state.players.indices.minByOrNull { state.players[it].hand.size } ?: 0
            val winnerName = state.players.getOrNull(winnerIdx)?.name ?: strings.sessionYou
            WinnerDialog(
                text = String.format(strings.winnerGameFmt, winnerName, "Last Card"),
                isWin = winnerIdx == 0,
                gameId = CardGameId.LAST_CARD,
                opponentCount = state.players.size - 1,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

@Composable
private fun FreeCellSession(onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val isUk = strings.navPlay == "Грати"
    val hapticContext = LocalContext.current
    val engine = remember { FreeCellEngine() }
    var isDailyDeal by remember { mutableStateOf(false) }
    var state by remember { mutableStateOf(engine.startGame()) }
    // Selection: pair of ("cascade" or "cell", index)
    var selectedSource by remember { mutableStateOf<Pair<String, Int>?>(null) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SessionHeader(
                title = "FreeCell",
                subtitle = String.format(strings.solitaireMovesFmt, state.moves, state.foundationCardCount),
                onBack = onBack,
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StatusLine(localizedSessionMessage(state.message, strings))

                // Top row: 4 Free Cells + 4 Foundations
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    state.freeCells.forEachIndexed { idx, card ->
                        val isSelected = selectedSource == ("cell" to idx)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(68.dp)
                                .clip(SlotShape)
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
                                    else MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.42f),
                                )
                                .clickable {
                                    HapticsUtil.click(hapticContext)
                                    val src = selectedSource
                                    if (src == null) {
                                        if (card != null) {
                                            // Double-tap style quick move to foundation if possible
                                            val auto = engine.moveFreeCellToFoundation(state, idx)
                                            if (auto !== state) {
                                                SoundManager.playCardSnap()
                                                state = auto
                                            } else {
                                                selectedSource = "cell" to idx
                                            }
                                        }
                                    } else if (src.first == "cell" && src.second == idx) {
                                        selectedSource = null
                                    } else if (src.first == "cascade" && card == null) {
                                        val next = engine.moveCascadeToFreeCell(state, src.second, idx)
                                        if (next !== state) SoundManager.playCardSnap()
                                        state = next
                                        selectedSource = null
                                    } else {
                                        selectedSource = if (card != null) ("cell" to idx) else null
                                    }
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (card != null) {
                                PlayingCardView(
                                    card = card,
                                    width = 40.dp,
                                    height = 58.dp,
                                    isSelectable = isSelected,
                                    isSelected = isSelected,
                                )
                            } else {
                                Text(
                                    text = "FC",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = tableSecondaryTextColor().copy(alpha = 0.6f),
                                )
                            }
                        }
                    }
                    Suit.entries.forEach { suit ->
                        val pile = state.foundations[suit].orEmpty()
                        val top = pile.lastOrNull()
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(68.dp)
                                .clip(SlotShape)
                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f))
                                .clickable {
                                    val src = selectedSource ?: return@clickable
                                    HapticsUtil.click(hapticContext)
                                    val next = if (src.first == "cascade") {
                                        engine.moveCascadeToFoundation(state, src.second)
                                    } else {
                                        engine.moveFreeCellToFoundation(state, src.second)
                                    }
                                    if (next !== state) SoundManager.playCardSnap()
                                    state = next
                                    selectedSource = null
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (top != null) {
                                PlayingCardView(card = top, width = 40.dp, height = 58.dp, isSelectable = false)
                            } else {
                                Text(
                                    text = suit.symbol,
                                    fontSize = 18.sp,
                                    color = tablePrimaryTextColor().copy(alpha = 0.55f),
                                )
                            }
                        }
                    }
                }

                // 8 Cascades in 2 rows of 4 for comfortable phone touch targets
                for (rowBlock in 0..1) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        for (c in (rowBlock * 4) until (rowBlock * 4 + 4)) {
                            val colCards = state.cascades[c]
                            val isSelected = selectedSource == ("cascade" to c)
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(SlotShape)
                                    .background(
                                        if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                        else MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.22f),
                                    )
                                    .clickable {
                                        HapticsUtil.click(hapticContext)
                                        val src = selectedSource
                                        if (src == null) {
                                            if (colCards.isNotEmpty()) selectedSource = "cascade" to c
                                        } else if (src.first == "cascade" && src.second == c) {
                                            // Tap selected column again -> try foundation first, then free cell
                                            val toFound = engine.moveCascadeToFoundation(state, c)
                                            if (toFound !== state) {
                                                SoundManager.playCardSnap()
                                                state = toFound
                                            } else {
                                                val toCell = engine.moveCascadeToFreeCell(state, c)
                                                if (toCell !== state) {
                                                    SoundManager.playCardSnap()
                                                    state = toCell
                                                }
                                            }
                                            selectedSource = null
                                        } else {
                                            val next = if (src.first == "cascade") {
                                                engine.moveCascadeToCascade(state, src.second, c)
                                            } else {
                                                engine.moveFreeCellToCascade(state, src.second, c)
                                            }
                                            if (next !== state) SoundManager.playCardSnap()
                                            state = next
                                            selectedSource = null
                                        }
                                    }
                                    .padding(4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy((-42).dp),
                            ) {
                                if (colCards.isEmpty()) {
                                    Box(
                                        modifier = Modifier.height(64.dp).fillMaxWidth(),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = "${c + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = tableSecondaryTextColor().copy(alpha = 0.45f),
                                        )
                                    }
                                } else {
                                    colCards.forEachIndexed { cardIdx, card ->
                                        PlayingCardView(
                                            card = card,
                                            width = 58.dp,
                                            height = 76.dp,
                                            isSelectable = isSelected && cardIdx == colCards.lastIndex,
                                            isSelected = isSelected && cardIdx == colCards.lastIndex,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TableOutlinedAction(
                        title = strings.solitaireUndo,
                        enabled = state.canUndo,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedSource = null
                            state = engine.undo(state)
                        },
                    )
                    TableOutlinedAction(
                        title = strings.autoFoundationAction,
                        enabled = !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedSource = null
                            val next = engine.autoMoveToFoundations(state)
                            if (next !== state) SoundManager.playCardSnap()
                            state = next
                        },
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TableOutlinedAction(
                        title = if (isUk) "Денна" else "Daily",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedSource = null
                            isDailyDeal = true
                            SoundManager.playCardDeal()
                            state = engine.startGame(seed = OnlineGameRoomManager.dailySeedFor(CardGameId.FREECELL))
                        },
                    )
                    TableFilledAction(
                        title = strings.solitaireNewDeal,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedSource = null
                            isDailyDeal = false
                            SoundManager.playCardDeal()
                            state = engine.startGame()
                        },
                    )
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = strings.freeCellWinMsg,
                isWin = true,
                gameId = CardGameId.FREECELL,
                opponentCount = 0,
                moves = state.moves,
                isDailySeed = isDailyDeal,
                onPlayAgain = {
                    selectedSource = null
                    isDailyDeal = false
                    state = engine.startGame()
                },
                onBack = onBack,
            )
        }
    }
}

@Composable
private fun SpiderSession(onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val isUk = strings.navPlay == "Грати"
    val hapticContext = LocalContext.current
    val engine = remember { SpiderSolitaireEngine() }
    var isDailyDeal by remember { mutableStateOf(false) }
    var state by remember { mutableStateOf(engine.startGame()) }
    var selectedRun by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SessionHeader(
                title = if (isDailyDeal) "Spider ★" else "Spider Solitaire",
                subtitle = "${strings.spiderRunsLabel}: ${state.completedRuns}/8 · ${state.moves}",
                onBack = onBack,
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StatusLine(localizedSessionMessage(state.message, strings))

                // 10 columns shown as 2 clean rows of 5 for comfortable touch targets
                for (rowBlock in 0..1) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        for (c in (rowBlock * 5) until (rowBlock * 5 + 5)) {
                            val colCards = state.tableau[c]
                            val colSelected = selectedRun?.first == c
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(SlotShape)
                                    .background(
                                        if (colSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f)
                                        else MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.22f),
                                    )
                                    .clickable {
                                        HapticsUtil.click(hapticContext)
                                        val src = selectedRun
                                        if (src == null) {
                                            if (colCards.isNotEmpty()) {
                                                var start = colCards.lastIndex
                                                while (start > 0 && engine.movableRunStart(colCards, start - 1)) {
                                                    start -= 1
                                                }
                                                selectedRun = c to start
                                            }
                                        } else if (src.first == c) {
                                            selectedRun = null
                                        } else {
                                            val next = engine.moveRun(state, src.first, src.second, c)
                                            if (next !== state) SoundManager.playCardSnap()
                                            state = next
                                            selectedRun = null
                                        }
                                    }
                                    .padding(3.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy((-44).dp),
                            ) {
                                if (colCards.isEmpty()) {
                                    Box(
                                        modifier = Modifier.height(64.dp).fillMaxWidth(),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = "${c + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = tableSecondaryTextColor().copy(alpha = 0.45f),
                                        )
                                    }
                                } else {
                                    colCards.forEachIndexed { idx, card ->
                                        val isInSelectedRun = selectedRun?.let { it.first == c && idx >= it.second } == true
                                        if (card.isFaceUp) {
                                            PlayingCardView(
                                                card = card,
                                                width = 52.dp,
                                                height = 68.dp,
                                                isSelectable = isInSelectedRun,
                                                isSelected = isInSelectedRun,
                                            )
                                        } else {
                                            CardBackGraphic(modifier = Modifier.size(width = 52.dp, height = 68.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TableFilledAction(
                    title = "${strings.spiderDealRow} (${state.dealsRemaining})",
                    enabled = !state.isGameOver && state.dealsRemaining > 0,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        selectedRun = null
                        SoundManager.playCardDeal()
                        state = engine.dealRow(state)
                    },
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TableOutlinedAction(
                        title = strings.solitaireUndo,
                        enabled = state.canUndo,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedRun = null
                            state = engine.undo(state)
                        },
                    )
                    TableOutlinedAction(
                        title = if (isUk) "Денна" else "Daily",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedRun = null
                            isDailyDeal = true
                            SoundManager.playCardDeal()
                            state = engine.startGame(seed = OnlineGameRoomManager.dailySeedFor(CardGameId.SPIDER))
                        },
                    )
                    TableOutlinedAction(
                        title = strings.solitaireNewDeal,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedRun = null
                            isDailyDeal = false
                            SoundManager.playCardDeal()
                            state = engine.startGame()
                        },
                    )
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = strings.spiderWinMsg,
                isWin = true,
                gameId = CardGameId.SPIDER,
                opponentCount = 0,
                moves = state.moves,
                isDailySeed = isDailyDeal,
                onPlayAgain = {
                    selectedRun = null
                    isDailyDeal = false
                    state = engine.startGame()
                },
                onBack = onBack,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun UniversalOnlineRoomDialog(
    gameId: CardGameId,
    onDismiss: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val status by OnlineGameRoomManager.status.collectAsState()
    var roomCodeInput by remember { mutableStateOf(status.roomCode) }
    var endpointInput by remember { mutableStateOf(status.endpoint) }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        title = { Text("${strings.onlineRoomTitle} · ${gameId.title}", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = strings.onlineRoomDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (status.active) {
                    Surface(
                        shape = StatusPillShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "${strings.onlineCodeLabel}: ${status.roomCode}",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            if (status.endpoint.isNotBlank()) {
                                Text(
                                    text = "${strings.onlineEndpointLabel}: ${status.endpoint}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                            }
                            Text(
                                text = String.format(strings.onlineSyncedFmt, status.syncedMoves),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = roomCodeInput,
                        onValueChange = { roomCodeInput = it.uppercase().take(8) },
                        label = { Text(strings.onlineCodeLabel) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = endpointInput,
                        onValueChange = { endpointInput = it },
                        label = { Text(strings.onlineEndpointLabel) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        },
        confirmButton = {
            if (status.active) {
                Button(
                    shapes = ButtonDefaults.shapes(),
                    onClick = {
                        OnlineGameRoomManager.leaveRoom()
                        onDismiss()
                    },
                ) {
                    Text(strings.onlineLeaveBtn)
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    androidx.compose.material3.OutlinedButton(
                        shapes = ButtonDefaults.shapes(),
                        enabled = roomCodeInput.isNotBlank() && endpointInput.isNotBlank(),
                        onClick = {
                            OnlineGameRoomManager.joinOnlineRoom(
                                roomCode = roomCodeInput,
                                endpoint = endpointInput,
                                playerName = strings.sessionYou,
                                gameId = gameId,
                            )
                        },
                    ) {
                        Text(strings.onlineJoinBtn, maxLines = 1)
                    }
                    Button(
                        shapes = ButtonDefaults.shapes(),
                        onClick = {
                            OnlineGameRoomManager.hostOnlineRoom(strings.sessionYou, gameId)
                        },
                    ) {
                        Text(strings.onlineHostBtn, maxLines = 1)
                    }
                }
            }
        },
        dismissButton = {
            androidx.compose.material3.TextButton(onClick = onDismiss) {
                Text(strings.cancelAction)
            }
        },
    )
}

@Composable
private fun DebertzSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { DebertzEngine() }
    val onlineStatus by OnlineGameRoomManager.status.collectAsState()
    var state by remember { mutableStateOf(engine.startGame(seed = if (onlineStatus.sharedSeed != 0L) onlineStatus.sharedSeed else null)) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500

    LaunchedEffect(state.currentTurn, state.phase, state.hands[1].size) {
        if (state.phase == DebertzPhase.PLAYING && state.currentTurn == 1) {
            delay(550)
            state = engine.botStep(state)
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().navigationBarsPadding()) {
            SessionHeader(
                title = "Debertz",
                subtitle = "${names[0]} ${state.scores[0]} : ${state.scores[1]} ${names.getOrElse(1) { "Bot" }}",
                onBack = onBack,
            )
            OpponentStrip(
                seats = listOf(
                    OpponentSeat(
                        name = names.getOrElse(1) { "Bot" },
                        stat = "${state.scores[1]} · ${state.roundPoints[1]} · ${state.hands[1].size}",
                        isActive = state.phase == DebertzPhase.PLAYING && state.currentTurn == 1,
                    ),
                ),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(state.message)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        state.trumpCard?.let { trump ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(strings.trumpLabel, style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                                PlayingCardView(
                                    card = trump.copy(isTrump = trump.suit == state.trumpSuit),
                                    width = if (isCompact) 48.dp else 62.dp,
                                    height = if (isCompact) 68.dp else 90.dp,
                                    isSelectable = false,
                                )
                            }
                        }
                        state.leadCard?.let { lead ->
                            PlayingCardView(
                                card = lead,
                                width = if (isCompact) 54.dp else 68.dp,
                                height = if (isCompact) 76.dp else 100.dp,
                                isSelectable = false,
                            )
                        }
                    }
                    state.trumpSuit?.let { suit -> ActiveSuitBadge(suit) }
                    Text(
                        text = "${state.roundPoints[0]} / ${state.roundPoints[1]}",
                        style = MaterialTheme.typography.titleMedium,
                        color = tablePrimaryTextColor(),
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            if (state.phase == DebertzPhase.BIDDING) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    TableFilledAction(
                        title = strings.debertzTakeTrump,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            SoundManager.playCardSnap()
                            state = engine.acceptTrump(state, bidder = 0)
                        },
                    )
                    TableOutlinedAction(
                        title = strings.debertzPassTrump,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.passTrump(state) },
                    )
                }
            } else if (state.phase == DebertzPhase.ROUND_OVER) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                ) {
                    TableFilledAction(
                        title = strings.debertzNextRound,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { state = engine.startGame(scores = state.scores) },
                    )
                }
            } else {
                val myHand = state.hands[0]
                val playable = if (state.phase == DebertzPhase.PLAYING && state.currentTurn == 0) {
                    engine.playableCards(state, 0).toSet()
                } else emptySet()
                HandTrayForGame(title = strings.yourHandUpper, cardCount = myHand.size) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(myHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                            val isLegal = card in playable
                            PlayingCardView(
                                card = card.copy(isTrump = card.suit == state.trumpSuit),
                                modifier = Modifier.animateItem(),
                                width = if (isCompact) 48.dp else 60.dp,
                                height = if (isCompact) 68.dp else 88.dp,
                                isSelectable = isLegal,
                                onClick = if (isLegal) {
                                    {
                                        SoundManager.playCardSnap()
                                        OnlineGameRoomManager.broadcastAction(
                                            UniversalGameAction(
                                                gameId = CardGameId.DEBERTZ.name,
                                                actionType = "PLAY_CARD",
                                                cardId = card.id,
                                            ),
                                        )
                                        state = engine.playCard(state, card)
                                    }
                                } else null,
                            )
                        }
                    }
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = state.message,
                isWin = state.scores[0] >= state.scores[1],
                gameId = CardGameId.DEBERTZ,
                opponentCount = 1,
                roundsPlayed = state.tricksPlayed.coerceAtLeast(1),
                onPlayAgain = { state = engine.startGame() },
                onBack = onBack,
            )
        }
    }
}

@Composable
private fun ThousandSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val engine = remember { ThousandEngine() }
    val onlineStatus by OnlineGameRoomManager.status.collectAsState()
    var state by remember { mutableStateOf(engine.startGame(seed = if (onlineStatus.sharedSeed != 0L) onlineStatus.sharedSeed else null)) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500

    LaunchedEffect(state.currentTurn, state.phase, state.currentTrick.size) {
        if (state.phase == ThousandPhase.PLAYING && state.currentTurn != 0) {
            delay(500)
            state = engine.botStep(state)
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().navigationBarsPadding()) {
            SessionHeader(
                title = "Thousand (1000)",
                subtitle = state.scores.joinToString(" : "),
                onBack = onBack,
            )
            OpponentStrip(
                seats = listOf(1, 2).map { i ->
                    OpponentSeat(
                        name = names.getOrElse(i) { "Bot $i" },
                        stat = "${state.scores[i]} · +${state.roundPoints[i]} · ${state.hands[i].size}",
                        isActive = state.phase == ThousandPhase.PLAYING && state.currentTurn == i,
                    )
                },
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(state.message)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        state.currentTrick.forEach { (pIdx, card) ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                PlayingCardView(
                                    card = card.copy(isTrump = card.suit == state.trumpSuit),
                                    width = if (isCompact) 48.dp else 60.dp,
                                    height = if (isCompact) 68.dp else 88.dp,
                                    isSelectable = false,
                                )
                                Text(names.getOrElse(pIdx) { "P$pIdx" }, style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            }
                        }
                    }
                    state.trumpSuit?.let { suit ->
                        ActiveSuitBadge(suit)
                    }
                }
            }

            if (state.phase == ThousandPhase.BIDDING) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        TableFilledAction(
                            title = strings.thousandBid100,
                            modifier = Modifier.weight(1f),
                            onClick = { state = engine.confirmBid(state, 100, 0) },
                        )
                        TableOutlinedAction(
                            title = strings.thousandBid110,
                            modifier = Modifier.weight(1f),
                            onClick = { state = engine.confirmBid(state, 110, 0) },
                        )
                        TableOutlinedAction(
                            title = strings.thousandBid120,
                            modifier = Modifier.weight(1f),
                            onClick = { state = engine.confirmBid(state, 120, 0) },
                        )
                    }
                    TableOutlinedAction(
                        title = strings.passAction,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { state = engine.passBid(state) },
                    )
                }
            } else if (state.phase == ThousandPhase.ROUND_OVER) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                ) {
                    TableFilledAction(
                        title = strings.debertzNextRound,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { state = engine.startGame(scores = state.scores) },
                    )
                }
            } else {
                val myHand = state.hands[0]
                val playable = if (state.phase == ThousandPhase.PLAYING && state.currentTurn == 0) {
                    engine.playableCards(state, 0).toSet()
                } else emptySet()
                HandTrayForGame(title = "${strings.yourHandUpper} · +${state.roundPoints[0]}", cardCount = myHand.size) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(myHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                            val isLegal = card in playable
                            PlayingCardView(
                                card = card.copy(isTrump = card.suit == state.trumpSuit),
                                modifier = Modifier.animateItem(),
                                width = if (isCompact) 48.dp else 60.dp,
                                height = if (isCompact) 68.dp else 88.dp,
                                isSelectable = isLegal,
                                onClick = if (isLegal) {
                                    {
                                        SoundManager.playCardSnap()
                                        OnlineGameRoomManager.broadcastAction(
                                            UniversalGameAction(
                                                gameId = CardGameId.THOUSAND.name,
                                                actionType = "PLAY_CARD",
                                                cardId = card.id,
                                            ),
                                        )
                                        state = engine.playCard(state, card)
                                    }
                                } else null,
                            )
                        }
                    }
                }
            }
        }
        if (state.isGameOver) {
            val myScore = state.scores[0]
            val bestScore = state.scores.maxOrNull() ?: 0
            WinnerDialog(
                text = state.message,
                isWin = myScore >= bestScore,
                gameId = CardGameId.THOUSAND,
                opponentCount = 2,
                onPlayAgain = { state = engine.startGame() },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Rummy 500 (Native M3E 1.5.0 playable screen with Bot AI)
// ---------------------------------------------------------------------

@Composable
private fun RummySession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val isUk = strings.navPlay == "Грати"
    val engine = remember { com.example.cardgames.RummyEngine() }
    val onlineStatus by OnlineGameRoomManager.status.collectAsState()
    var state by remember {
        mutableStateOf(engine.startGame(seed = if (onlineStatus.sharedSeed != 0L) onlineStatus.sharedSeed else null))
    }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val humanTurn = state.currentTurn == 0 && !state.isGameOver
    val currentMeldPts = remember(state.hands[0]) { engine.findMeldScore(state.hands[0]) }

    LaunchedEffect(state.currentTurn, state.isGameOver) {
        if (!state.isGameOver && state.currentTurn == 1) {
            delay(620)
            state = engine.botStep(state)
        }
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Rummy 500",
                subtitle = "${state.scores[0]} : ${state.scores[1]} / ${state.targetScore}",
                onBack = onBack,
            )
            OpponentStrip(
                seats = listOf(
                    OpponentSeat(
                        name = names.getOrElse(1) { "Bot" },
                        stat = "${state.scores[1]} pts · ${state.hands[1].size}",
                        isActive = !state.isGameOver && state.currentTurn == 1,
                    ),
                ),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    StatusLine(state.message)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(String.format(strings.deckFmt, state.deck.size), style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            Box(
                                modifier = Modifier
                                    .size(if (isCompact) 48.dp else 60.dp, if (isCompact) 68.dp else 88.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(enabled = humanTurn && !state.hasDrawn) {
                                        SoundManager.playCardDeal()
                                        state = engine.drawFromDeck(state)
                                    },
                            ) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(strings.discardLabel, style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            val topDiscard = state.discard.lastOrNull()
                            if (topDiscard != null) {
                                PlayingCardView(
                                    card = topDiscard,
                                    width = if (isCompact) 48.dp else 60.dp,
                                    height = if (isCompact) 68.dp else 88.dp,
                                    isSelectable = humanTurn && !state.hasDrawn,
                                    onClick = if (humanTurn && !state.hasDrawn) {
                                        {
                                            SoundManager.playCardSnap()
                                            state = engine.drawFromDiscard(state)
                                        }
                                    } else null,
                                )
                            } else {
                                Box(
                                    Modifier
                                        .size(if (isCompact) 48.dp else 60.dp, if (isCompact) 68.dp else 88.dp)
                                        .clip(SlotShape)
                                        .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.35f)),
                                )
                            }
                        }
                    }
                    Surface(shape = PillShape, color = MaterialTheme.colorScheme.secondaryContainer) {
                        Text(
                            text = if (isUk) "Комбінації в руці: $currentMeldPts оч." else "Hand meld value: $currentMeldPts pts",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        )
                    }
                }
            }
            HandTrayForGame(
                title = if (humanTurn && state.hasDrawn) {
                    if (isUk) "ОБЕРИ КАРТУ ДЛЯ СКИДАННЯ" else "TAP A CARD TO DISCARD"
                } else strings.yourHandUpper,
                cardCount = state.hands[0].size,
            ) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = if (isCompact) 6.dp else 12.dp, bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(state.hands[0], key = { it.id }, contentType = { "playingCard" }) { card ->
                        val canDiscard = humanTurn && state.hasDrawn
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = if (isCompact) 48.dp else 60.dp,
                            height = if (isCompact) 68.dp else 88.dp,
                            isSelectable = canDiscard,
                            onClick = if (canDiscard) {
                                {
                                    SoundManager.playCardSnap()
                                    state = engine.discard(state, card)
                                }
                            } else null,
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    TableFilledAction(
                        title = strings.drawAction,
                        enabled = humanTurn && !state.hasDrawn,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            SoundManager.playCardDeal()
                            state = engine.drawFromDeck(state)
                        },
                    )
                    TableOutlinedAction(
                        title = strings.discardLabel,
                        enabled = humanTurn && !state.hasDrawn && state.discard.isNotEmpty(),
                        modifier = Modifier.weight(1f),
                        onClick = {
                            SoundManager.playCardSnap()
                            state = engine.drawFromDiscard(state)
                        },
                    )
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = state.message,
                isWin = state.scores[0] >= state.scores[1],
                gameId = CardGameId.RUMMY,
                opponentCount = 1,
                onPlayAgain = { state = engine.startGame() },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Texas Hold'em (Native M3E 1.5.0 heads-up poker table)
// ---------------------------------------------------------------------

@Composable
private fun TexasHoldemSession(names: List<String>, onBack: () -> Unit) {
    val strings = LocalAppStrings.current
    val isUk = strings.navPlay == "Грати"
    val engine = remember { com.example.cardgames.TexasHoldemEngine() }
    val onlineStatus by OnlineGameRoomManager.status.collectAsState()
    var state by remember {
        mutableStateOf(engine.startHand(seed = if (onlineStatus.sharedSeed != 0L) onlineStatus.sharedSeed else null))
    }
    var handsPlayed by remember { mutableStateOf(1) }
    val isCompact = LocalConfiguration.current.screenHeightDp < 500
    val handEval = remember(state.playerHand, state.community) {
        engine.evaluateHand(state.playerHand + state.community)
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Texas Hold'em",
                subtitle = "${if (isUk) "Банк" else "Pot"}: ${state.pot} · ${state.street.name}",
                onBack = onBack,
            )
            OpponentStrip(
                seats = listOf(
                    OpponentSeat(
                        name = names.getOrElse(1) { "Bot" },
                        stat = "${state.botChips} chips",
                        isActive = false,
                    ),
                ),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SessionTable {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        state.botHand.forEach { card ->
                            PlayingCardView(
                                card = card,
                                width = if (isCompact) 44.dp else 54.dp,
                                height = if (isCompact) 62.dp else 78.dp,
                                isSelectable = false,
                            )
                        }
                    }
                    StatusLine(state.message)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        val communitySlots = 5
                        for (i in 0 until communitySlots) {
                            val card = state.community.getOrNull(i)
                            if (card != null) {
                                PlayingCardView(
                                    card = card,
                                    width = if (isCompact) 44.dp else 54.dp,
                                    height = if (isCompact) 62.dp else 78.dp,
                                    isSelectable = false,
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .size(if (isCompact) 44.dp else 54.dp, if (isCompact) 62.dp else 78.dp)
                                        .clip(SlotShape)
                                        .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.3f)),
                                )
                            }
                        }
                    }
                    Surface(shape = PillShape, color = MaterialTheme.colorScheme.secondaryContainer) {
                        Text(
                            text = if (isUk) "Ваша рука: ${handEval.second}" else "Your hand: ${handEval.second}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        )
                    }
                }
            }
            HandTrayForGame(
                title = "${strings.yourHandUpper} · ${state.chips} chips",
                cardCount = state.playerHand.size,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = if (isCompact) 4.dp else 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                ) {
                    state.playerHand.forEach { card ->
                        PlayingCardView(
                            card = card,
                            width = if (isCompact) 54.dp else 66.dp,
                            height = if (isCompact) 76.dp else 94.dp,
                            isSelectable = false,
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (state.isGameOver) {
                        val outOfChips = state.chips <= 0 || state.botChips <= 0
                        TableFilledAction(
                            title = if (outOfChips) strings.sessionPlayAgain else if (isUk) "Наступна роздача" else "Next hand",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                SoundManager.playCardDeal()
                                handsPlayed += 1
                                state = if (outOfChips) {
                                    engine.startHand()
                                } else {
                                    engine.startHand(chips = state.chips, botChips = state.botChips)
                                }
                            },
                        )
                    } else {
                        TableOutlinedAction(
                            title = if (isUk) "Пас" else "Fold",
                            modifier = Modifier.weight(0.85f),
                            onClick = { state = engine.fold(state) },
                        )
                        TableOutlinedAction(
                            title = if (isUk) "Чек" else "Check",
                            modifier = Modifier.weight(0.9f),
                            onClick = {
                                SoundManager.playCardSnap()
                                state = engine.advance(state, betAmount = 0)
                            },
                        )
                        TableFilledAction(
                            title = if (isUk) "Ставка 20" else "Bet 20",
                            enabled = state.chips >= 20 && state.botChips >= 20,
                            modifier = Modifier.weight(1.25f),
                            onClick = {
                                SoundManager.playCardSnap()
                                state = engine.advance(state, betAmount = 20)
                            },
                        )
                    }
                }
            }
        }
        if (state.isGameOver && (state.chips <= 0 || state.botChips <= 0)) {
            WinnerDialog(
                text = state.message,
                isWin = state.chips > state.botChips,
                gameId = CardGameId.TEXAS_HOLDEM,
                opponentCount = 1,
                roundsPlayed = handsPlayed,
                onPlayAgain = {
                    handsPlayed = 1
                    state = engine.startHand()
                },
                onBack = onBack,
            )
        }
    }
}
