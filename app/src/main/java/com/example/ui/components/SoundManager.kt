package com.example.ui.components

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import java.util.concurrent.Executors
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

/**
 * Upgraded zero-asset sound synthesizer with soft filtered paper-flick noise for cards
 * and warm harmonic chimes for taps, wins, and losses. Always runs off the main thread.
 */
object SoundManager {
    @Volatile
    var enabled: Boolean = true

    private const val SAMPLE_RATE = 22050
    private val executor = Executors.newSingleThreadExecutor { r ->
        Thread(r, "card-sound-fx").apply { isDaemon = true }
    }

    fun syncFromPrefs(context: Context) {
        runCatching {
            val prefs = context.getSharedPreferences("navigation_preferences", Context.MODE_PRIVATE)
            enabled = com.example.ui.theme.ThemePreferences.readSoundEnabled(prefs)
        }
    }

    fun playTap() {
        if (!enabled) return
        playBuffer(synthWoodClick(durationMs = 28, freqHz = 420.0, volume = 0.24f))
    }

    fun playCardDeal() {
        if (!enabled) return
        playBuffer(synthCardFlick(durationMs = 58, brightness = 0.35f, volume = 0.26f))
    }

    fun playCardPlay() {
        if (!enabled) return
        playBuffer(synthCardFlick(durationMs = 74, brightness = 0.22f, volume = 0.30f))
    }

    fun playCardSnap() {
        if (!enabled) return
        playBuffer(synthCardFlick(durationMs = 46, brightness = 0.42f, volume = 0.32f))
    }

    fun playWin() {
        if (!enabled) return
        val notes = listOf(523.25, 659.25, 783.99, 1046.50)
        val totalMs = 540
        val samples = (SAMPLE_RATE * totalMs) / 1000
        val pcm = ShortArray(samples)
        notes.forEachIndexed { idx, freq ->
            val startSample = (SAMPLE_RATE * (idx * 95)) / 1000
            val noteLen = (SAMPLE_RATE * 260) / 1000
            var phase = 0.0
            for (i in 0 until noteLen) {
                val pos = startSample + i
                if (pos >= samples) break
                val t = i.toDouble() / noteLen
                phase += 2.0 * PI * freq / SAMPLE_RATE
                val env = (i / (SAMPLE_RATE * 0.008)).coerceIn(0.0, 1.0) * exp(-3.4 * t) * 0.16
                val wave = sin(phase) + 0.28 * sin(phase * 2.0)
                val next = pcm[pos] + (wave * env * Short.MAX_VALUE).toInt()
                pcm[pos] = next.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
        }
        playBuffer(pcm)
    }

    fun playLose() {
        if (!enabled) return
        val notes = listOf(349.23, 293.66, 261.63)
        val totalMs = 460
        val samples = (SAMPLE_RATE * totalMs) / 1000
        val pcm = ShortArray(samples)
        notes.forEachIndexed { idx, freq ->
            val startSample = (SAMPLE_RATE * (idx * 120)) / 1000
            val noteLen = (SAMPLE_RATE * 240) / 1000
            var phase = 0.0
            for (i in 0 until noteLen) {
                val pos = startSample + i
                if (pos >= samples) break
                val t = i.toDouble() / noteLen
                phase += 2.0 * PI * freq / SAMPLE_RATE
                val env = (i / (SAMPLE_RATE * 0.01)).coerceIn(0.0, 1.0) * exp(-3.2 * t) * 0.18
                val next = pcm[pos] + (sin(phase) * env * Short.MAX_VALUE).toInt()
                pcm[pos] = next.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
        }
        playBuffer(pcm)
    }

    private fun synthWoodClick(durationMs: Int, freqHz: Double, volume: Float): ShortArray {
        val count = (SAMPLE_RATE * durationMs) / 1000
        val pcm = ShortArray(count)
        var phase = 0.0
        for (i in 0 until count) {
            val t = i.toDouble() / count.coerceAtLeast(1)
            phase += 2.0 * PI * (freqHz * (1.0 - 0.35 * t)) / SAMPLE_RATE
            val env = exp(-8.0 * t) * volume
            pcm[i] = (sin(phase) * env * Short.MAX_VALUE).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return pcm
    }

    private fun synthCardFlick(durationMs: Int, brightness: Float, volume: Float): ShortArray {
        val count = (SAMPLE_RATE * durationMs) / 1000
        val pcm = ShortArray(count)
        var lp = 0.0
        var thumpPhase = 0.0
        for (i in 0 until count) {
            val t = i.toDouble() / count.coerceAtLeast(1)
            val noise = Random.nextDouble(-1.0, 1.0)
            // Soft low-pass filtered paper swoosh
            lp += brightness * (noise - lp)
            val envNoise = (i / (SAMPLE_RATE * 0.006)).coerceIn(0.0, 1.0) * exp(-4.8 * t)
            thumpPhase += 2.0 * PI * (150.0 - 70.0 * t) / SAMPLE_RATE
            val thump = sin(thumpPhase) * exp(-9.0 * t) * 0.45
            val sample = (lp * envNoise + thump) * volume
            pcm[i] = (sample * Short.MAX_VALUE).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return pcm
    }

    private fun playBuffer(pcm: ShortArray) {
        if (pcm.isEmpty()) return
        executor.execute {
            runCatching {
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                val format = AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(SAMPLE_RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
                val track = AudioTrack.Builder()
                    .setAudioAttributes(attrs)
                    .setAudioFormat(format)
                    .setBufferSizeInBytes(pcm.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(pcm, 0, pcm.size)
                track.play()
                Thread.sleep((pcm.size * 1000L / SAMPLE_RATE) + 35L)
                track.stop()
                track.release()
            }
        }
    }
}
