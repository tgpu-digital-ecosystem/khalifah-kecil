package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Gentle procedural audio chimes ported from Khalifah Kecil's WebAudio pentatonic chime.
 * Zero paid audio files, zero background music loops, zero religious recitation as reward sounds.
 */
object SoundEffects {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private const val SAMPLE_RATE = 22050

    fun playMissionChime(enabled: Boolean) {
        if (!enabled) return
        // Warm pentatonic ascending chime: C5, E5, G5, C6
        playSequence(doubleArrayOf(523.25, 659.25, 783.99, 1046.5), noteDurationMs = 170, stepMs = 95, amplitude = 0.22)
    }

    fun playTapPop(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(587.33, 783.99), noteDurationMs = 80, stepMs = 38, amplitude = 0.14)
    }

    fun playWaterDrop(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(440.0, 659.25), noteDurationMs = 100, stepMs = 55, amplitude = 0.16)
    }

    fun playCoinClink(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(987.77, 1318.51), noteDurationMs = 110, stepMs = 60, amplitude = 0.16)
    }

    fun playGentleHint(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(392.0, 440.0), noteDurationMs = 140, stepMs = 110, amplitude = 0.12)
    }

    private fun playSequence(
        freqs: DoubleArray,
        noteDurationMs: Int,
        stepMs: Int,
        amplitude: Double
    ) {
        scope.launch {
            try {
                val totalMs = stepMs * (freqs.size - 1) + noteDurationMs
                val totalSamples = (SAMPLE_RATE * totalMs / 1000.0).toInt()
                val buffer = ShortArray(totalSamples)

                freqs.forEachIndexed { idx, freq ->
                    val startSample = (SAMPLE_RATE * (idx * stepMs) / 1000.0).toInt()
                    val noteSamples = (SAMPLE_RATE * noteDurationMs / 1000.0).toInt()
                    for (i in 0 until noteSamples) {
                        val pos = startSample + i
                        if (pos >= totalSamples) break
                        val t = i.toDouble() / SAMPLE_RATE
                        val attack = (i.toDouble() / (SAMPLE_RATE * 0.015)).coerceAtMost(1.0)
                        val decay = exp(-t * 8.5)
                        val sample = sin(2.0 * PI * freq * t) * attack * decay * amplitude
                        val mixed = buffer[pos] + (sample * Short.MAX_VALUE).toInt()
                        buffer[pos] = mixed.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                    }
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(buffer, 0, buffer.size)
                track.play()
                Thread.sleep((totalMs + 60).toLong())
                track.release()
            } catch (_: Exception) {
                // Fail silently on restricted devices
            }
        }
    }
}
