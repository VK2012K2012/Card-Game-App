package com.example.multiplayer

enum class P2pTransportKind {
    WIFI_DIRECT,
    BLUETOOTH,
    NEARBY_CONNECTIONS,
    LOCAL_LOOPBACK,
    INTERNET_RELAY,
}

enum class P2pConnectionState {
    IDLE,
    ADVERTISING,
    DISCOVERING,
    CONNECTING,
    CONNECTED,
    DISCONNECTED,
}

interface P2pTransport {
    val kind: P2pTransportKind
    val state: P2pConnectionState
    fun startHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit)
    fun joinHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit)
    fun send(envelope: P2pEnvelope): Boolean
    fun stop()
}

/**
 * In-memory loopback transport for offline verification of game turn sync
 * before wiring platform Wi-Fi Direct, Bluetooth, or Google Nearby Connections.
 */
class LocalLoopbackP2pTransport : P2pTransport {
    override val kind: P2pTransportKind = P2pTransportKind.LOCAL_LOOPBACK
    override var state: P2pConnectionState = P2pConnectionState.IDLE
        private set

    private var listener: ((P2pEnvelope) -> Unit)? = null
    private val sentHistory = mutableListOf<String>()

    override fun startHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        listener = onMessage
        state = P2pConnectionState.ADVERTISING
    }

    override fun joinHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        listener = onMessage
        state = P2pConnectionState.CONNECTED
    }

    override fun send(envelope: P2pEnvelope): Boolean {
        val wire = envelope.encode()
        val decoded = P2pEnvelope.decode(wire).getOrNull() ?: return false
        sentHistory.add(wire)
        listener?.invoke(decoded)
        return true
    }

    override fun stop() {
        listener = null
        state = P2pConnectionState.DISCONNECTED
    }

    fun recordedPackets(): Int = sentHistory.size
}
