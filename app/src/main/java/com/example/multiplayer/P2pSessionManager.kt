package com.example.multiplayer

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class P2pPeer(
    val id: String,
    val displayName: String,
    val hostAddress: String? = null,
    val lastSeenMs: Long = System.currentTimeMillis(),
)

data class P2pRoomInfo(
    val sessionId: String,
    val hostName: String,
    val gameId: String,
    val playerCount: Int,
    val maxPlayers: Int,
    val isHosting: Boolean,
)

data class P2pSessionSnapshot(
    val transportKind: P2pTransportKind = P2pTransportKind.LOCAL_LOOPBACK,
    val connectionState: P2pConnectionState = P2pConnectionState.IDLE,
    val activeRoom: P2pRoomInfo? = null,
    val discoveredPeers: List<P2pPeer> = emptyList(),
    val packetsSent: Int = 0,
    val packetsReceived: Int = 0,
    val lastError: String? = null,
)

/**
 * Coordinates peer-to-peer room lifecycle across Wi-Fi Direct, Bluetooth,
 * Google Nearby Connections, or local offline loopback.
 */
class P2pSessionManager(
    initialTransport: P2pTransport = LocalLoopbackP2pTransport(),
) {
    private var transport: P2pTransport = initialTransport

    private val _snapshot = MutableStateFlow(
        P2pSessionSnapshot(
            transportKind = transport.kind,
            connectionState = transport.state,
        )
    )
    val snapshot: StateFlow<P2pSessionSnapshot> = _snapshot.asStateFlow()

    private var onEnvelopeListener: ((P2pEnvelope) -> Unit)? = null

    fun setOnEnvelopeListener(listener: ((P2pEnvelope) -> Unit)?) {
        onEnvelopeListener = listener
    }

    fun selectTransport(kind: P2pTransportKind, context: Context? = null) {
        if (transport.kind == kind) return
        transport.stop()
        transport = when (kind) {
            P2pTransportKind.WIFI_DIRECT ->
                if (context != null) WifiDirectP2pTransport(context) else LocalLoopbackP2pTransport()
            P2pTransportKind.BLUETOOTH ->
                if (context != null) BluetoothP2pTransport(context) else LocalLoopbackP2pTransport()
            P2pTransportKind.NEARBY_CONNECTIONS -> NearbyConnectionsTransport()
            P2pTransportKind.LOCAL_LOOPBACK -> LocalLoopbackP2pTransport()
            P2pTransportKind.INTERNET_RELAY -> OnlineSocketTransport()
        }
        val peers = (transport as? BluetoothP2pTransport)?.bondedPeers().orEmpty()
        _snapshot.update {
            it.copy(
                transportKind = kind,
                connectionState = transport.state,
                activeRoom = null,
                discoveredPeers = peers,
                lastError = null,
            )
        }
    }


    fun setOnlineEndpoint(endpoint: String) {
        (transport as? OnlineSocketTransport)?.setTargetEndpoint(endpoint)
    }

    fun activeEndpoint(): String {
        return (transport as? OnlineSocketTransport)?.localEndpoint().orEmpty()
    }

    fun refreshBluetoothPeers() {
        val bt = transport as? BluetoothP2pTransport ?: return
        _snapshot.update { it.copy(discoveredPeers = bt.bondedPeers()) }
    }

    fun hostRoom(
        hostName: String,
        gameId: String,
        maxPlayers: Int = 4,
    ): String {
        val sessionId = UUID.randomUUID().toString().take(8).uppercase()
        transport.startHost(sessionId) { envelope ->
            _snapshot.update { it.copy(packetsReceived = it.packetsReceived + 1) }
            onEnvelopeListener?.invoke(envelope)
        }
        _snapshot.update {
            it.copy(
                connectionState = transport.state,
                activeRoom = P2pRoomInfo(
                    sessionId = sessionId,
                    hostName = hostName,
                    gameId = gameId,
                    playerCount = 1,
                    maxPlayers = maxPlayers.coerceIn(2, 6),
                    isHosting = true,
                ),
                lastError = null,
            )
        }
        return sessionId
    }

    fun joinRoom(
        sessionId: String,
        hostName: String,
        gameId: String,
        targetAddress: String? = null,
    ) {
        val normalizedId = sessionId.trim().uppercase()
        if (normalizedId.isEmpty()) {
            _snapshot.update { it.copy(lastError = "Invalid room code") }
            return
        }
        if (!targetAddress.isNullOrBlank()) {
            when (val current = transport) {
                is WifiDirectP2pTransport -> current.setTargetHostAddress(targetAddress)
                is BluetoothP2pTransport -> current.selectTargetDevice(targetAddress)
                is OnlineSocketTransport -> current.setTargetEndpoint(targetAddress)
            }
        }
        transport.joinHost(normalizedId) { envelope ->
            _snapshot.update { it.copy(packetsReceived = it.packetsReceived + 1) }
            onEnvelopeListener?.invoke(envelope)
        }
        _snapshot.update {
            it.copy(
                connectionState = transport.state,
                activeRoom = P2pRoomInfo(
                    sessionId = normalizedId,
                    hostName = hostName,
                    gameId = gameId,
                    playerCount = 2,
                    maxPlayers = 4,
                    isHosting = false,
                ),
                lastError = null,
            )
        }
    }

    fun send(envelope: P2pEnvelope): Boolean {
        val ok = transport.send(envelope)
        _snapshot.update {
            it.copy(
                packetsSent = if (ok) it.packetsSent + 1 else it.packetsSent,
                lastError = if (ok) null else "Failed to send packet",
            )
        }
        return ok
    }

    fun updateDiscoveredPeers(peers: List<P2pPeer>) {
        _snapshot.update { it.copy(discoveredPeers = peers) }
    }

    fun disconnect() {
        transport.stop()
        _snapshot.update {
            it.copy(
                connectionState = transport.state,
                activeRoom = null,
                lastError = null,
            )
        }
    }
}
