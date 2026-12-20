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
import com.example.cardgames.SolitaireEngine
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
    onBack: () -> Unit,
) {
    val sStrings = LocalAppStrings.current
    val names = remember(playerCount, sStrings) { listOf(sStrings.sessionYou) + (2..playerCount).map { "${sStrings.sessionBotPrefix} ${it - 1}" } }
    LaunchedEffect(gameId) { SoundManager.playCardDeal() }
    when (gameId) {
        CardGameId.CRAZY_EIGHTS -> CrazyEightsSession(names, onBack)
        CardGameId.WAR -> WarSession(names, onBack)
        CardGameId.GO_FISH -> GoFishSession(names, onBack)
        CardGameId.BLACKJACK -> BlackjackSession(names, onBack)
        CardGameId.HEARTS -> HeartsSession(names, onBack)
        CardGameId.SPADES -> SpadesSession(names, onBack)
        CardGameId.SOLITAIRE -> SolitaireSession(onBack)
        CardGameId.LAST_CARD -> LastCardSession(names, onBack)
        else -> TableFeltBackground(Modifier.fillMaxSize()) {
            Column(Modifier.fillMaxSize().statusBarsPadding().padding(24.dp)) {
                ExpressiveBackButton(onClick = onBack, contentDescription = "Back")
            }
        }
    }
}

/** Shared Material 3 Expressive top bar for all card game tables. */
@Composable
private fun SessionHeader(title: String, subtitle: String, onBack: () -> Unit) {
    val hapticContext = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ExpressiveBackButton(
            onClick = {
                HapticsUtil.click(hapticContext)
                SoundManager.playTap()
                onBack()
            },
            contentDescription = LocalAppStrings.current.sessionLeaveMatch,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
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
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
                )
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.titleLarge,
                color = tablePrimaryTextColor(),
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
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
private fun WinnerDialog(text: String, onPlayAgain: (() -> Unit)? = null, onBack: () -> Unit) {
    val wStrings = LocalAppStrings.current
    LaunchedEffect(text) {
        val won = text.contains("win", ignoreCase = true) || text.contains("you", ignoreCase = true) || text.contains("won", ignoreCase = true)
        if (won) SoundManager.playWin() else SoundManager.playLose()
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
                Text("Active suit", style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                Text(suit.suitName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold, color = tint)
            }
        }
    }
}

// ---------------------------------------------------------------------
// Crazy Eights
// ---------------------------------------------------------------------

