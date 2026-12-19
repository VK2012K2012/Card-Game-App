package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.togetherWith
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexDirection
import androidx.compose.foundation.layout.FlexJustifyContent
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.ui.components.HapticsUtil
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
import com.example.ui.components.ExpressiveBackButton
import com.example.ui.components.PlayingCardView
import com.example.ui.components.TableChoiceChip
import com.example.ui.components.TableFeltBackground
import com.example.ui.components.TableFilledAction
import com.example.ui.components.TableOutlinedAction
import com.example.ui.components.tableAccentTextColor
import com.example.ui.components.tablePrimaryTextColor
import com.example.ui.components.tableSecondaryTextColor
import com.example.ui.theme.ExpressiveCorners

@Composable
fun CardGameSessionScreen(
    gameId: CardGameId,
    playerCount: Int,
    onBack: () -> Unit,
) {
    val names = remember(playerCount) { listOf("You") + (2..playerCount).map { "Player $it" } }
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
            Column(Modifier.fillMaxSize().padding(24.dp)) {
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
                onBack()
            },
            contentDescription = "Leave match",
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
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
            )
        }
    }
}

/** Shared Material 3 Expressive table surface with crisp hairline border and balanced spacing. */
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
        shape = RoundedCornerShape(16.dp),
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

@Composable
private fun WinnerDialog(text: String, onBack: () -> Unit) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text("Match complete", fontWeight = FontWeight.ExtraBold) },
        text = { Text(text) },
        confirmButton = { Button(onClick = onBack) { Text("Back to library") } }
    )
}

// ---------------------------------------------------------------------
// Crazy Eights
// ---------------------------------------------------------------------

@Composable
private fun CrazyEightsSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { CrazyEightsEngine() }
    var state by remember { mutableStateOf(engine.startGame(names)) }
    var suitPickerFor by remember { mutableStateOf<Card?>(null) }
    val player = state.players[state.currentPlayerIndex]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Crazy Eights", "${player.name}'s turn", onBack)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SessionTable {
                    StatusLine(state.message)
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Top card", style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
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
                        Column {
                            Text("Active suit", style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
                            Text(
                                "${state.activeSuit.symbol} ${state.activeSuit.suitName}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
            HandTrayForGame(
                title = "${player.name.uppercase()}'S HAND",
                cardCount = player.hand.size
            ) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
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
                            }
                        )
                    }
                }
                Row(
                    Modifier.fillMaxWidth().padding(top = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TableOutlinedAction(
                        title = "Draw",
                        enabled = !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.drawCard(state) }
                    )
                    TableOutlinedAction(
                        title = "Pass",
                        enabled = !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.pass(state) }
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
                onDismiss = { suitPickerFor = null }
            )
        }

        if (state.isGameOver) {
            WinnerDialog("${state.players[state.winnerIndex!!].name} wins Crazy Eights.", onBack)
        }
    }
}

@Composable
private fun SuitPickerDialog(onPick: (Suit) -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Choose a suit", fontWeight = FontWeight.ExtraBold) },
        text = {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Suit.entries.forEach { suit ->
                    TableChoiceChip(title = suit.symbol, selected = false, onClick = { onPick(suit) })
                }
            }
        },
        confirmButton = {}
    )
}

// ---------------------------------------------------------------------
// War
// ---------------------------------------------------------------------

