package com.example.core

import android.content.Context
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class JapaneseTtsEngine(context: Context) {

    private var tts: TextToSpeech? = null
    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _statusNote = MutableStateFlow<String?>(null)
    val statusNote: StateFlow<String?> = _statusNote.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale.JAPAN)
                val ready = res != TextToSpeech.LANG_MISSING_DATA &&
                    res != TextToSpeech.LANG_NOT_SUPPORTED
                _isReady.value = ready
                if (!ready) {
                    _statusNote.value = "Suara ja-JP belum terpasang di perangkat; gunakan pengaturan TTS sistem."
                }
                tts?.setSpeechRate(0.88f)
            } else {
                _isReady.value = false
                _statusNote.value = "Mesin suara perangkat tidak tersedia."
            }
        }
    }

    fun speak(japaneseText: String, slow: Boolean = false) {
        val engine = tts ?: return
        val clean = japaneseText.replace("【", "").replace("】", "").trim()
        if (clean.isEmpty()) return
        if (!_isReady.value) {
            _statusNote.value = "Pastikan paket suara Bahasa Jepang (ja-JP) aktif di pengaturan perangkat."
            return
        }
        engine.setSpeechRate(if (slow) 0.65f else 0.90f)
        engine.speak(clean, TextToSpeech.QUEUE_FLUSH, null, "dokuritsu_${System.nanoTime()}")
    }

    fun stop() {
        tts?.stop()
    }

    fun clearStatus() {
        _statusNote.value = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
