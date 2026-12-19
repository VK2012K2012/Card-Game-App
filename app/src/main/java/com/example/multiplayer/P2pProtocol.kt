package com.example.multiplayer

import org.json.JSONObject
import java.util.zip.CRC32

enum class P2pMessageType {
    HELLO,
    LOBBY_STATE,
    GAME_ACTION,
    STATE_SNAPSHOT,
    PING,
    LEAVE,
}

/**
 * Transport-agnostic JSON envelope for local Wi-Fi Direct / Nearby Connections multiplayer.
 * Uses Android SDK's built-in org.json to avoid adding extra binary dependencies.
 */
data class P2pEnvelope(
    val protocolVersion: Int = PROTOCOL_VERSION,
    val type: P2pMessageType,
    val sessionId: String,
    val senderId: String,
    val sequence: Long,
    val payloadJson: String,
    val timestampMs: Long = System.currentTimeMillis(),
) {
    fun encode(): String {
        val checksum = computeChecksum(type.name, sessionId, senderId, sequence, payloadJson)
        return JSONObject()
            .put("v", protocolVersion)
            .put("type", type.name)
            .put("sid", sessionId)
            .put("from", senderId)
            .put("seq", sequence)
            .put("ts", timestampMs)
            .put("payload", payloadJson)
            .put("crc", checksum)
            .toString()
    }

    companion object {
        const val PROTOCOL_VERSION = 1

        fun decode(raw: String): Result<P2pEnvelope> = runCatching {
            val obj = JSONObject(raw)
            val version = obj.getInt("v")
            require(version == PROTOCOL_VERSION) { "Unsupported P2P protocol version: $version" }
            val typeName = obj.getString("type")
            val type = P2pMessageType.valueOf(typeName)
            val sessionId = obj.getString("sid")
            val senderId = obj.getString("from")
            val sequence = obj.getLong("seq")
            val timestamp = obj.optLong("ts", 0L)
            val payload = obj.optString("payload", "{}")
            val expectedCrc = computeChecksum(type.name, sessionId, senderId, sequence, payload)
            val actualCrc = obj.getLong("crc")
            require(actualCrc == expectedCrc) { "P2P packet checksum mismatch" }
            P2pEnvelope(
                protocolVersion = version,
                type = type,
                sessionId = sessionId,
                senderId = senderId,
                sequence = sequence,
                payloadJson = payload,
                timestampMs = timestamp,
            )
        }

        private fun computeChecksum(
            type: String,
            sessionId: String,
            senderId: String,
            sequence: Long,
            payload: String,
        ): Long {
            val crc = CRC32()
            crc.update("$type|$sessionId|$senderId|$sequence|$payload".toByteArray(Charsets.UTF_8))
            return crc.value
        }
    }
}