@Composable
private fun WarSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { WarEngine() }
    var state by remember { mutableStateOf(engine.startGame(names)) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("War", "Round ${state.round}", onBack)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SessionTable {
                    StatusLine(state.message)
                    AnimatedVisibility(
                        visible = state.battleCards.isNotEmpty(),
                        enter = slideInVertically { it / 4 } + scaleIn(initialScale = 0.9f) + fadeIn(),
                        exit = scaleOut(targetScale = 0.9f) + fadeOut(),
                    ) {
                        Column {
                            Text("Last battle", style = MaterialTheme.typography.labelMedium, color = tableSecondaryTextColor())
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(state.battleCards, key = { it.id }) { card ->
                                    PlayingCardView(
                                        card = card,
                                        modifier = Modifier.animateItem(),
                                        width = 48.dp,
                                        height = 70.dp,
                                        isSelectable = false,
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.padding(top = 4.dp))
                state.players.forEach { p ->
                    Row(
                        Modifier.fillMaxWidth().padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(p.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                        Text("${p.cards.size} cards", style = MaterialTheme.typography.bodyMedium, color = tableSecondaryTextColor())
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                TableFilledAction(
                    title = "Reveal battle",
                    enabled = !state.isGameOver,
                    onClick = { state = engine.playBattle(state) }
                )
            }
        }

        if (state.isGameOver) {
            WinnerDialog("${state.players[state.winnerIndex!!].name} wins the war.", onBack)
        }
    }
}

// ---------------------------------------------------------------------
// Go Fish
// ---------------------------------------------------------------------

@Composable
private fun GoFishSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { GoFishEngine() }
    var state by remember { mutableStateOf(engine.startGame(names)) }
    var selectedRank by remember { mutableStateOf<Rank?>(null) }
    var selectedTarget by remember { mutableStateOf<Int?>(null) }
    val currentPlayer = state.players[state.currentPlayerIndex]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Go Fish", "${currentPlayer.name}'s turn", onBack)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SessionTable {
                    StatusLine(state.message)
                    state.players.forEachIndexed { index, p ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(p.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                            Text(
                                "${p.hand.size} cards · ${p.books} books",
                                style = MaterialTheme.typography.bodyMedium,
                                color = tableSecondaryTextColor()
                            )
                        }
                    }
                }
                Spacer(Modifier.padding(top = 8.dp))
                Text("Choose a rank you hold", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlexBox(
                    modifier = Modifier.padding(top = 6.dp),
                    config = {
                        direction(FlexDirection.Row)
                        wrap(FlexWrap.Wrap)
                        justifyContent(FlexJustifyContent.Center)
                        gap(8.dp)
                    }
                ) {
                    currentPlayer.hand.map { it.rank }.distinct().forEach { rank ->
                        TableChoiceChip(title = rank.label, selected = selectedRank == rank, onClick = { selectedRank = rank })
                    }
                }
                Spacer(Modifier.padding(top = 8.dp))
                Text("Choose a player to ask", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlexBox(
                    modifier = Modifier.padding(top = 6.dp),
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
                            onClick = { selectedTarget = index }
                        )
                    }
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                TableFilledAction(
                    title = "Ask",
                    enabled = selectedRank != null && selectedTarget != null && !state.isGameOver,
                    onClick = {
                        state = engine.ask(state, selectedTarget!!, selectedRank!!)
                        selectedRank = null
                        selectedTarget = null
                    }
                )
            }
        }

        if (state.isGameOver) {
            val text = if (state.winnerIndices.size > 1) {
                "Tie between ${state.winnerIndices.joinToString { state.players[it].name }}."
            } else {
                "${state.players[state.winnerIndex!!].name} wins with ${state.players[state.winnerIndex!!].books} books."
            }
            WinnerDialog(text, onBack)
        }
    }
}

// ---------------------------------------------------------------------
// Blackjack
// ---------------------------------------------------------------------

@Composable
private fun BlackjackSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { BlackjackEngine() }
    var state by remember { mutableStateOf(engine.startGame(names)) }
    val player = state.players[state.currentPlayerIndex.coerceIn(0, state.players.lastIndex)]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Blackjack", if (state.dealerTurn) "Dealer's turn" else "${player.name}'s turn", onBack)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SessionTable {
                    Text("Dealer", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(state.dealerHand, key = { it.id }) { card ->
                            PlayingCardView(card = card, width = 56.dp, height = 82.dp, isSelectable = false)
                        }
                    }
                    Spacer(Modifier.padding(top = 4.dp))
                    Text(
                        "${player.name} · ${GameDeck.handValue(player.hand)}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(player.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                            PlayingCardView(card = card, width = 56.dp, height = 82.dp, isSelectable = false)
                        }
                    }
                    StatusLine(state.message)
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding()) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    TableOutlinedAction(
                        title = "Hit",
                        enabled = !state.dealerTurn && !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.hit(state) }
                    )
                    TableOutlinedAction(
                        title = "Stand",
                        enabled = !state.dealerTurn && !state.isGameOver,
                        modifier = Modifier.weight(1f),
                        onClick = { state = engine.stand(state) }
                    )
                }
                Spacer(Modifier.padding(top = 10.dp))
                TableFilledAction(
                    title = "Dealer plays",
                    enabled = state.dealerTurn && !state.isGameOver,
                    onClick = { state = engine.playDealer(state) }
                )
            }
        }

        if (state.isGameOver) {
            WinnerDialog(state.players.joinToString { "${it.name}: ${it.status.label()}" }, onBack)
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
// Shared hand tray
// ---------------------------------------------------------------------

@Composable
private fun HandTrayForGame(
    title: String,
    cardCount: Int,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = ExpressiveCorners.ExtraExtraLarge,
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 3.dp
    ) {
        Column(
            modifier = Modifier
                .padding(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 12.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Text("$cardCount cards", style = MaterialTheme.typography.labelMedium, color = tableAccentTextColor(), fontWeight = FontWeight.ExtraBold)
            }
            content()
        }
    }
}

