package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.animation.CapturedAnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexDirection
import androidx.compose.foundation.layout.FlexJustifyContent
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.shape.GenericShape
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardDoubleArrowDown
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.TableRestaurant
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.durak.game.DurakGameState
import com.example.durak.game.GamePhase
import com.example.durak.model.Card as GameCard
import com.example.durak.model.GameMode
import com.example.durak.model.Rank
import com.example.durak.model.TablePair
import com.example.ui.components.BotAvatarBadge
import com.example.ui.components.ExpressiveBackButton
import com.example.ui.components.HapticsUtil
import com.example.ui.components.PlayingCardView
import com.example.ui.components.TableFeltBackground
import com.example.ui.theme.ExpressiveCorners
import com.example.ui.theme.TrumpGold
import com.example.ui.i18n.LocalAppStrings

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DurakGameScreen(
    gameState: DurakGameState,
    selectedCard: GameCard?,
    onSelectCard: (GameCard) -> Unit,
    onPlayAttack: (GameCard) -> Unit,
    onPlayDefend: (GameCard, Int) -> Unit,
    onTransferCard: (GameCard) -> Unit,
    onFinishRound: () -> Unit,
    onPassThrowIn: () -> Unit,
    onTakeTable: () -> Unit,
    onExitGame: () -> Unit
) {
    val humanIndex = gameState.players.indexOfFirst { it.isHuman }.let { if (it >= 0) it else 0 }
    val human = gameState.players.getOrNull(humanIndex)
    val isHumanTurn = gameState.currentTurnPlayerIndex == humanIndex
    val isHumanDefender = gameState.defenderIndex == humanIndex
    val isHumanAttacker = gameState.attackerIndex == humanIndex
    TableFeltBackground(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            MatchHeader(gameState, onExitGame)
            OpponentRail(gameState)
            GameTable(
                gameState = gameState,
                modifier = Modifier.weight(1f)
            )
            ExplicitMatchActions(
                gameState = gameState,
                selectedCard = selectedCard,
                isHumanTurn = isHumanTurn,
                isHumanAttacker = isHumanAttacker,
                isHumanDefender = isHumanDefender,
                onPlayAttack = onPlayAttack,
                onPlayDefend = onPlayDefend,
                onTransferCard = onTransferCard,
                onFinishRound = onFinishRound,
                onPassThrowIn = onPassThrowIn,
                onTakeTable = onTakeTable
            )
            HandTray(
                gameState = gameState,
                hand = human?.hand.orEmpty(),
                selectedCard = selectedCard,
                isHumanTurn = isHumanTurn,
                isHumanDefender = isHumanDefender,
                onSelectCard = onSelectCard
            )
        }
        if (gameState.isGameOver) MatchResultDialog(gameState, onExitGame)
    }
}

@Composable
private fun MatchHeader(gameState: DurakGameState, onExitGame: () -> Unit) {
    val primaryText = tablePrimaryTextColor()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ExpressiveBackButton(
            onClick = onExitGame,
            contentDescription = "Leave match",
            size = 48.dp,
            tint = primaryText,
        )

        val headerStrings = LocalAppStrings.current
        Text(
            text = String.format(headerStrings.roundFmt, gameState.roundCount),
            style = MaterialTheme.typography.titleLarge,
            color = primaryText,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f),
        )

        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.94f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
        ) {
            Text(
                text = if (gameState.gameMode == GameMode.NO_TRUMP) "${headerStrings.noTrump} · ${gameState.deck.size}" else "${gameState.trumpSuit.symbol} · ${gameState.deck.size}",
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
        }
    }
}

