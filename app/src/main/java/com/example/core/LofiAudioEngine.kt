package com.example.core

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

enum class LofiTrack(val label: String, val description: String) {
    NONE("Sunyi", "Tanpa musik latar"),
    LOFI_RAIN("Hujan Kyoto", "Gemericik hujan lembut hangat"),
    LOFI_CHORD("Lofi Rhodes", "Kord pentatonik Jepang santai"),
    BAMBOO_WIND("Angin Bambu", "Desau angin tenang & drone lembut")
}

class LofiAudioEngine {

    private var playbackJob: Job? = null
    private var activeTrack: LofiTrack = LofiTrack.NONE
    private val scope = CoroutineScope(Dispatchers.Default)

    fun start(track: LofiTrack) {
        if (track == activeTrack && playbackJob?.isActive == true) return
        stop()
        if (track == LofiTrack.NONE) return
        activeTrack = track

        playbackJob = scope.launch {
            val sampleRate = 22050
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(4096)

            val audioTrack = runCatching {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            }.getOrNull() ?: return@launch

            val buffer = ShortArray(2048)
            val rng = Random(42)
            var lastOut = 0.0
            var sampleIndex = 0L

            // Soft Japanese Yo/Hirajoshi-inspired lofi chord frequencies (Hz)
            val chords = listOf(
                doubleArrayOf(220.0, 261.63, 329.63, 392.0), // Am7
                doubleArrayOf(174.61, 220.0, 261.63, 329.63), // Fmaj7
                doubleArrayOf(196.0, 246.94, 293.66, 392.0), // G6
                doubleArrayOf(164.81, 196.0, 246.94, 329.63) // Em7
            )

            runCatching {
                audioTrack.play()
                while (isActive) {
                    for (i in buffer.indices) {
                        val t = sampleIndex.toDouble() / sampleRate
                        val sample = when (track) {
                            LofiTrack.LOFI_RAIN -> {
                                // Warm pink-ish rain filter
                                val white = rng.nextDouble() * 2.0 - 1.0
                                lastOut = 0.94 * lastOut + 0.06 * white
                                val swell = 0.72 + 0.28 * sin(2.0 * PI * 0.08 * t)
                                lastOut * 0.55 * swell
                            }
                            LofiTrack.LOFI_CHORD -> {
                                val chordIdx = ((t / 4.0).toInt()) % chords.size
                                val localT = t % 4.0
                                val env = (1.0 - exp(-localT * 6.0)) * exp(-localT * 0.42)
                                val chord = chords[chordIdx]
                                var sum = 0.0
                                for (freq in chord) {
                                    sum += sin(2.0 * PI * freq * t) * 0.16
                                    sum += sin(2.0 * PI * freq * 2.0 * t) * 0.025
                                }
                                // Subtle vinyl crackle noise
                                val hiss = (rng.nextDouble() * 2.0 - 1.0) * 0.012
                                lastOut = 0.85 * lastOut + 0.15 * hiss
                                (sum * env + lastOut) * 0.48
                            }
                            LofiTrack.BAMBOO_WIND -> {
                                val white = rng.nextDouble() * 2.0 - 1.0
                                lastOut = 0.985 * lastOut + 0.015 * white
                                val breeze = 0.5 + 0.5 * sin(2.0 * PI * 0.11 * t)
                                val drone = sin(2.0 * PI * 146.83 * t) * 0.06 +
                                    sin(2.0 * PI * 220.0 * t) * 0.04
                                lastOut * 0.8 * breeze + drone
                            }
                            LofiTrack.NONE -> 0.0
                        }
                        buffer[i] = (sample.coerceIn(-0.9, 0.9) * 20000).toInt().toShort()
                        sampleIndex++
                    }
                    audioTrack.write(buffer, 0, buffer.size)
                }
            }
            runCatching {
                audioTrack.stop()
                audioTrack.release()
            }
        }
    }

    fun stop() {
        activeTrack = LofiTrack.NONE
        playbackJob?.cancel()
        playbackJob = null
    }
}