// ---------------------------------------------------------------------
// Hearts
// ---------------------------------------------------------------------

@Composable
private fun HeartsSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { HeartsEngine() }
    var state by remember { mutableStateOf(engine.startGame(names)) }
    val player = state.players[state.currentPlayerIndex]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Hearts", "${player.name}'s turn", onBack)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SessionTable {
                    StatusLine(state.message)
                    if (state.currentTrick.isNotEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            state.currentTrick.forEach { play ->
                                PlayingCardView(
                                    card = play.card,
                                    width = 58.dp,
                                    height = 84.dp,
                                    isSelectable = false,
                                )
                            }
                        }
                    }
                    Text(
                        text = state.players.joinToString("  ·  ") { "${it.name}: ${it.score} pts" },
                        style = MaterialTheme.typography.labelMedium,
                        color = tableSecondaryTextColor(),
                    )
                }
                Spacer(Modifier.weight(1f))
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(player.hand, key = { it.id }) { card ->
                        val legal = engine.isLegalMove(state, card)
                        PlayingCardView(
                            card = card,
                            width = 62.dp,
                            height = 90.dp,
                            isSelectable = legal,
                            onClick = { if (legal) state = engine.playCard(state, card) },
                        )
                    }
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = "${state.winnerName} wins with the fewest points!\n" +
                    state.players.joinToString("\n") { "${it.name}: ${it.score} pts" },
                onBack = onBack,
            )
        }
    }
}

// ---------------------------------------------------------------------
// Spades
// ---------------------------------------------------------------------

@Composable
private fun SpadesSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { SpadesEngine() }
    var state by remember { mutableStateOf(engine.startGame(names)) }
    val player = state.players[state.currentPlayerIndex]

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            SessionHeader("Spades", "${player.name}'s turn", onBack)
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SessionTable {
                    StatusLine(state.message)
                    if (state.currentTrick.isNotEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            state.currentTrick.forEach { play ->
                                PlayingCardView(
                                    card = play.card,
                                    width = 58.dp,
                                    height = 84.dp,
                                    isSelectable = false,
                                )
                            }
                        }
                    }
                    Text(
                        text = state.players.joinToString("  ·  ") { "${it.name}: ${it.tricksWon} tricks" },
                        style = MaterialTheme.typography.labelMedium,
                        color = tableSecondaryTextColor(),
                    )
                }
                Spacer(Modifier.weight(1f))
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(player.hand, key = { it.id }) { card ->
                        val legal = engine.isLegalMove(state, card)
                        PlayingCardView(
                            card = card,
                            width = 62.dp,
                            height = 90.dp,
                            isSelectable = legal,
                            onClick = { if (legal) state = engine.playCard(state, card) },
                        )
                    }
                }
            }
        }
        if (state.isGameOver) {
            WinnerDialog(
                text = "${state.winnerName} wins the match!\n" +
                    state.players.joinToString("\n") { "${it.name}: ${it.tricksWon} tricks" },
                onBack = onBack,
            )
        }
    }
}

