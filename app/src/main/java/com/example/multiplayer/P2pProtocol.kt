package com.example.multiplayer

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
 * Uses a lightweight pure-Kotlin JSON codec so serialization works identically on Android
 * and plain JVM unit tests with zero extra dependencies or stub errors.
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
        return buildString(128 + payloadJson.length) {
            append("{\"v\":").append(protocolVersion)
            append(",\"type\":\"").append(escapeJson(type.name))
            append("\",\"sid\":\"").append(escapeJson(sessionId))
            append("\",\"from\":\"").append(escapeJson(senderId))
            append("\",\"seq\":").append(sequence)
            append(",\"ts\":").append(timestampMs)
            append(",\"payload\":\"").append(escapeJson(payloadJson))
            append("\",\"crc\":").append(checksum)
            append('}')
        }
    }

    companion object {
        const val PROTOCOL_VERSION = 1

        fun decode(raw: String): Result<P2pEnvelope> = runCatching {
            val fields = parseFlatJsonObject(raw)
            val version = fields.getValue("v").toInt()
            require(version == PROTOCOL_VERSION) { "Unsupported P2P protocol version: $version" }
            val type = P2pMessageType.valueOf(fields.getValue("type"))
            val sessionId = fields.getValue("sid")
            val senderId = fields.getValue("from")
            val sequence = fields.getValue("seq").toLong()
            val timestamp = fields["ts"]?.toLong() ?: 0L
            val payload = fields["payload"] ?: "{}"
            val expectedCrc = computeChecksum(type.name, sessionId, senderId, sequence, payload)
            val actualCrc = fields.getValue("crc").toLong()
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

        private fun escapeJson(value: String): String = buildString(value.length + 8) {
            for (ch in value) {
                when (ch) {
                    '\\' -> append("\\\\")
                    '"' -> append("\\\"")
                    '\n' -> append("\\n")
                    '\r' -> append("\\r")
                    '\t' -> append("\\t")
                    '\b' -> append("\\b")
                    '\u000C' -> append("\\f")
                    else -> if (ch < ' ') {
                        append("\\u").append(ch.code.toString(16).padStart(4, '0'))
                    } else {
                        append(ch)
                    }
                }
            }
        }

        private fun parseFlatJsonObject(raw: String): Map<String, String> {
            val s = raw.trim()
            require(s.length >= 2 && s.first() == '{' && s.last() == '}') { "Invalid JSON object" }
            val result = LinkedHashMap<String, String>(8)
            var i = 1
            val end = s.length - 1

            fun skipWs() {
                while (i < end && s[i].isWhitespace()) i++
            }

            fun readQuotedString(): String {
                require(i < end && s[i] == '"') { "Expected string quote at $i" }
                i++
                val sb = StringBuilder()
                while (i < end) {
                    val ch = s[i++]
                    if (ch == '"') return sb.toString()
                    if (ch == '\\') {
                        require(i < end) { "Unterminated escape sequence" }
                        when (val esc = s[i++]) {
                            '"' -> sb.append('"')
                            '\\' -> sb.append('\\')
                            '/' -> sb.append('/')
                            'n' -> sb.append('\n')
                            'r' -> sb.append('\r')
                            't' -> sb.append('\t')
                            'b' -> sb.append('\b')
                            'f' -> sb.append('\u000C')
                            'u' -> {
                                require(i + 4 <= end) { "Invalid unicode escape" }
                                sb.append(s.substring(i, i + 4).toInt(16).toChar())
                                i += 4
                            }
                            else -> error("Unknown escape \\$esc")
                        }
                    } else {
                        sb.append(ch)
                    }
                }
                error("Unterminated JSON string")
            }

            skipWs()
            while (i < end) {
                val key = readQuotedString()
                skipWs()
                require(i < end && s[i] == ':') { "Expected ':' after key $key" }
                i++
                skipWs()
                val value = if (i < end && s[i] == '"') {
                    readQuotedString()
                } else {
                    val start = i
                    while (i < end && s[i] != ',' && !s[i].isWhitespace()) i++
                    s.substring(start, i)
                }
                result[key] = value
                skipWs()
                if (i < end) {
                    require(s[i] == ',') { "Expected ',' at $i" }
                    i++
                    skipWs()
                }
            }
            return result
        }
    }
}
