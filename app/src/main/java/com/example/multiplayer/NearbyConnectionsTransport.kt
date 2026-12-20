package com.example.multiplayer

/**
 * Adapter stub for Google Nearby Connections (Strategy.P2P_STAR).
 * Uses the exact same P2pTransport contract as Wi-Fi Direct and Bluetooth so Play Services
 * Nearby (`com.google.android.gms:play-services-nearby`) can be plugged in without refactoring UI or engines.
 */
class NearbyConnectionsTransport(
    private val serviceId: String = "com.aistudio.durakcardgame.vzkqmp.nearby",
) : P2pTransport {
    override val kind: P2pTransportKind = P2pTransportKind.NEARBY_CONNECTIONS

    @Volatile
    override var state: P2pConnectionState = P2pConnectionState.IDLE
        private set

    private var listener: ((P2pEnvelope) -> Unit)? = null

    fun serviceIdentifier(): String = serviceId

    override fun startHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        listener = onMessage
        state = P2pConnectionState.ADVERTISING
    }

    override fun joinHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        listener = onMessage
        state = P2pConnectionState.DISCOVERING
    }

    override fun send(envelope: P2pEnvelope): Boolean {
        if (state != P2pConnectionState.CONNECTED) return false
        listener?.invoke(envelope)
        return true
    }

    override fun stop() {
        listener = null
        state = P2pConnectionState.DISCONNECTED
    }
}
