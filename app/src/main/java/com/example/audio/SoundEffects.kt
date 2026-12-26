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
import kotlin.random.Random

/**
 * Khalifa World 4.0 Procedural Audio & Nature Ambience Engine.
 * - Warm multi-harmonic acoustic synthesis (fundamental + soft overtones + natural pluck envelope).
 * - Optional nature-only ambient soundscape (gentle breeze & soft oasis stream) — OFF by default
 *   to respect differing family audio preferences.
 * - Zero paid audio files, zero background music loops, zero religious recitation as SFX.
 */
object SoundEffects {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private const val SAMPLE_RATE = 22050

    @Volatile
    private var ambientTrack: AudioTrack? = null
    @Volatile
    private var ambientRunning = false

    fun playMissionChime(enabled: Boolean) {
        if (!enabled) return
        // Warm acoustic pentatonic ascending chime: C5, E5, G5, C6
        playSequence(doubleArrayOf(523.25, 659.25, 783.99, 1046.5), noteDurationMs = 190, stepMs = 95, amplitude = 0.22, harmonicMix = 0.24)
    }

    fun playLevelUpFanfare(enabled: Boolean) {
        if (!enabled) return
        // Celebratory warm fifths & octave: D5, F#5, A5, D6
        playSequence(doubleArrayOf(587.33, 739.99, 880.0, 1174.66), noteDurationMs = 240, stepMs = 105, amplitude = 0.24, harmonicMix = 0.28)
    }

    fun playUpgradeFanfare(enabled: Boolean) {
        if (!enabled) return
        // Crisp craftsmanship chord: E5, G#5, B5
        playSequence(doubleArrayOf(659.25, 830.61, 987.77), noteDurationMs = 180, stepMs = 75, amplitude = 0.20, harmonicMix = 0.26)
    }

    fun playChestUnlock(enabled: Boolean) {
        if (!enabled) return
        // Shimmering treasure discovery motif
        playSequence(doubleArrayOf(523.25, 659.25, 783.99, 987.77, 1318.51), noteDurationMs = 160, stepMs = 68, amplitude = 0.20, harmonicMix = 0.30)
    }

    fun playBuildThud(enabled: Boolean) {
        if (!enabled) return
        // Warm wooden/sandstone placement thump + soft chime
        playSequence(doubleArrayOf(165.0, 220.0, 440.0), noteDurationMs = 110, stepMs = 34, amplitude = 0.20, harmonicMix = 0.15)
    }

    fun playFootstep(enabled: Boolean) {
        if (!enabled) return
        val pitch = 190.0 + Random.nextDouble(-18.0, 22.0)
        playSequence(doubleArrayOf(pitch), noteDurationMs = 42, stepMs = 42, amplitude = 0.06, harmonicMix = 0.10)
    }

    fun playTapPop(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(587.33, 783.99), noteDurationMs = 78, stepMs = 36, amplitude = 0.14, harmonicMix = 0.20)
    }

    fun playWaterDrop(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(440.0, 659.25, 880.0), noteDurationMs = 105, stepMs = 48, amplitude = 0.16, harmonicMix = 0.18)
    }

    fun playCoinClink(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(987.77, 1318.51), noteDurationMs = 120, stepMs = 56, amplitude = 0.16, harmonicMix = 0.32)
    }

    fun playGentleHint(enabled: Boolean) {
        if (!enabled) return
        playSequence(doubleArrayOf(392.0, 440.0), noteDurationMs = 150, stepMs = 110, amplitude = 0.12, harmonicMix = 0.16)
    }

    /**
     * Starts or stops the culturally neutral nature-only ambient soundscape
     * (soft oasis breeze + gentle brook murmur, zero music loops).
     */
    fun syncAmbient(enabled: Boolean) {
        if (enabled && !ambientRunning) {
            startAmbient()
        } else if (!enabled && ambientRunning) {
            stopAmbient()
        }
    }

    private fun startAmbient() {
        ambientRunning = true
        scope.launch {
            try {
                // Generate a seamless 4-second filtered pink-noise breeze + gentle brook ripple loop
                val durationSec = 4
                val totalSamples = SAMPLE_RATE * durationSec
                val buffer = ShortArray(totalSamples)
                var lp1 = 0.0
                var lp2 = 0.0
                val rng = Random(4042)
                for (i in 0 until totalSamples) {
                    val white = rng.nextDouble(-1.0, 1.0)
                    lp1 += 0.035 * (white - lp1)
                    lp2 += 0.018 * (lp1 - lp2)
                    val t = i.toDouble() / SAMPLE_RATE
                    // Seamless cyclic wind swell (period = 4s)
                    val swell = 0.55 + 0.45 * sin(2.0 * PI * t / durationSec)
                    // Soft sparkling brook modulation
                    val brook = sin(2.0 * PI * 320.0 * t) * 0.004 * (0.5 + 0.5 * sin(2.0 * PI * 1.5 * t))
                    // Smooth crossfade at loop boundaries
                    val edgeFade = when {
                        i < 1200 -> i / 1200.0
                        i > totalSamples - 1200 -> (totalSamples - i) / 1200.0
                        else -> 1.0
                    }
                    val sample = ((lp2 * 0.18 * swell) + brook) * edgeFade
                    buffer[i] = (sample * Short.MAX_VALUE).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }

                if (!ambientRunning) return@launch
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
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
                track.setLoopPoints(0, totalSamples, -1)
                ambientTrack = track
                if (ambientRunning) {
                    track.play()
                } else {
                    track.release()
                }
            } catch (_: Exception) {
                ambientRunning = false
            }
        }
    }

    fun stopAmbient() {
        ambientRunning = false
        try {
            ambientTrack?.let { t ->
                if (t.playState == AudioTrack.PLAYSTATE_PLAYING) {
                    t.stop()
                }
                t.release()
            }
        } catch (_: Exception) {
        } finally {
            ambientTrack = null
        }
    }

    private fun playSequence(
        freqs: DoubleArray,
        noteDurationMs: Int,
        stepMs: Int,
        amplitude: Double,
        harmonicMix: Double = 0.22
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
                        val attack = (i.toDouble() / (SAMPLE_RATE * 0.012)).coerceAtMost(1.0)
                        val decay = exp(-t * 7.8)
                        val fund = sin(2.0 * PI * freq * t)
                        val overtone2 = sin(2.0 * PI * freq * 2.0 * t) * harmonicMix * exp(-t * 14.0)
                        val overtone3 = sin(2.0 * PI * freq * 3.0 * t) * (harmonicMix * 0.35) * exp(-t * 20.0)
                        val sample = (fund + overtone2 + overtone3) * attack * decay * amplitude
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
