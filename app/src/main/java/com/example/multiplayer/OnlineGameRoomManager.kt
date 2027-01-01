package com.example.multiplayer

import com.example.cardgames.CardGameId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Calendar
import java.util.concurrent.atomic.AtomicLong

/**
 * Universal game action packet shared across ALL 13 card games in Card Game Hub.
 * Supports deterministic seeded deck sync so every player gets the exact same shuffle.
 */
data class UniversalGameAction(
    val gameId: String,
    val actionType: String, // "START_SEED", "PLAY_CARD", "DRAW", "PASS", "BID", "DECLARE_SUIT", "UNDO", "NEW_DEAL"
    val seed: Long = 0L,
    val cardId: String = "",
    val targetIndex: Int = -1,
    val secondaryIndex: Int = -1,
    val value: String = "",
    val playerIndex: Int = 0,
) {
    fun encodePayload(): String =
        "$gameId|$actionType|$seed|$cardId|$targetIndex|$secondaryIndex|${value.replace("|", "/")}|$playerIndex"

    companion object {
        fun decodePayload(raw: String): UniversalGameAction? {
            val parts = raw.split("|")
            if (parts.size < 8) return null
            return runCatching {
                UniversalGameAction(
                    gameId = parts[0],
                    actionType = parts[1],
                    seed = parts[2].toLong(),
                    cardId = parts[3],
                    targetIndex = parts[4].toInt(),
                    secondaryIndex = parts[5].toInt(),
                    value = parts[6],
                    playerIndex = parts[7].toInt(),
                )
            }.getOrNull()
        }
    }
}

data class OnlineRoomStatus(
    val active: Boolean = false,
    val roomCode: String = "",
    val endpoint: String = "",
    val gameId: CardGameId? = null,
    val isHost: Boolean = false,
    val sharedSeed: Long = 0L,
    val syncedMoves: Int = 0,
    val lastActionLabel: String = "",
    val connectionState: P2pConnectionState = P2pConnectionState.IDLE,
)

/**
 * Global singleton coordinating room-code online play across every card game screen.
 */
object OnlineGameRoomManager {
    val sessionManager = P2pSessionManager(OnlineSocketTransport())
    private val seqCounter = AtomicLong(1L)
    private val localPlayerId = "P_${System.currentTimeMillis() % 100000}"

    private val _status = MutableStateFlow(OnlineRoomStatus())
    val status: StateFlow<OnlineRoomStatus> = _status.asStateFlow()

    private var onRemoteAction: ((UniversalGameAction) -> Unit)? = null

    init {
        sessionManager.setOnEnvelopeListener { envelope ->
            when (envelope.type) {
                P2pMessageType.GAME_ACTION, P2pMessageType.STATE_SNAPSHOT -> {
                    val action = UniversalGameAction.decodePayload(envelope.payloadJson) ?: return@setOnEnvelopeListener
                    _status.update {
                        it.copy(
                            syncedMoves = it.syncedMoves + 1,
                            sharedSeed = if (action.actionType == "START_SEED") action.seed else it.sharedSeed,
                            lastActionLabel = action.actionType,
                            connectionState = sessionManager.snapshot.value.connectionState,
                        )
                    }
                    onRemoteAction?.invoke(action)
                }
                else -> Unit
            }
        }
    }

    fun registerActionListener(listener: ((UniversalGameAction) -> Unit)?) {
        onRemoteAction = listener
    }

    fun hostOnlineRoom(hostName: String, gameId: CardGameId): String {
        sessionManager.selectTransport(P2pTransportKind.INTERNET_RELAY)
        val roomCode = sessionManager.hostRoom(
            hostName = hostName,
            gameId = gameId.name,
            maxPlayers = gameId.maxPlayers.coerceAtLeast(2),
        )
        val seed = System.currentTimeMillis()
        val endpoint = (sessionManager.activeEndpoint())
        _status.value = OnlineRoomStatus(
            active = true,
            roomCode = roomCode,
            endpoint = endpoint,
            gameId = gameId,
            isHost = true,
            sharedSeed = seed,
            connectionState = P2pConnectionState.ADVERTISING,
        )
        broadcastAction(
            UniversalGameAction(
                gameId = gameId.name,
                actionType = "START_SEED",
                seed = seed,
                playerIndex = 0,
            ),
        )
        return roomCode
    }

    fun joinOnlineRoom(roomCode: String, endpoint: String, playerName: String, gameId: CardGameId) {
        sessionManager.selectTransport(P2pTransportKind.INTERNET_RELAY)
        sessionManager.setOnlineEndpoint(endpoint)
        sessionManager.joinRoom(
            sessionId = roomCode,
            hostName = playerName,
            gameId = gameId.name,
            targetAddress = endpoint,
        )
        _status.value = OnlineRoomStatus(
            active = true,
            roomCode = roomCode.trim().uppercase(),
            endpoint = endpoint.trim(),
            gameId = gameId,
            isHost = false,
            connectionState = P2pConnectionState.CONNECTING,
        )
    }

    fun broadcastAction(action: UniversalGameAction): Boolean {
        val room = sessionManager.snapshot.value.activeRoom ?: return false
        val envelope = P2pEnvelope(
            type = if (action.actionType == "START_SEED") P2pMessageType.STATE_SNAPSHOT else P2pMessageType.GAME_ACTION,
            sessionId = room.sessionId,
            senderId = localPlayerId,
            sequence = seqCounter.getAndIncrement(),
            payloadJson = action.encodePayload(),
        )
        val ok = sessionManager.send(envelope)
        if (ok) {
            _status.update { it.copy(syncedMoves = it.syncedMoves + 1, lastActionLabel = action.actionType) }
        }
        return ok
    }

    fun leaveRoom() {
        sessionManager.disconnect()
        _status.value = OnlineRoomStatus()
    }

    /** Deterministic daily deal seed so solo players worldwide can play the exact same Solitaire/FreeCell/Spider board. */
    fun dailySeedFor(gameId: CardGameId): Long {
        val cal = Calendar.getInstance()
        val y = cal.get(Calendar.YEAR)
        val d = cal.get(Calendar.DAY_OF_YEAR)
        return (y * 1000L + d) * 31L + gameId.ordinal.toLong()
    }
}
