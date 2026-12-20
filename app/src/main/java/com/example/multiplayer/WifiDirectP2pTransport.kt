package com.example.multiplayer

import android.annotation.SuppressLint
import android.content.Context
import android.net.wifi.p2p.WifiP2pManager
import android.os.Looper
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.Executors

/**
 * Wi-Fi Direct transport using Android WifiP2pManager + TCP line-delimited P2pEnvelope framing.
 */
class WifiDirectP2pTransport(
    private val context: Context,
    private val port: Int = DEFAULT_PORT,
) : P2pTransport {
    override val kind: P2pTransportKind = P2pTransportKind.WIFI_DIRECT

    @Volatile
    override var state: P2pConnectionState = P2pConnectionState.IDLE
        private set

    private val executor = Executors.newCachedThreadPool()
    private var manager: WifiP2pManager? = null
    private var channel: WifiP2pManager.Channel? = null
    private var serverSocket: ServerSocket? = null
    private var socket: Socket? = null
    private var writer: PrintWriter? = null
    private var hostAddress: String? = null

    fun setTargetHostAddress(address: String) {
        hostAddress = address
    }

    @SuppressLint("MissingPermission")
    override fun startHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        state = P2pConnectionState.ADVERTISING
        manager = context.applicationContext.getSystemService(Context.WIFI_P2P_SERVICE) as? WifiP2pManager
        channel = manager?.initialize(context.applicationContext, Looper.getMainLooper(), null)
        runCatching {
            channel?.let { ch -> manager?.createGroup(ch, null) }
        }
        executor.execute {
            runCatching {
                val server = ServerSocket(port)
                serverSocket = server
                val client = server.accept()
                socket = client
                writer = PrintWriter(client.getOutputStream(), true)
                state = P2pConnectionState.CONNECTED
                readLoop(client, onMessage)
            }.onFailure {
                if (state != P2pConnectionState.DISCONNECTED) {
                    state = P2pConnectionState.DISCONNECTED
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    override fun joinHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        state = P2pConnectionState.DISCOVERING
        manager = context.applicationContext.getSystemService(Context.WIFI_P2P_SERVICE) as? WifiP2pManager
        channel = manager?.initialize(context.applicationContext, Looper.getMainLooper(), null)
        runCatching {
            channel?.let { ch -> manager?.discoverPeers(ch, null) }
        }
        val target = hostAddress ?: return
        executor.execute {
            runCatching {
                state = P2pConnectionState.CONNECTING
                val client = Socket()
                client.connect(InetSocketAddress(target, port), CONNECT_TIMEOUT_MS)
                socket = client
                writer = PrintWriter(client.getOutputStream(), true)
                state = P2pConnectionState.CONNECTED
                readLoop(client, onMessage)
            }.onFailure {
                state = P2pConnectionState.DISCONNECTED
            }
        }
    }

    private fun readLoop(client: Socket, onMessage: (P2pEnvelope) -> Unit) {
        val reader = BufferedReader(InputStreamReader(client.getInputStream()))
        while (state == P2pConnectionState.CONNECTED) {
            val line = reader.readLine() ?: break
            P2pEnvelope.decode(line).getOrNull()?.let(onMessage)
        }
    }

    override fun send(envelope: P2pEnvelope): Boolean {
        val out = writer ?: return false
        val wire = envelope.encode()
        return runCatching {
            executor.execute {
                out.println(wire)
            }
            true
        }.getOrDefault(false)
    }

    @SuppressLint("MissingPermission")
    override fun stop() {
        state = P2pConnectionState.DISCONNECTED
        runCatching { writer?.close() }
        runCatching { socket?.close() }
        runCatching { serverSocket?.close() }
        runCatching { channel?.let { ch -> manager?.removeGroup(ch, null) } }
        writer = null
        socket = null
        serverSocket = null
    }

    companion object {
        const val DEFAULT_PORT = 8988
        private const val CONNECT_TIMEOUT_MS = 8000
    }
}