@Composable
private fun SolitaireSession(onBack: () -> Unit) {
    val engine = remember { SolitaireEngine() }
    var state by remember { mutableStateOf(engine.startGame(drawCount = 1)) }
    var selectedColumn by remember { mutableStateOf<Int?>(null) }

    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SessionHeader(
                title = "Solitaire",
                subtitle = "Moves: ${state.moves} · Foundations: ${state.foundationCardCount}/52",
                onBack = onBack,
            )
            SessionTable(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.bodySmall,
                    color = tableSecondaryTextColor(),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TableFilledAction(
                        title = "Stock (${state.stock.size})",
                        onClick = {
                            selectedColumn = null
                            state = engine.drawFromStock(state)
                        },
                        enabled = !state.isGameOver,
                    )
                    TableOutlinedAction(
                        title = "Undo",
                        onClick = {
                            selectedColumn = null
                            state = engine.undo(state)
                        },
                        enabled = state.canUndo,
                    )
                    TableOutlinedAction(
                        title = "New",
                        onClick = {
                            selectedColumn = null
                            state = engine.startGame(drawCount = 1)
                        },
                    )
                }
                val wasteTop = state.waste.lastOrNull()
                if (wasteTop != null) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        PlayingCardView(
                            card = wasteTop,
                            width = 56.dp,
                            height = 82.dp,
                            isSelectable = true,
                            onClick = {
                                val next = engine.moveWasteToFoundation(state)
                                if (next != state) {
                                    state = next
                                } else {
                                    // Try auto-place onto first legal tableau column
                                    val targetCol = state.tableau.indexOfFirst { col ->
                                        engine.canPlaceOnTableau(col, wasteTop)
                                    }
                                    if (targetCol >= 0) {
                                        state = engine.moveWasteToTableau(state, targetCol)
                                    }
                                }
                            },
                        )
                        Text(
                            text = "Tap waste card to auto-move",
                            style = MaterialTheme.typography.labelMedium,
                            color = tableSecondaryTextColor(),
                        )
                    }
                }
            }
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(state.tableau.indices.toList()) { colIndex ->
                    val column = state.tableau[colIndex]
                    val topCard = column.lastOrNull()
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "C${colIndex + 1} (${column.size})",
                            style = MaterialTheme.typography.labelSmall,
                            color = tableSecondaryTextColor(),
                        )
                        if (topCard != null) {
                            PlayingCardView(
                                card = topCard,
                                width = 54.dp,
                                height = 80.dp,
                                isSelectable = true,
                                isSelected = selectedColumn == colIndex,
                                onClick = {
                                    val fromCol = selectedColumn
                                    if (fromCol == null) {
                                        val movedFoundation = engine.moveTableauToFoundation(state, colIndex)
                                        if (movedFoundation != state) {
                                            state = movedFoundation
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
                                },
                            )
                        } else {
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
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.35f),
                                modifier = Modifier.widthIn(min = 54.dp).padding(vertical = 24.dp),
                            ) {
                                Text(
                                    text = "K",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = tableSecondaryTextColor(),
                                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LastCardSession(names: List<String>, onBack: () -> Unit) {
    val engine = remember { LastCardEngine() }
    var state by remember(names) { mutableStateOf(engine.startGame(names)) }
    var pendingWildCard by remember { mutableStateOf<Card?>(null) }

    pendingWildCard?.let { wildCard ->
        AlertDialog(
            onDismissRequest = { pendingWildCard = null },
            title = { Text("Choose suit for 8", fontWeight = FontWeight.ExtraBold) },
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
                            selected = state.activeSuit == suit,
                            onClick = {
                                state = engine.playCard(state, wildCard, declaredSuit = suit)
                                pendingWildCard = null
                            },
                        )
                    }
                }
            },
            confirmButton = {},
        )
    }

    TableFeltBackground(Modifier.fillMaxSize()) {
        val current = state.players[state.currentPlayerIndex]
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SessionHeader(
                title = "Last Card",
                subtitle = if (state.pendingDrawPenalty > 0) "Draw +${state.pendingDrawPenalty} penalty" else "Active: ${state.activeSuit.symbol} ${state.activeSuit.suitName}",
                onBack = onBack,
            )
            SessionTable(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.bodySmall,
                    color = tableSecondaryTextColor(),
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    PlayingCardView(card = state.topCard, width = 62.dp, height = 90.dp, isSelectable = false)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "${current.name}'s turn (${current.hand.size} cards)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = tablePrimaryTextColor(),
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TableFilledAction(
                                title = if (state.pendingDrawPenalty > 0) "Draw ${state.pendingDrawPenalty}" else "Draw",
                                onClick = { state = engine.draw(state) },
                                enabled = !state.isGameOver,
                            )
                            TableOutlinedAction(
                                title = "New",
                                onClick = { state = engine.startGame(names) },
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            LazyRow(
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(current.hand, key = { it.id }, contentType = { "playingCard" }) { card ->
                    val playable = engine.canPlay(state, card)
                    PlayingCardView(
                        card = card,
                        width = 58.dp,
                        height = 86.dp,
                        isSelectable = playable,
                        onClick = {
                            if (card.rank == Rank.EIGHT) {
                                pendingWildCard = card
                            } else {
                                state = engine.playCard(state, card)
                            }
                        },
                    )
                }
            }
        }
    }
}
