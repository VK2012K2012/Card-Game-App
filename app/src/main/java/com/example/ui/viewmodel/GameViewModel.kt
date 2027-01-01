package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ActiveMatchEntity
import com.example.data.AppDatabase
import com.example.data.GameRepository
import com.example.data.GameStateJsonCodec
import com.example.data.GameStatsEntity
import com.example.data.MatchHistoryEntity
import com.example.durak.ai.BotMoveDecision
import com.example.durak.ai.DurakBotAI
import com.example.durak.game.DurakEngine
import com.example.durak.game.DurakGameState
import com.example.durak.game.GamePhase
import com.example.durak.model.Card
import com.example.durak.model.LocalMatchSetup
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = GameRepository(AppDatabase.getDatabase(application).gameDao())
    private val engine = DurakEngine()

    val statsFlow: StateFlow<GameStatsEntity> = repository.stats
        .map { it ?: GameStatsEntity() }
        .catch { emit(GameStatsEntity()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GameStatsEntity())

    val historyFlow: StateFlow<List<MatchHistoryEntity>> = repository.matchHistory
        .catch { emit(emptyList()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _gameState = MutableStateFlow(DurakGameState())
    val gameState: StateFlow<DurakGameState> = _gameState.asStateFlow()

    private val _hasRestoredMatch = MutableStateFlow(false)
    val hasRestoredMatch: StateFlow<Boolean> = _hasRestoredMatch.asStateFlow()

    private val _selectedCard = MutableStateFlow<Card?>(null)
    val selectedCard: StateFlow<Card?> = _selectedCard.asStateFlow()

    private var botJob: Job? = null
    private var activeSessionId = 0L
    private var recordedSessionId: Long? = null
    private var activeSetup = LocalMatchSetup()
    private val activeMatchWrites = Channel<ActiveMatchEntity?>(Channel.CONFLATED)

    init {
        viewModelScope.launch {
            for (request in activeMatchWrites) {
                runCatching {
                    if (request == null) repository.clearActiveMatch()
                    else repository.saveActiveMatch(request)
                }
            }
        }
        viewModelScope.launch {
            val sessionAtLoad = activeSessionId
            val saved = runCatching { repository.getActiveMatch() }.getOrNull() ?: return@launch
            if (sessionAtLoad != activeSessionId || _gameState.value.gamePhase != GamePhase.SETUP) return@launch
            runCatching {
                GameStateJsonCodec.decodeSetup(saved.setupJson) to GameStateJsonCodec.decodeState(saved.stateJson)
            }.onSuccess { (setup, state) ->
                if (state.isGameOver || state.players.isEmpty()) {
                    activeMatchWrites.trySend(null)
                } else {
                    activeSetup = setup
                    publishGameState(state)
                    _hasRestoredMatch.value = true
                    checkTriggerBotMove(activeSessionId)
                }
            }.onFailure {
                activeMatchWrites.trySend(null)
            }
        }
    }

    fun startNewGame(setup: LocalMatchSetup) {
        botJob?.cancel()
        activeSessionId += 1
        recordedSessionId = null
        _selectedCard.value = null

        activeSetup = setup.normalized()
        _hasRestoredMatch.value = false
        val playerNames = buildList {
            add("You")
            repeat(activeSetup.playerCount - 1) { index -> add("Bot ${index + 1}") }
        }

        val initial = engine.startNewGame(
            playerNames = playerNames,
            humanIsFirst = true,
            botDifficulties = activeSetup.botDifficulties(),
            deckSize = activeSetup.deckSize,
            gameMode = activeSetup.gameMode
        )
        publishGameState(initial)
        checkTriggerBotMove(activeSessionId)
    }

    fun abandonMatch() {
        botJob?.cancel()
        _selectedCard.value = null
        activeSessionId += 1
        _hasRestoredMatch.value = false
        activeMatchWrites.trySend(null)
    }

    fun selectCard(card: Card) {
        val state = _gameState.value
        val isHumanTurn = state.currentTurnPlayerIndex == HUMAN_INDEX
        val cardInHand = state.players.getOrNull(HUMAN_INDEX)?.hand?.any { it.id == card.id } == true
        if (state.isGameOver || !isHumanTurn || !cardInHand) return
        _selectedCard.value = if (_selectedCard.value?.id == card.id) null else card
    }

    fun playHumanAttack(card: Card) {
        val state = _gameState.value
        val isOpeningAttack = state.gamePhase == GamePhase.ATTACKING && state.attackerIndex == HUMAN_INDEX
        val isHumanThrowIn = state.gamePhase == GamePhase.WAITING_FOR_THROW_IN &&
            state.defenderIndex != HUMAN_INDEX && HUMAN_INDEX !in state.throwInPasses
        if (state.isGameOver || state.currentTurnPlayerIndex != HUMAN_INDEX || (!isOpeningAttack && !isHumanThrowIn) || !isHumanCard(state, card)) return

        publishGameState(engine.playAttackCard(state, HUMAN_INDEX, card))
        _selectedCard.value = null
        checkTriggerBotMove(activeSessionId)
    }

    fun playHumanDefend(defendingCard: Card, pairIndexToDefend: Int) {
        val state = _gameState.value
        if (state.isGameOver || state.currentTurnPlayerIndex != HUMAN_INDEX ||
            state.defenderIndex != HUMAN_INDEX || state.gamePhase != GamePhase.DEFENDING ||
            pairIndexToDefend !in state.tablePairs.indices || !isHumanCard(state, defendingCard)
        ) return

        publishGameState(engine.playDefendCard(state, defendingCard, pairIndexToDefend))
        _selectedCard.value = null
        checkTriggerBotMove(activeSessionId)
    }

    fun playHumanTransfer(card: Card) {
        val state = _gameState.value
        if (state.isGameOver || state.gameMode != com.example.durak.model.GameMode.PEREVODNOY ||
            state.currentTurnPlayerIndex != HUMAN_INDEX || state.defenderIndex != HUMAN_INDEX ||
            state.gamePhase != GamePhase.DEFENDING || !isHumanCard(state, card)
        ) return

        val nextState = engine.playTransferCard(state, card)
        if (nextState === state) return
        publishGameState(nextState)
        _selectedCard.value = null
        checkTriggerBotMove(activeSessionId)
    }

    fun humanFinishRound() {
        val state = _gameState.value
        if (state.isGameOver || state.currentTurnPlayerIndex != HUMAN_INDEX ||
            state.attackerIndex != HUMAN_INDEX || state.gamePhase != GamePhase.WAITING_FOR_THROW_IN ||
            state.tablePairs.isEmpty() || state.tablePairs.any { !it.isDefended } || !engine.isBitoReady(state)
        ) return

        publishGameState(engine.executeBitoClear(state))
        _selectedCard.value = null
        checkTriggerBotMove(activeSessionId)
    }

    fun humanPassThrowIn() {
        val state = _gameState.value
        if (state.isGameOver || state.currentTurnPlayerIndex != HUMAN_INDEX ||
            state.defenderIndex == HUMAN_INDEX || state.gamePhase != GamePhase.WAITING_FOR_THROW_IN
        ) return

        publishGameState(engine.passThrowIn(state, HUMAN_INDEX))
        _selectedCard.value = null
        checkTriggerBotMove(activeSessionId)
    }

    private fun isHumanCard(state: DurakGameState, card: Card): Boolean =
        state.players.getOrNull(HUMAN_INDEX)?.hand?.any { it.id == card.id } == true

    fun humanTakeTable() {
        val state = _gameState.value
        if (state.isGameOver || state.currentTurnPlayerIndex != HUMAN_INDEX ||
            state.defenderIndex != HUMAN_INDEX || state.gamePhase != GamePhase.DEFENDING ||
            state.tablePairs.isEmpty()
        ) return

        publishGameState(engine.executeDefenderTake(state))
        _selectedCard.value = null
        checkTriggerBotMove(activeSessionId)
    }

    private fun checkTriggerBotMove(sessionId: Long) {
        if (sessionId != activeSessionId) return
        val state = _gameState.value
        if (state.isGameOver) {
            recordGameFinishOnce(state, sessionId)
            return
        }

        val player = state.players.getOrNull(state.currentTurnPlayerIndex)
        if (player != null && !player.isHuman && !player.isOut) {
            botJob?.cancel()
            botJob = viewModelScope.launch {
                delay(BOT_TURN_DELAY_MS)
                playConsecutiveBotTurns(sessionId)
            }
        }
    }

    /**
     * Resolve every uninterrupted bot decision as one short sequence. The sequence stops
     * immediately if a human decision is required, so the player is never skipped or asked
     * to intervene between bots that are still meant to act.
     */
    private suspend fun playConsecutiveBotTurns(sessionId: Long) {
        var actions = 0
        while (sessionId == activeSessionId && actions < MAX_BOT_SEQUENCE_ACTIONS) {
            val state = _gameState.value
            if (state.isGameOver) {
                recordGameFinishOnce(state, sessionId)
                return
            }

            val botIndex = state.currentTurnPlayerIndex
            val player = state.players.getOrNull(botIndex)
            if (player == null || player.isHuman || player.isOut) return

            val nextState = runCatching {
                when (val decision = DurakBotAI.decideBotMove(state, botIndex, engine)) {
                    is BotMoveDecision.Attack -> engine.playAttackCard(state, botIndex, decision.card)
                    is BotMoveDecision.Defend -> engine.playDefendCard(state, decision.card, decision.pairIndex)
                    is BotMoveDecision.Transfer -> engine.playTransferCard(state, decision.card)
                    BotMoveDecision.PassOrDone -> {
                        if (state.gamePhase == GamePhase.WAITING_FOR_THROW_IN && state.tablePairs.all { it.isDefended }) {
                            if (botIndex == state.attackerIndex && engine.isBitoReady(state)) {
                                engine.executeBitoClear(state)
                            } else {
                                engine.passThrowIn(state, botIndex)
                            }
                        } else {
                            state
                        }
                    }
                    BotMoveDecision.TakeTable -> engine.executeDefenderTake(state)
                }
            }.getOrElse {
                engine.recoverStalledBotTurn(state, botIndex)
            }

            // A stale no-op must never leave the match parked on a bot forever.
            if (nextState === state) {
                val recoveredState = engine.recoverStalledBotTurn(state, botIndex)
                if (recoveredState === state) return
                publishGameState(recoveredState)
                actions += 1
                delay(BOT_SEQUENCE_DELAY_MS)
                continue
            }
            publishGameState(nextState)
            actions += 1

            val nextPlayer = nextState.players.getOrNull(nextState.currentTurnPlayerIndex)
            if (nextState.isGameOver || nextPlayer == null || nextPlayer.isHuman || nextPlayer.isOut) {
                if (nextState.isGameOver) recordGameFinishOnce(nextState, sessionId)
                return
            }
            delay(BOT_SEQUENCE_DELAY_MS)
        }

        // A long multi-attack can legitimately exceed one short sequence cap. Continue
        // asynchronously instead of returning with the current turn still owned by a bot.
        if (sessionId == activeSessionId && actions >= MAX_BOT_SEQUENCE_ACTIONS) {
            val currentState = _gameState.value
            val currentPlayer = currentState.players.getOrNull(currentState.currentTurnPlayerIndex)
            if (!currentState.isGameOver && currentPlayer != null && !currentPlayer.isHuman && !currentPlayer.isOut) {
                delay(BOT_SEQUENCE_DELAY_MS)
                playConsecutiveBotTurns(sessionId)
            }
        }
    }

    private fun recordGameFinishOnce(state: DurakGameState, sessionId: Long) {
        if (recordedSessionId == sessionId) return
        recordedSessionId = sessionId

        viewModelScope.launch {
            val humanIsDurak = state.durakPlayerName == "You"
            val humanWon = !state.isDraw && state.winnerPlayerNames.contains("You")
            val position = when {
                state.isDraw -> "Draw"
                humanWon -> "Winner"
                humanIsDurak -> "Durak"
                else -> "Safe"
            }
            repository.recordFinishedMatch(
                match = MatchHistoryEntity(
                    playerPosition = position,
                    opponentCount = (state.players.size - 1).coerceAtLeast(1),
                    botDifficulty = activeSetup.botDifficulty.name,
                    isWin = humanWon,
                    roundsPlayed = state.roundCount
                ),
                humanWon = humanWon,
                humanWasDurak = humanIsDurak
            )
        }
    }

    fun recordCardGameMatch(
        gameType: String,
        opponentCount: Int,
        humanWon: Boolean,
        isDraw: Boolean = false,
        roundsPlayed: Int = 1,
    ) {
        viewModelScope.launch {
            val position = when {
                isDraw -> "Draw"
                humanWon -> "Winner"
                else -> "Finished"
            }
            repository.recordFinishedMatch(
                match = MatchHistoryEntity(
                    gameType = gameType,
                    playerPosition = position,
                    opponentCount = opponentCount.coerceAtLeast(0),
                    botDifficulty = activeSetup.botDifficulty.name,
                    isWin = humanWon,
                    roundsPlayed = roundsPlayed.coerceAtLeast(1),
                ),
                humanWon = humanWon,
                humanWasDurak = false,
            )
        }
    }

    private fun publishGameState(state: DurakGameState) {
        _gameState.value = state
        if (state.gamePhase == GamePhase.SETUP || state.isGameOver || state.players.isEmpty()) {
            activeMatchWrites.trySend(null)
        } else {
            activeMatchWrites.trySend(
                ActiveMatchEntity(
                    setupJson = GameStateJsonCodec.encodeSetup(activeSetup),
                    stateJson = GameStateJsonCodec.encodeState(state)
                )
            )
        }
    }

    private companion object {
        const val HUMAN_INDEX = 0
        const val BOT_TURN_DELAY_MS = 650L
        const val BOT_SEQUENCE_DELAY_MS = 260L
        const val MAX_BOT_SEQUENCE_ACTIONS = 24
    }
}