@Composable
private fun OpponentRail(gameState: DurakGameState) {
    val bots = gameState.players.filterNot { it.isHuman }
    if (bots.isEmpty()) return

    FlexBox(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp),
        config = {
            direction(FlexDirection.Row)
            wrap(FlexWrap.Wrap)
            justifyContent(FlexJustifyContent.Center)
            gap(8.dp)
        }
    ) {
        bots.forEach { bot ->
            val index = gameState.players.indexOfFirst { it.id == bot.id }
            BotAvatarBadge(
                player = bot,
                isCurrentTurn = gameState.currentTurnPlayerIndex == index,
                isDefender = gameState.defenderIndex == index,
                isAttacker = gameState.attackerIndex == index
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun GameTable(gameState: DurakGameState, modifier: Modifier) {
    var tableEntered by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { tableEntered = true }
    val tableProgress by animateFloatAsState(
        targetValue = if (tableEntered) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>(),
        label = "gameTableEntrance"
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .graphicsLayer {
                alpha = tableProgress.coerceIn(0f, 1f)
                val scale = 0.95f + 0.05f * tableProgress
                scaleX = scale
                scaleY = scale
                translationY = (1f - tableProgress) * 28f
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 560.dp),
            shape = ExpressiveCorners.ExtraExtraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.88f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
            tonalElevation = 0.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Crossfade(
                    targetState = gameState.tablePairs,
                    animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>(),
                    label = "tablePairsTransition"
                ) { pairs ->
                    if (pairs.isEmpty()) {
                        EmptyTableState()
                    } else {
                        AdaptiveTablePairs(pairs)
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyTableState() {
    val primaryText = tablePrimaryTextColor()
    val secondaryText = tableSecondaryTextColor()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(9.dp),
        modifier = Modifier.padding(20.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.size(48.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.TableRestaurant,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(25.dp)
                )
            }
        }
        Text(
            text = LocalAppStrings.current.tableReady,
            style = MaterialTheme.typography.titleMedium,
            color = primaryText,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = LocalAppStrings.current.tableReadyHint,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            color = secondaryText
        )
    }
}

@Composable
private fun AdaptiveTablePairs(pairs: List<TablePair>) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val pairGap = 8.dp
        val cardGap = 4.dp
        val maxCardWidth = 54.dp
        val minCardWidth = 32.dp
        val availableForCards = maxWidth - pairGap * (pairs.size - 1) - cardGap * pairs.size
        val fitCardWidth = (availableForCards / (pairs.size * 2)).coerceIn(minCardWidth, maxCardWidth)
        val canFitAll = availableForCards / (pairs.size * 2) >= minCardWidth

        if (canFitAll) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(pairGap, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                pairs.forEach { pair ->
                    AnimatedTablePair(
                        pair = pair,
                        cardWidth = fitCardWidth,
                        cardHeight = fitCardWidth * (90f / 61f)
                    )
                }
            }
        } else {
            val listState = rememberLazyListState()
            LaunchedEffect(pairs.size, pairs.lastOrNull()?.attackCard?.id, pairs.lastOrNull()?.defenseCard?.id) {
                if (pairs.isNotEmpty()) listState.animateScrollToItem(pairs.lastIndex)
            }
            LazyRow(
                state = listState,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(pairGap)
            ) {
                itemsIndexed(pairs, key = { _, pair -> pair.attackCard.id }) { _, pair ->
                    AnimatedTablePair(
                        pair = pair,
                        cardWidth = minCardWidth,
                        cardHeight = minCardWidth * (90f / 61f),
                        modifier = Modifier.animateItem(),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AnimatedTablePair(
    pair: TablePair,
    cardWidth: Dp,
    cardHeight: Dp,
    modifier: Modifier = Modifier,
) {
    val spatialFloat = MaterialTheme.motionScheme.fastSpatialSpec<Float>()
    val fadeInSpec = MaterialTheme.motionScheme.defaultEffectsSpec<Float>()
    val fadeOutSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>()
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .animateContentSize()
            .padding(vertical = 8.dp)
    ) {
        PlayingCardView(pair.attackCard, width = cardWidth, height = cardHeight, isSelectable = false)
        CapturedAnimatedVisibility(
            visible = pair.defenseCard != null,
            enter = fadeIn(fadeInSpec) + scaleIn(initialScale = 0.8f, animationSpec = spatialFloat),
            exit = fadeOut(fadeOutSpec) + scaleOut(targetScale = 0.8f, animationSpec = fadeOutSpec)
        ) {
            pair.defenseCard?.let {
                PlayingCardView(
                    card = it,
                    width = cardWidth,
                    height = cardHeight,
                    isSelectable = false,
                    modifier = Modifier.graphicsLayer { rotationZ = 0f },
                )
            }
        }
    }
}

@Composable
private fun DeckStatus(gameState: DurakGameState) {
    val primaryText = tablePrimaryTextColor()
    val secondaryText = tableSecondaryTextColor()
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 560.dp),
        shape = ExpressiveCorners.ExtraExtraLarge,
        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.9f),
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (gameState.deck.isNotEmpty()) {
                    PlayingCardView(
                        card = GameCard("deck_back", gameState.trumpSuit, Rank.ACE, isFaceUp = false),
                        width = 40.dp,
                        height = 58.dp,
                        isSelectable = false,
                    )
                }
                gameState.trumpCard?.let {
                    PlayingCardView(
                        card = it,
                        width = 40.dp,
                        height = 58.dp,
                        isSelectable = false,
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = "${gameState.deck.size} cards left",
                    style = MaterialTheme.typography.titleSmall,
                    color = primaryText,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = if (gameState.gameMode == GameMode.NO_TRUMP) "Deck  ·  No Trump" else "Deck  ·  Trump ${gameState.trumpSuit.symbol} ${gameState.trumpSuit.suitName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = secondaryText,
                    fontWeight = FontWeight.Bold
                )
            }
            Surface(
                shape = remember {
                    GenericShape { size, _ ->
                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val baseR = minOf(cx, cy) * 0.90f
                        val amp = minOf(cx, cy) * 0.09f
                        val steps = 72
                        for (i in 0..steps) {
                            val theta = (i.toFloat() / steps) * (2.0 * PI)
                            val r = baseR + amp * cos(8 * theta).toFloat()
                            val x = cx + r * cos(theta).toFloat()
                            val y = cy + r * sin(theta).toFloat()
                            if (i == 0) moveTo(x, y) else lineTo(x, y)
                        }
                        close()
                    }
                },
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Text(
                    text = gameState.trumpSuit.symbol,
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}

private fun canTransferWithSelectedCard(gameState: DurakGameState, card: GameCard?): Boolean {
    if (card == null || gameState.gameMode != GameMode.PEREVODNOY ||
        gameState.defenderIndex !in gameState.players.indices || gameState.tablePairs.isEmpty() ||
        gameState.tablePairs.any { it.isDefended } ||
        gameState.tablePairs.any { it.attackCard.rank != card.rank } ||
        gameState.players[gameState.defenderIndex].hand.none { it.id == card.id }
    ) return false

    val defenderIndex = gameState.defenderIndex
    val nextDefenderIndex = (1..gameState.players.size)
        .asSequence()
        .map { (defenderIndex + it) % gameState.players.size }
        .firstOrNull { candidate -> candidate != defenderIndex && !gameState.players[candidate].isOut }
        ?: return false

    return nextDefenderIndex != gameState.attackerIndex &&
        gameState.players[nextDefenderIndex].hand.size >= gameState.tablePairs.size + 1
}

@Composable
private fun ExplicitMatchActions(
    gameState: DurakGameState,
    selectedCard: GameCard?,
    isHumanTurn: Boolean,
    isHumanAttacker: Boolean,
    isHumanDefender: Boolean,
    onPlayAttack: (GameCard) -> Unit,
    onPlayDefend: (GameCard, Int) -> Unit,
    onTransferCard: (GameCard) -> Unit,
    onFinishRound: () -> Unit,
    onPassThrowIn: () -> Unit,
    onTakeTable: () -> Unit
) {
    if (!isHumanTurn || gameState.isGameOver) return

    val isDefending = isHumanDefender && gameState.gamePhase == GamePhase.DEFENDING
    val isThrowIn = !isHumanDefender && gameState.gamePhase == GamePhase.WAITING_FOR_THROW_IN
    val isOpening = isHumanAttacker && gameState.gamePhase == GamePhase.ATTACKING
    val hapticContext = LocalContext.current
    val firstUnmatched = gameState.tablePairs.indexOfFirst { !it.isDefended }
    val cardCanDefend = selectedCard != null &&
        firstUnmatched >= 0 &&
        selectedCard.beats(gameState.tablePairs[firstUnmatched].attackCard, gameState.trumpSuit, gameState.gameMode == GameMode.NO_TRUMP)
    val cardCanTransfer = canTransferWithSelectedCard(gameState, selectedCard)
    val cardCanAttack = selectedCard != null && canAddToTable(selectedCard, gameState)
    val allAttackersPassed = gameState.players.indices
        .filter { it != gameState.defenderIndex && !gameState.players[it].isOut }
        .all { it in gameState.throwInPasses }

    val actionAccent = tableAccentTextColor()
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .animateContentSize(),
        shape = ExpressiveCorners.ExtraExtraLarge,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        tonalElevation = 3.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = when {
                    isDefending -> LocalAppStrings.current.defendTable
                    isThrowIn -> LocalAppStrings.current.throwInWindow
                    else -> LocalAppStrings.current.yourAttack
                },
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.ExtraBold,
                color = actionAccent
            )

            when {
                isDefending -> {
                    PrimaryAction(
                        title = if (selectedCard == null) LocalAppStrings.current.chooseDefend else LocalAppStrings.current.defendSelected,
                        enabled = cardCanDefend,
                        icon = { Icon(Icons.Default.Check, contentDescription = null) },
                        onClick = { if (cardCanDefend) { HapticsUtil.click(hapticContext); onPlayDefend(selectedCard!!, firstUnmatched) } }
                    )
                    if (gameState.gameMode == GameMode.PEREVODNOY && gameState.tablePairs.isNotEmpty()) {
                        AnimatedOutlinedAction(
                            onClick = { if (cardCanTransfer) { HapticsUtil.click(hapticContext); selectedCard?.let(onTransferCard) } },
                            enabled = cardCanTransfer,
                        ) {
                            Icon(Icons.Default.SwapHoriz, contentDescription = null)
                            Spacer(Modifier.width(7.dp))
                            Text(LocalAppStrings.current.transferNext, fontWeight = FontWeight.Bold)
                        }
                    }
                    AnimatedOutlinedAction(onClick = { HapticsUtil.heavy(hapticContext); onTakeTable() }) {
                        Icon(Icons.Default.KeyboardDoubleArrowDown, contentDescription = null)
                        Spacer(Modifier.width(7.dp))
                        Text(LocalAppStrings.current.takeTable, fontWeight = FontWeight.Bold)
                    }
                }
                isOpening || isThrowIn -> {
                    PrimaryAction(
                        title = when {
                            isOpening && selectedCard == null -> LocalAppStrings.current.chooseAttack
                            isOpening -> LocalAppStrings.current.playAttack
                            selectedCard == null -> LocalAppStrings.current.chooseMatching
                            else -> LocalAppStrings.current.throwInSelected
                        },
                        enabled = cardCanAttack,
                        icon = { Icon(Icons.Default.PlayArrow, contentDescription = null) },
                        onClick = { if (cardCanAttack) { HapticsUtil.click(hapticContext); onPlayAttack(selectedCard!!) } }
                    )
                    if (isThrowIn && !allAttackersPassed) {
                        AnimatedOutlinedAction(onClick = onPassThrowIn) {
                            Icon(Icons.Default.SkipNext, contentDescription = null)
                            Spacer(Modifier.width(7.dp))
                            Text(LocalAppStrings.current.passThrowIn, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (isHumanAttacker && isThrowIn && allAttackersPassed) {
                        PrimaryAction(
                            title = LocalAppStrings.current.clearTable,
                            enabled = true,
                            icon = { Icon(Icons.Default.Check, contentDescription = null) },
                            onClick = { HapticsUtil.click(hapticContext); onFinishRound() }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AnimatedOutlinedAction(
    onClick: () -> Unit,
    enabled: Boolean = true,
    content: @Composable androidx.compose.foundation.layout.RowScope.() -> Unit
) {
    val actionText = tablePrimaryTextColor()
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val corner by animateDpAsState(
        targetValue = if (pressed) 18.dp else 32.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "outlinedActionCorner"
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>(),
        label = "outlinedActionPress"
    )
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = androidx.compose.foundation.shape.RoundedCornerShape(corner),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = actionText),
        content = content
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PrimaryAction(
    title: String,
    enabled: Boolean,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val corner by animateDpAsState(
        targetValue = if (pressed) 18.dp else 32.dp,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Dp>(),
        label = "matchActionCorner"
    )
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>(),
        label = "matchActionPress"
    )
    Button(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = androidx.compose.foundation.shape.RoundedCornerShape(corner),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            disabledContentColor = tableDisabledTextColor()
        )
    ) {
        icon()
        Spacer(Modifier.width(8.dp))
        Text(
            title,
            color = if (enabled) MaterialTheme.colorScheme.onPrimary else tableDisabledTextColor(),
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
private fun tablePrimaryTextColor(): Color = MaterialTheme.colorScheme.onSurface

@Composable
private fun tableSecondaryTextColor(): Color = MaterialTheme.colorScheme.onSurfaceVariant

@Composable
private fun tableAccentTextColor(): Color = MaterialTheme.colorScheme.primary

@Composable
private fun tableDisabledTextColor(): Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)

private fun canAddToTable(card: GameCard, state: DurakGameState): Boolean {
    if (state.tablePairs.isEmpty()) return true
    if (state.tablePairs.size >= minOf(6, state.defenderHandSizeAtRoundStart)) return false
    val ranks = state.tablePairs.flatMap { listOfNotNull(it.attackCard.rank, it.defenseCard?.rank) }
    return card.rank in ranks
}

private fun isCardPlayableInDurak(card: GameCard, state: DurakGameState, isHumanDefender: Boolean): Boolean {
    return when {
        isHumanDefender && state.gamePhase == GamePhase.DEFENDING -> {
            val target = state.tablePairs.firstOrNull { !it.isDefended } ?: return false
            card.beats(target.attackCard, state.trumpSuit, state.gameMode == GameMode.NO_TRUMP) ||
                canTransferWithSelectedCard(state, card)
        }
        state.gamePhase == GamePhase.ATTACKING || state.gamePhase == GamePhase.WAITING_FOR_THROW_IN -> {
            canAddToTable(card, state)
        }
        else -> true
    }
}

@Composable
private fun HandTray(
    gameState: DurakGameState,
    hand: List<GameCard>,
    selectedCard: GameCard?,
    isHumanTurn: Boolean,
    isHumanDefender: Boolean,
    onSelectCard: (GameCard) -> Unit
) {
    val primaryText = tablePrimaryTextColor()
    val secondaryText = tableSecondaryTextColor()
    val accentText = tableAccentTextColor()
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 3.dp
    ) {
        val handStrings = LocalAppStrings.current
        Column(
            modifier = Modifier
                .padding(top = 12.dp)
                .navigationBarsPadding()
                .animateContentSize(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isHumanTurn) handStrings.yourHand else handStrings.yourHandWaiting,
                    style = MaterialTheme.typography.labelLarge,
                    color = primaryText,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = String.format(handStrings.cardsFmt, hand.size),
                    style = MaterialTheme.typography.labelMedium,
                    color = accentText,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            AnimatedContent(
                targetState = selectedCard?.id,
                modifier = Modifier.padding(horizontal = 16.dp),
                label = "selectedCardHint"
            ) { selectedId ->
                Text(
                    text = if (selectedId == null) {
                        handStrings.tapCardHint
                    } else {
                        "${selectedCard?.rank?.label} ${selectedCard?.suit?.symbol} ${handStrings.selectedSuffix}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = secondaryText
                )
            }
            AdaptiveHandRow(
                gameState = gameState,
                hand = hand,
                selectedCard = selectedCard,
                isHumanTurn = isHumanTurn,
                isHumanDefender = isHumanDefender,
                onSelectCard = onSelectCard
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AdaptiveHandRow(
    gameState: DurakGameState,
    hand: List<GameCard>,
    selectedCard: GameCard?,
    isHumanTurn: Boolean,
    isHumanDefender: Boolean,
    onSelectCard: (GameCard) -> Unit
) {
    val hapticContext = LocalContext.current
    val handListState = rememberLazyListState()
    var sortBySuit by remember { mutableStateOf(true) }

    val displayHand = remember(hand, sortBySuit, gameState.trumpSuit) {
        if (sortBySuit) {
            hand.sortedWith(
                compareBy<GameCard>(
                    { if (it.suit == gameState.trumpSuit) 1 else 0 },
                    { it.suit.ordinal },
                    { it.rank.value }
                )
            )
        } else {
            hand.sortedWith(compareBy<GameCard>({ it.rank.value }, { it.suit.ordinal }))
        }
    }

    // Keep selected card scrolled into view when user has many cards
    LaunchedEffect(selectedCard?.id, displayHand.size) {
        val selectedIndex = displayHand.indexOfFirst { it.id == selectedCard?.id }
        if (selectedIndex >= 0 && displayHand.size > 6) {
            handListState.animateScrollToItem((selectedIndex - 1).coerceAtLeast(0))
        }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        if (displayHand.size >= 7) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${displayHand.size} cards · swipe to browse",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(
                    onClick = {
                        HapticsUtil.click(hapticContext)
                        sortBySuit = !sortBySuit
                    },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                    modifier = Modifier.height(26.dp)
                ) {
                    Text(
                        text = if (sortBySuit) LocalAppStrings.current.sortSuit else LocalAppStrings.current.sortRank,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            val cardCount = displayHand.size.coerceAtLeast(1)
            val gap = 6.dp
            val minReadableWidth = 52.dp
            val totalNeededWidth = (minReadableWidth * cardCount) + (gap * (cardCount - 1)) + 8.dp
            val needsScroll = totalNeededWidth > maxWidth
            val adaptiveWidth = if (needsScroll) {
                58.dp
            } else {
                val availableWidth = maxWidth - (gap * (cardCount - 1))
                (availableWidth / cardCount).coerceIn(minReadableWidth, 64.dp)
            }
            val adaptiveHeight = adaptiveWidth * (90f / 61f)
            val dealSpatialSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()

            if (needsScroll) {
                LazyRow(
                    state = handListState,
                    modifier = Modifier.fillMaxWidth().clipToBounds(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(gap),
                    verticalAlignment = Alignment.Bottom
                ) {
                    itemsIndexed(
                        items = displayHand,
                        key = { _, card -> card.id },
                        contentType = { _, _ -> "playingCard" }
                    ) { index, card ->
                        var cardAppeared by remember(card.id) { mutableStateOf(false) }
                        LaunchedEffect(card.id) { cardAppeared = true }
                        val dealProgress by animateFloatAsState(
                            targetValue = if (cardAppeared) 1f else 0f,
                            animationSpec = dealSpatialSpec,
                            label = "cardDealEntrance"
                        )
                        val playable = !isHumanTurn || isCardPlayableInDurak(card, gameState, isHumanDefender)
                        val targetAlpha = if (playable) 1f else 0.68f
                        val playableAlpha by animateFloatAsState(
                            targetValue = targetAlpha,
                            animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>(),
                            label = "cardPlayableAlpha"
                        )
                        PlayingCardView(
                            card = card,
                            modifier = Modifier
                                .testTag("human-hand-card")
                                .graphicsLayer {
                                    alpha = (dealProgress * playableAlpha).coerceIn(0f, 1f)
                                    translationY = (1f - dealProgress) * (20f + (index % 5) * 8f)
                                    val s = 0.90f + 0.10f * dealProgress
                                    scaleX = s
                                    scaleY = s
                                },
                            width = adaptiveWidth,
                            height = adaptiveHeight,
                            isSelectable = isHumanTurn,
                            isSelected = selectedCard?.id == card.id,
                            onClick = {
                                HapticsUtil.click(hapticContext)
                                onSelectCard(card)
                            }
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(gap, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.Bottom
                ) {
                    displayHand.forEachIndexed { index, card ->
                        var cardAppeared by remember(card.id) { mutableStateOf(false) }
                        LaunchedEffect(card.id) { cardAppeared = true }
                        val dealProgress by animateFloatAsState(
                            targetValue = if (cardAppeared) 1f else 0f,
                            animationSpec = dealSpatialSpec,
                            label = "cardDealEntrance"
                        )
                        val playable = !isHumanTurn || isCardPlayableInDurak(card, gameState, isHumanDefender)
                        val targetAlpha = if (playable) 1f else 0.68f
                        val playableAlpha by animateFloatAsState(
                            targetValue = targetAlpha,
                            animationSpec = MaterialTheme.motionScheme.fastEffectsSpec<Float>(),
                            label = "cardPlayableAlpha"
                        )
                        PlayingCardView(
                            card = card,
                            modifier = Modifier
                                .testTag("human-hand-card")
                                .graphicsLayer {
                                    alpha = (dealProgress * playableAlpha).coerceIn(0f, 1f)
                                    translationY = (1f - dealProgress) * (24f + index * 8f)
                                    val s = 0.88f + 0.12f * dealProgress
                                    scaleX = s
                                    scaleY = s
                                },
                            width = adaptiveWidth,
                            height = adaptiveHeight,
                            isSelectable = isHumanTurn,
                            isSelected = selectedCard?.id == card.id,
                            onClick = {
                                HapticsUtil.click(hapticContext)
                                onSelectCard(card)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MatchResultDialog(gameState: DurakGameState, onExitGame: () -> Unit) {
    val result = when {
        gameState.isDraw -> "Everyone finished their cards."
        gameState.durakPlayerName == "You" -> "You are the Durak this round."
        else -> "${gameState.durakPlayerName ?: "The last player"} is the Durak."
    }
    AlertDialog(
        onDismissRequest = {},
        title = { Text(LocalAppStrings.current.matchComplete, fontWeight = FontWeight.ExtraBold) },
        text = { Text(result) },
        confirmButton = {
            Button(onClick = onExitGame) {
                Text(LocalAppStrings.current.backToPlay)
            }
        }
    )
}