@Composable
private fun CrazyEightsSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { CrazyEightsEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var suitPickerFor by remember { mutableStateOf<Card?>(null) }
    val player = state.players[state.currentPlayerIndex]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Crazy Eights", "${player.name}'s turn", onBack)
            if (state.players.size > 1) {
                OpponentStrip(
                    seats = state.players.mapIndexed { idx, p ->
                        OpponentSeat(p.name, "${p.hand.size} cards", idx == state.currentPlayerIndex)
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
                    StatusLine(state.message)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Deck (${state.drawPile.size})", style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            Box(
                                modifier = Modifier
                                    .size(width = 58.dp, height = 86.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = !state.isGameOver) { state = engine.drawCard(state) },
                            ) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Discard", style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            AnimatedContent(
                                targetState = state.topCard,
                                transitionSpec = {
                                    (slideInVertically { it / 3 } + scaleIn(initialScale = 0.86f) + fadeIn())
                                        .togetherWith(scaleOut(targetScale = 0.9f) + fadeOut())
                                },
                                label = "crazyEightsTopCard",
                            ) { topCard ->
                                PlayingCardView(card = topCard, width = 68.dp, height = 100.dp, isSelectable = false)
                            }
                        }
                        ActiveSuitBadge(state.activeSuit)
                    }
                }
            }
            HandTrayForGame(title = "${player.name.uppercase()}'S HAND", cardCount = player.hand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(player.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = 60.dp,
                            height = 88.dp,
                            isSelectable = engine.canPlay(state, card),
                            onClick = {
                                if (card.rank == Rank.EIGHT) suitPickerFor = card
                                else state = engine.playCard(state, card)
                            },
                        )
                    }
                }
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    TableOutlinedAction(
                        title = "Draw",
                        enabled = !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.drawCard(state) },
                    )
                    TableOutlinedAction(
                        title = "Pass",
                        enabled = !state.isGameOver,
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
            WinnerDialog(
                text = "${state.players[state.winnerIndex!!].name} wins Crazy Eights.",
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
    val engine = remember { WarEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("War", "Round ${state.round}", onBack)
            OpponentStrip(
                seats = state.players.map { p ->
                    OpponentSeat(p.name, "${p.cards.size} cards", false)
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
                    StatusLine(state.message)
                    AnimatedVisibility(
                        visible = state.battleCards.isNotEmpty(),
                        enter = slideInVertically { it / 4 } + scaleIn(initialScale = 0.9f) + fadeIn(),
                        exit = scaleOut(targetScale = 0.9f) + fadeOut(),
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text("Battlefield", style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
                            LazyRow(
                                modifier = Modifier.clipToBounds(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                items(state.battleCards, key = { it.id }, contentType = { "playingCard" }) { card ->
                                    PlayingCardView(
                                        card = card,
                                        modifier = Modifier.animateItem(),
                                        width = 58.dp,
                                        height = 84.dp,
                                        isSelectable = false,
                                    )
                                }
                            }
                        }
                    }
                    if (state.battleCards.isEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box(Modifier.size(58.dp, 84.dp).clip(RoundedCornerShape(14.dp))) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                            Box(Modifier.size(58.dp, 84.dp).clip(RoundedCornerShape(14.dp))) {
                                CardBackGraphic(Modifier.fillMaxSize())
                            }
                        }
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                TableFilledAction(
                    title = "Reveal battle",
                    enabled = !state.isGameOver,
                    onClick = { state = engine.playBattle(state) },
                )
            }
        }

        if (state.isGameOver) {
            WinnerDialog(
                text = "${state.players[state.winnerIndex!!].name} wins the war.",
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Go Fish
// ---------------------------------------------------------------------

@Composable
private fun GoFishSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { GoFishEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var selectedRank by remember { mutableStateOf<Rank?>(null) }
    var selectedTarget by remember { mutableStateOf<Int?>(null) }
    val currentPlayer = state.players[state.currentPlayerIndex]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Go Fish", "${currentPlayer.name}'s turn · Pond ${state.drawPile.size}", onBack)
            OpponentStrip(
                seats = state.players.mapIndexed { idx, p ->
                    OpponentSeat(p.name, "${p.hand.size}c · ${p.books} books", idx == state.currentPlayerIndex)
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
                    StatusLine(state.message)
                    Text("1. Pick a rank you hold", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    FlexBox(
                        config = {
                            direction(FlexDirection.Row)
                            wrap(FlexWrap.Wrap)
                            justifyContent(FlexJustifyContent.Center)
                            gap(8.dp)
                        }
                    ) {
                        currentPlayer.hand.map { it.rank }.distinct().sortedBy { it.value }.forEach { rank ->
                            TableChoiceChip(
                                title = rank.label,
                                selected = selectedRank == rank,
                                onClick = { selectedRank = rank },
                            )
                        }
                    }
                    Text("2. Pick a player to ask", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    FlexBox(
                        config = {
                            direction(FlexDirection.Row)
                            wrap(FlexWrap.Wrap)
                            justifyContent(FlexJustifyContent.Center)
                            gap(8.dp)
                        }
                    ) {
                        state.players.indices.filter { it != state.currentPlayerIndex }.forEach { index ->
                            TableChoiceChip(
                                title = state.players[index].name,
                                selected = selectedTarget == index,
                                onClick = { selectedTarget = index },
                            )
                        }
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                TableFilledAction(
                    title = if (selectedRank != null && selectedTarget != null) {
                        "Ask ${state.players[selectedTarget!!].name} for ${selectedRank!!.label}s"
                    } else {
                        "Select rank and player"
                    },
                    enabled = selectedRank != null && selectedTarget != null && !state.isGameOver,
                    onClick = {
                        state = engine.ask(state, selectedTarget!!, selectedRank!!)
                        selectedRank = null
                        selectedTarget = null
                    },
                )
            }
        }

        if (state.isGameOver) {
            val text = if (state.winnerIndices.size > 1) {
                "Tie between ${state.winnerIndices.joinToString { state.players[it].name }}."
            } else {
                "${state.players[state.winnerIndex!!].name} wins with ${state.players[state.winnerIndex!!].books} books."
            }
            WinnerDialog(
                text = text,
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Blackjack
// ---------------------------------------------------------------------

@Composable
private fun BlackjackSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { BlackjackEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    val player = state.players[state.currentPlayerIndex.coerceIn(0, state.players.lastIndex)]
    val visibleDealerCards = state.dealerHand.filter { it.isFaceUp }
    val dealerScoreLabel = if (state.dealerTurn || state.isGameOver) {
        "${GameDeck.handValue(state.dealerHand)}"
    } else {
        "${GameDeck.handValue(visibleDealerCards)}+"
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Blackjack", if (state.dealerTurn) "Dealer's turn" else "${player.name}'s turn", onBack)
            if (state.players.size > 1) {
                OpponentStrip(
                    seats = state.players.mapIndexed { idx, p ->
                        OpponentSeat(
                            p.name,
                            "${GameDeck.handValue(p.hand)} · ${p.status.label()}",
                            !state.dealerTurn && idx == state.currentPlayerIndex,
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
                            text = "DEALER · $dealerScoreLabel",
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
                            PlayingCardView(card = card, width = 60.dp, height = 88.dp, isSelectable = false)
                        }
                    }
                    StatusLine(state.message)
                }
            }
            HandTrayForGame(
                title = "${player.name.uppercase()} · ${GameDeck.handValue(player.hand)}",
                cardCount = player.hand.size,
            ) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(player.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = 62.dp,
                            height = 90.dp,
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
                            title = "Dealer plays",
                            enabled = !state.isGameOver,
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { state = engine.playDealer(state) },
                        )
                    } else {
                        TableFilledAction(
                            title = "Hit",
                            enabled = !state.isGameOver,
                            modifier = Modifier.weight(1f),
                            onClick = { state = engine.hit(state) },
                        )
                        TableOutlinedAction(
                            title = "Stand",
                            enabled = !state.isGameOver,
                            modifier = Modifier.weight(1f),
                            onClick = { state = engine.stand(state) },
                        )
                    }
                }
            }
        }

        if (state.isGameOver) {
            WinnerDialog(
                text = state.players.joinToString("\n") { "${it.name}: ${it.status.label()} (${GameDeck.handValue(it.hand)})" },
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

private fun BlackjackStatus.label(): String = when (this) {
    BlackjackStatus.WIN -> "Win"
    BlackjackStatus.LOSE -> "Lose"
    BlackjackStatus.PUSH -> "Push"
    BlackjackStatus.BUST -> "Bust"
    BlackjackStatus.STAND -> "Stand"
    BlackjackStatus.ACTIVE -> "Active"
}

// ---------------------------------------------------------------------
// Hearts (with bot auto-play)
// ---------------------------------------------------------------------

@Composable
private fun HeartsSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { HeartsEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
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
                subtitle = if (humanTurn) "Your turn" else "${state.players[state.currentPlayerIndex].name} thinking…",
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.drop(1).mapIndexed { i, p ->
                    OpponentSeat(p.name, "${p.score} pts · ${p.hand.size}c", state.currentPlayerIndex == i + 1)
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
                    StatusLine(state.message)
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
                                        width = 58.dp,
                                        height = 84.dp,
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
                        text = "Your score: ${state.players[0].score} pts",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = tableSecondaryTextColor(),
                    )
                }
            }
            HandTrayForGame(title = "YOUR HAND", cardCount = humanHand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val legal = humanTurn && engine.isLegalMove(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = 62.dp,
                            height = 90.dp,
                            isSelectable = legal,
                            onClick = if (legal) {
                                { state = engine.playCard(state, card) }
                            } else null,
                        )
                    }
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = "${state.winnerName} wins with the fewest points!\n" +
                    state.players.joinToString("\n") { "${it.name}: ${it.score} pts" },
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
    val engine = remember { SpadesEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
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
                subtitle = if (humanTurn) "Your turn" else "${state.players[state.currentPlayerIndex].name} thinking…",
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.drop(1).mapIndexed { i, p ->
                    OpponentSeat(p.name, "${p.tricksWon} tricks · ${p.hand.size}c", state.currentPlayerIndex == i + 1)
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
                    StatusLine(state.message)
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
                                        width = 58.dp,
                                        height = 84.dp,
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
                        text = "Your tricks: ${state.players[0].tricksWon}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = tableSecondaryTextColor(),
                    )
                }
            }
            HandTrayForGame(title = "YOUR HAND", cardCount = humanHand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(humanHand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val legal = humanTurn && engine.isLegalMove(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = 62.dp,
                            height = 90.dp,
                            isSelectable = legal,
                            onClick = if (legal) {
                                { state = engine.playCard(state, card) }
                            } else null,
                        )
                    }
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = "${state.winnerName} wins the match!\n" +
                    state.players.joinToString("\n") { "${it.name}: ${it.tricksWon} tricks" },
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Solitaire (Klondike portrait table with Stock/Waste, 4 Foundations, 7 Stacked Columns)
// ---------------------------------------------------------------------

@Composable
private fun SolitaireSession(onBack: () -> Unit) {
    val engine = remember { SolitaireEngine() }
    var state by remember { mutableStateOf(engine.startGame(drawCount = 1)) }
    var selectedColumn by remember { mutableStateOf<Int?>(null) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SessionHeader(
                title = "Solitaire",
                subtitle = "Moves ${state.moves} · ${state.foundationCardCount}/52",
                onBack = onBack,
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Top row: Stock + Waste on left, 4 Foundations on right
                SessionTable(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            // Stock pile
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(width = 48.dp, height = 70.dp)
                                        .clip(SlotShape)
                                        .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.5f))
                                        .clickable(enabled = !state.isGameOver) {
                                            selectedColumn = null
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
                                if (wasteTop != null) {
                                    PlayingCardView(
                                        card = wasteTop,
                                        width = 48.dp,
                                        height = 70.dp,
                                        isSelectable = true,
                                        onClick = {
                                            selectedColumn = null
                                            val toFoundation = engine.moveWasteToFoundation(state)
                                            if (toFoundation != state) {
                                                state = toFoundation
                                            } else {
                                                val targetCol = state.tableau.indexOfFirst { col ->
                                                    engine.canPlaceOnTableau(col, wasteTop)
                                                }
                                                if (targetCol >= 0) {
                                                    state = engine.moveWasteToTableau(state, targetCol)
                                                }
                                            }
                                        },
                                    )
                                } else {
                                    Box(
                                        Modifier
                                            .size(48.dp, 70.dp)
                                            .clip(SlotShape)
                                            .background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.28f)),
                                    )
                                }
                                Text("Waste", style = MaterialTheme.typography.labelSmall, color = tableSecondaryTextColor())
                            }
                        }

                        // 4 Foundation piles
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Suit.entries.forEach { suit ->
                                val topFoundation = state.foundations[suit]?.lastOrNull()
                                if (topFoundation != null) {
                                    PlayingCardView(
                                        card = topFoundation,
                                        width = 42.dp,
                                        height = 64.dp,
                                        isSelectable = false,
                                    )
                                } else {
                                    Surface(
                                        shape = SlotShape,
                                        color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.35f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                                        modifier = Modifier.size(42.dp, 64.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = suit.symbol,
                                                fontSize = 16.sp,
                                                color = if (suit.isRed) MaterialTheme.colorScheme.error.copy(alpha = 0.65f) else tableSecondaryTextColor(),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                    StatusLine(state.message)
                }

                // 7 Stacked Tableau Columns
                LazyRow(
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    items(state.tableau.indices.toList(), key = { it }, contentType = { "tableauCol" }) { colIndex ->
                        val column = state.tableau[colIndex]
                        Column(
                            modifier = Modifier.width(54.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Text(
                                text = "${colIndex + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = tableSecondaryTextColor(),
                            )
                            if (column.isEmpty()) {
                                Surface(
                                    onClick = {
                                        val fromCol = selectedColumn
                                        if (fromCol != null) {
                                            val source = state.tableau[fromCol]
                                            val startIdx = source.indexOfFirst { it.isFaceUp }
                                            if (startIdx >= 0) {
                                                state = engine.moveTableauStack(state, fromCol, startIdx, colIndex)
                                            }
                                            selectedColumn = null
                                        } else {
                                            state = engine.moveWasteToTableau(state, colIndex)
                                        }
                                    },
                                    shape = SlotShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.35f),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
                                    modifier = Modifier.size(50.dp, 72.dp),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("K", style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
                                    }
                                }
                            } else {
                                val stackHeight = (column.size - 1) * 20 + 76
                                Box(
                                    modifier = Modifier
                                        .width(52.dp)
                                        .height(stackHeight.dp),
                                ) {
                                    column.forEachIndexed { rowIdx, card ->
                                        val isTop = rowIdx == column.lastIndex
                                        PlayingCardView(
                                            card = card,
                                            width = 50.dp,
                                            height = 74.dp,
                                            isSelected = isTop && selectedColumn == colIndex,
                                            isSelectable = isTop && card.isFaceUp,
                                            modifier = Modifier.padding(top = (rowIdx * 20).dp),
                                            onClick = if (isTop) {
                                                {
                                                    val fromCol = selectedColumn
                                                    if (fromCol == null) {
                                                        val toFoundation = engine.moveTableauToFoundation(state, colIndex)
                                                        if (toFoundation != state) {
                                                            state = toFoundation
                                                        } else {
                                                            selectedColumn = colIndex
                                                        }
                                                    } else if (fromCol == colIndex) {
                                                        selectedColumn = null
                                                    } else {
                                                        val source = state.tableau[fromCol]
                                                        val startIdx = source.indexOfFirst { it.isFaceUp }
                                                        if (startIdx >= 0) {
                                                            state = engine.moveTableauStack(state, fromCol, startIdx, colIndex)
                                                        }
                                                        selectedColumn = null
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
            }

            // Bottom action bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                TableOutlinedAction(
                    title = "Undo",
                    enabled = state.canUndo,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedColumn = null
                        state = engine.undo(state)
                    },
                )
                TableFilledAction(
                    title = "New deal",
                    enabled = true,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedColumn = null
                        state = engine.startGame(drawCount = 1)
                    },
                )
            }
        }

        if (state.isGameOver) {
            WinnerDialog(
                text = "You cleared all 4 foundations in ${state.moves} moves!",
                onPlayAgain = {
                    selectedColumn = null
                    state = engine.startGame(drawCount = 1)
                },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Last Card
// ---------------------------------------------------------------------

@Composable
private fun LastCardSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { LastCardEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var pendingWildCard by remember { mutableStateOf<Card?>(null) }

    pendingWildCard?.let { wildCard ->
        SuitPickerDialog(
            title = "Choose suit for 8",
            selectedSuit = state.activeSuit,
            onPick = { suit ->
                state = engine.playCard(state, wildCard, declaredSuit = suit)
                pendingWildCard = null
            },
            onDismiss = { pendingWildCard = null },
        )
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        val current = state.players[state.currentPlayerIndex]
        Column(Modifier.fillMaxSize()) {
            SessionHeader(
                title = "Last Card",
                subtitle = if (state.pendingDrawPenalty > 0) "Draw +${state.pendingDrawPenalty} penalty" else "${current.name}'s turn",
                onBack = onBack,
            )
            OpponentStrip(
                seats = state.players.mapIndexed { idx, p ->
                    OpponentSeat(p.name, "${p.hand.size} cards", idx == state.currentPlayerIndex)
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
                    StatusLine(state.message)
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
                            PlayingCardView(card = top, width = 68.dp, height = 100.dp, isSelectable = false)
                        }
                        ActiveSuitBadge(state.activeSuit)
                    }
                }
            }
            HandTrayForGame(title = "${current.name.uppercase()}'S HAND", cardCount = current.hand.size) {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(current.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                        val playable = engine.canPlay(state, card)
                        PlayingCardView(
                            card = card,
                            modifier = Modifier.animateItem(),
                            width = 60.dp,
                            height = 88.dp,
                            isSelectable = playable,
                            onClick = {
                                if (card.rank == Rank.EIGHT) pendingWildCard = card
                                else state = engine.playCard(state, card)
                            },
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    TableFilledAction(
                        title = if (state.pendingDrawPenalty > 0) "Draw ${state.pendingDrawPenalty}" else "Draw",
                        enabled = !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.draw(state) },
                    )
                    TableOutlinedAction(
                        title = "New",
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.startGame(names) },
                    )
                }
            }
        }
        if (state.isGameOver) {
            val winner = state.players.minByOrNull { it.hand.size }?.name ?: "Player"
            WinnerDialog(
                text = "$winner wins Last Card!",
                onPlayAgain = { state = engine.startGame(names) },
                onBack = onBack,
            )
        }
    }
}
