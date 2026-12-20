package com.example.multiplayer

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothServerSocket
import android.bluetooth.BluetoothSocket
import android.content.Context
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.util.UUID
import java.util.concurrent.Executors

/**
 * Classic Bluetooth RFCOMM transport for local peer-to-peer card games between paired devices.
 */
class BluetoothP2pTransport(
    private val context: Context,
) : P2pTransport {
    override val kind: P2pTransportKind = P2pTransportKind.BLUETOOTH

    @Volatile
    override var state: P2pConnectionState = P2pConnectionState.IDLE
        private set

    private val executor = Executors.newCachedThreadPool()
    private var serverSocket: BluetoothServerSocket? = null
    private var socket: BluetoothSocket? = null
    private var writer: PrintWriter? = null
    private var targetDevice: BluetoothDevice? = null

    private fun adapter(): BluetoothAdapter? = runCatching {
        val manager = context.applicationContext.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager
        manager?.adapter
    }.getOrNull()

    @SuppressLint("MissingPermission")
    fun bondedPeers(): List<P2pPeer> = runCatching {
        adapter()?.bondedDevices.orEmpty().map { dev ->
            P2pPeer(
                id = dev.address ?: dev.name.orEmpty(),
                displayName = dev.name ?: "Bluetooth device",
                hostAddress = dev.address,
            )
        }
    }.getOrDefault(emptyList())

    fun selectTargetDevice(address: String) {
        targetDevice = runCatching { adapter()?.getRemoteDevice(address) }.getOrNull()
    }

    @SuppressLint("MissingPermission")
    override fun startHost(sessionId: String, onMessage: (P2pEnvelope) -> Unit) {
        val bt = adapter()
        if (bt == null || !bt.isEnabled) {
            state = P2pConnectionState.DISCONNECTED
            return
        }
        state = P2pConnectionState.ADVERTISING
        executor.execute {
            runCatching {
                val server = bt.listenUsingRfcommWithServiceRecord("$SERVICE_NAME-$sessionId", SERVICE_UUID)
                serverSocket = server
                val client = server.accept()
                server.close()
                socket = client
                writer = PrintWriter(client.outputStream, true)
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
        val bt = adapter()
        val device = targetDevice
        if (bt == null || !bt.isEnabled || device == null) {
            state = P2pConnectionState.DISCOVERING
            return
        }
        state = P2pConnectionState.CONNECTING
        executor.execute {
            runCatching {
                runCatching { bt.cancelDiscovery() }
                val client = device.createRfcommSocketToServiceRecord(SERVICE_UUID)
                client.connect()
                socket = client
                writer = PrintWriter(client.outputStream, true)
                state = P2pConnectionState.CONNECTED
                readLoop(client, onMessage)
            }.onFailure {
                state = P2pConnectionState.DISCONNECTED
            }
        }
    }

    private fun readLoop(client: BluetoothSocket, onMessage: (P2pEnvelope) -> Unit) {
        val reader = BufferedReader(InputStreamReader(client.inputStream))
        while (state == P2pConnectionState.CONNECTED) {
            val line = reader.readLine() ?: break
            P2pEnvelope.decode(line).getOrNull()?.let(onMessage)
        }
    }

    override fun send(envelope: P2pEnvelope): Boolean {
        val out = writer ?: return false
        val wire = envelope.encode()
        return runCatching {
            executor.execute { out.println(wire) }
            true
        }.getOrDefault(false)
    }

    override fun stop() {
        state = P2pConnectionState.DISCONNECTED
        runCatching { writer?.close() }
        runCatching { socket?.close() }
        runCatching { serverSocket?.close() }
        writer = null
        socket = null
        serverSocket = null
    }

    companion object {
        const val SERVICE_NAME = "CardGameHub"
        val SERVICE_UUID: UUID = UUID.fromString("6d6c3a40-5b88-4c51-9a21-01c4a9d81502")
    }
}
