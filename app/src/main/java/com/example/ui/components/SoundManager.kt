package com.example.ui.components

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import java.util.concurrent.Executors
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Lightweight, zero-asset PCM sound synthesizer for crisp card table audio.
 * Runs off the main thread so taps and deals never drop frames or trigger ANRs.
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
            val prefs = context.getSharedPreferences("appearance_prefs", Context.MODE_PRIVATE)
            enabled = com.example.ui.theme.ThemePreferences.readSoundEnabled(prefs)
        }
    }

    fun playTap() {
        if (!enabled) return
        playTone(startHz = 520.0, endHz = 380.0, durationMs = 45, volume = 0.22f)
    }

    fun playCardDeal() {
        if (!enabled) return
        playSequence(
            listOf(
                ToneSpec(startHz = 280.0, endHz = 620.0, durationMs = 38, volume = 0.18f),
                ToneSpec(startHz = 140.0, endHz = 90.0, durationMs = 30, volume = 0.10f),
            )
        )
    }

    fun playCardPlay() {
        if (!enabled) return
        playTone(startHz = 340.0, endHz = 580.0, durationMs = 62, volume = 0.26f)
    }

    fun playWin() {
        if (!enabled) return
        playSequence(
            listOf(
                ToneSpec(523.25, 523.25, 90, 0.26f),
                ToneSpec(659.25, 659.25, 90, 0.28f),
                ToneSpec(783.99, 783.99, 110, 0.30f),
                ToneSpec(1046.50, 1046.50, 220, 0.28f),
            )
        )
    }

    fun playLose() {
        if (!enabled) return
        playSequence(
            listOf(
                ToneSpec(392.00, 360.00, 130, 0.24f),
                ToneSpec(311.13, 277.18, 220, 0.22f),
            )
        )
    }

    private data class ToneSpec(
        val startHz: Double,
        val endHz: Double,
        val durationMs: Int,
        val volume: Float,
    )

    private fun playTone(startHz: Double, endHz: Double, durationMs: Int, volume: Float) {
        playSequence(listOf(ToneSpec(startHz, endHz, durationMs, volume)))
    }

    private fun playSequence(tones: List<ToneSpec>) {
        executor.execute {
            runCatching {
                val totalSamples = tones.sumOf { (SAMPLE_RATE * it.durationMs) / 1000 }
                if (totalSamples <= 0) return@runCatching
                val pcm = ShortArray(totalSamples)
                var offset = 0
                var phase = 0.0
                for (tone in tones) {
                    val count = (SAMPLE_RATE * tone.durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / count.coerceAtLeast(1)
                        val freq = tone.startHz + (tone.endHz - tone.startHz) * t
                        phase += 2.0 * PI * freq / SAMPLE_RATE
                        // Smooth attack + exponential decay so there are zero clicks
                        val attack = (i / (SAMPLE_RATE * 0.004)).coerceIn(0.0, 1.0)
                        val decay = exp(-3.5 * t)
                        val env = attack * decay * tone.volume
                        val sample = (sin(phase) * env * Short.MAX_VALUE).toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                        pcm[offset + i] = sample.toShort()
                    }
                    offset += count
                }
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                val format = AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(SAMPLE_RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
                val bufferBytes = pcm.size * 2
                val track = AudioTrack.Builder()
                    .setAudioAttributes(attrs)
                    .setAudioFormat(format)
                    .setBufferSizeInBytes(bufferBytes)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(pcm, 0, pcm.size)
                track.play()
                val sleepMs = tones.sumOf { it.durationMs }.toLong() + 40L
                Thread.sleep(sleepMs)
                track.stop()
                track.release()
            }
        }
    }
}
