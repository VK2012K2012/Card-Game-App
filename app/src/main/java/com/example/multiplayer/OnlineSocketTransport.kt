package com.example.multiplayer

import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.Inet4Address
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executors

/**
 * Real TCP/Socket multiplayer transport supporting both LAN/Wi-Fi hotspot
 * and port-forwarded Internet connections using the existing CRC32 P2pEnvelope format.
 * Zero external API keys or hardcoded servers required.
 */
class OnlineSocketTransport(
    private val defaultPort: Int = DEFAULT_PORT,
) : P2pTransport {
    override val kind: P2pTransportKind = P2pTransportKind.INTERNET_RELAY

    @Volatile
    override var state: P2pConnectionState = P2pConnectionState.IDLE
        private set

    private val executor = Executors.newCachedThreadPool()
    private var serverSocket: ServerSocket? = null
    private val clientSockets = CopyOnWriteArrayList<Socket>()
    private val writers = CopyOnWriteArrayList<BufferedWriter>()
    private var onMessageListener: ((P2pEnvelope) -> Unit)? = null

    private var targetHost: String = "127.0.0.1"
    private var targetPort: Int = defaultPort

    fun setTargetEndpoint(endpoint: String) {
        val trimmed = endpoint.trim()
        if (trimmed.isEmpty()) return
        val parts = trimmed.split(":")
        targetHost = parts[0].trim()
        targetPort = parts.getOrNull(1)?.toIntOrNull()?.coerceIn(1024, 65535) ?: defaultPort
    }

    fun localEndpoint(): String {
        val ip = runCatching {
            NetworkInterface.getNetworkInterfaces()?.toList()
                ?.flatMap { it.inetAddresses.toList() }
                ?.firstOrNull { !it.isLoopbackAddress && it is Inet4Address }
                ?.hostAddress
        }.getOrNull() ?: "127.0.0.1"
        val boundPort = serverSocket?.localPort ?: defaultPort
        return "$ip:$boundPort"
    }

    override fun startHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        stop()
        onMessageListener = onMessage
        state = P2pConnectionState.ADVERTISING
        executor.execute {
            runCatching {
                val server = ServerSocket(defaultPort)
                serverSocket = server
                while (!server.isClosed) {
                    val socket = server.accept()
                    registerSocket(socket)
                    state = P2pConnectionState.CONNECTED
                }
            }.onFailure {
                if (state != P2pConnectionState.DISCONNECTED) {
                    state = P2pConnectionState.DISCONNECTED
                }
            }
        }
    }

    override fun joinHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        stop()
        onMessageListener = onMessage
        state = P2pConnectionState.CONNECTING
        executor.execute {
            runCatching {
                val socket = Socket(targetHost, targetPort)
                registerSocket(socket)
                state = P2pConnectionState.CONNECTED
            }.onFailure {
                state = P2pConnectionState.DISCONNECTED
            }
        }
    }

    private fun registerSocket(socket: Socket) {
        clientSockets.add(socket)
        val writer = BufferedWriter(OutputStreamWriter(socket.getOutputStream(), Charsets.UTF_8))
        writers.add(writer)
        executor.execute {
            runCatching {
                val reader = BufferedReader(InputStreamReader(socket.getInputStream(), Charsets.UTF_8))
                while (!socket.isClosed) {
                    val line = reader.readLine() ?: break
                    val envelope = P2pEnvelope.decode(line).getOrNull() ?: continue
                    onMessageListener?.invoke(envelope)
                    // If hosting, relay incoming packet to other connected peers
                    if (serverSocket != null) {
                        broadcastLine(line, excludeWriter = writer)
                    }
                }
            }.also {
                writers.remove(writer)
                clientSockets.remove(socket)
                runCatching { socket.close() }
                if (clientSockets.isEmpty() && serverSocket == null) {
                    state = P2pConnectionState.DISCONNECTED
                }
            }
        }
    }

    private fun broadcastLine(wire: String, excludeWriter: BufferedWriter? = null) {
        for (writer in writers) {
            if (writer === excludeWriter) continue
            runCatching {
                synchronized(writer) {
                    writer.write(wire)
                    writer.newLine()
                    writer.flush()
                }
            }.onFailure {
                writers.remove(writer)
            }
        }
    }

    override fun send(envelope: P2pEnvelope): Boolean {
        if (writers.isEmpty()) return false
        val wire = envelope.encode()
        executor.execute {
            broadcastLine(wire)
        }
        return true
    }

    override fun stop() {
        state = P2pConnectionState.DISCONNECTED
        writers.clear()
        clientSockets.forEach { runCatching { it.close() } }
        clientSockets.clear()
        runCatching { serverSocket?.close() }
        serverSocket = null
        onMessageListener = null
    }

    companion object {
        const val DEFAULT_PORT = 44556
    }
}
