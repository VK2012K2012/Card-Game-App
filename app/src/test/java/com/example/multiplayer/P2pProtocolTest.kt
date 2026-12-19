package com.example.multiplayer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class P2pProtocolTest {
    @Test
    fun envelopeRoundTripsWithValidChecksum() {
        val env = P2pEnvelope(
            type = P2pMessageType.GAME_ACTION,
            sessionId = "room-123",
            senderId = "player-1",
            sequence = 7L,
            payloadJson = """{"action":"play","cardId":"HA"}""",
        )
        val encoded = env.encode()
        val decoded = P2pEnvelope.decode(encoded)
        assertTrue(decoded.isSuccess)
        assertEquals(env.sessionId, decoded.getOrThrow().sessionId)
        assertEquals(env.sequence, decoded.getOrThrow().sequence)
        assertEquals(env.payloadJson, decoded.getOrThrow().payloadJson)
    }

    @Test
    fun tamperedPacketFailsChecksumVerification() {
        val env = P2pEnvelope(
            type = P2pMessageType.STATE_SNAPSHOT,
            sessionId = "room-abc",
            senderId = "host",
            sequence = 1L,
            payloadJson = """{"turn":0}""",
        )
        val tampered = env.encode().replace("turn", "hack")
        val decoded = P2pEnvelope.decode(tampered)
        assertTrue(decoded.isFailure)
    }

    @Test
    fun loopbackTransportDeliversPacket() {
        val transport = LocalLoopbackP2pTransport()
        var received: P2pEnvelope? = null
        transport.startHost("sess-1") { received = it }
        val sent = transport.send(
            P2pEnvelope(
                type = P2pMessageType.HELLO,
                sessionId = "sess-1",
                senderId = "guest",
                sequence = 1L,
                payloadJson = "{}",
            )
        )
        assertTrue(sent)
        assertEquals(P2pMessageType.HELLO, received?.type)
        assertEquals(1, transport.recordedPackets())
    }
}
