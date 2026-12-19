package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.JapaneseTtsEngine
import com.example.core.LofiAudioEngine
import com.example.core.LofiTrack
import com.example.core.ProgressStore
import com.example.data.AppTab
import com.example.data.CurriculumData
import com.example.data.JlptLevel
import com.example.data.KanaData
import com.example.data.KanjiData
import com.example.data.ProgressSnapshot
import com.example.data.QuizAttempt
import com.example.data.SavedDictEntry
import com.example.data.StudyRoute
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class TimerMode(val label: String, val minutes: Int) {
    FOCUS("Fokus", 25),
    SHORT_BREAK("Rehat", 5),
    LONG_BREAK("Istirahat Panjang", 15)
}

data class TimerState(
    val mode: TimerMode = TimerMode.FOCUS,
    val remainingSeconds: Int = TimerMode.FOCUS.minutes * 60,
    val isRunning: Boolean = false,
    val selectedTrack: LofiTrack = LofiTrack.LOFI_CHORD
)

class DokuritsuViewModel(application: Application) : AndroidViewModel(application) {

    private val store = ProgressStore(application)
    val tts = JapaneseTtsEngine(application)
    private val lofiEngine = LofiAudioEngine()

    private val _progress = MutableStateFlow(store.load())
    val progress: StateFlow<ProgressSnapshot> = _progress.asStateFlow()

    private val _activeTab = MutableStateFlow(AppTab.HOME)
    val activeTab: StateFlow<AppTab> = _activeTab.asStateFlow()

    private val _routeStack = MutableStateFlow<List<StudyRoute>>(emptyList())
    val routeStack: StateFlow<List<StudyRoute>> = _routeStack.asStateFlow()

    private val _timerState = MutableStateFlow(TimerState())
    val timerState: StateFlow<TimerState> = _timerState.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    private var timerJob: Job? = null

    fun selectTab(tab: AppTab) {
        _activeTab.value = tab
        _routeStack.value = emptyList()
    }

    fun navigateTo(route: StudyRoute) {
        _routeStack.update { it + route }
    }

    fun navigateBack(): Boolean {
        val current = _routeStack.value
        return if (current.isNotEmpty()) {
            _routeStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    fun speak(japaneseText: String, slow: Boolean = false) {
        tts.speak(japaneseText, slow)
    }

    fun clearMessage() {
        _message.value = null
        tts.clearStatus()
    }

    fun showMessage(text: String) {
        _message.value = text
    }

    fun toggleMemorized(itemId: String) {
        _progress.update { current ->
            val updatedIds = current.memorizedIds.toMutableSet()
            val added = if (itemId in updatedIds) {
                updatedIds.remove(itemId)
                false
            } else {
                updatedIds.add(itemId)
                true
            }
            val (newStreak, newDate) = if (added) {
                store.computeUpdatedStreak(current.streakDays, current.lastStudyDate)
            } else {
                current.streakDays to current.lastStudyDate
            }
            current.copy(
                memorizedIds = updatedIds,
                streakDays = newStreak,
                lastStudyDate = newDate
            ).also { store.save(it) }
        }
    }

    fun markMemorized(itemId: String) {
        _progress.update { current ->
            if (itemId in current.memorizedIds) return@update current
            val (newStreak, newDate) = store.computeUpdatedStreak(current.streakDays, current.lastStudyDate)
            current.copy(
                memorizedIds = current.memorizedIds + itemId,
                streakDays = newStreak,
                lastStudyDate = newDate
            ).also { store.save(it) }
        }
    }

    fun recordQuizAttempt(title: String, levelCode: String, score: Int, total: Int) {
        _progress.update { current ->
            val attempt = QuizAttempt(
                id = "qa_${System.currentTimeMillis()}",
                title = title,
                levelCode = levelCode,
                score = score,
                total = total.coerceAtLeast(1),
                timestampMillis = System.currentTimeMillis()
            )
            val (newStreak, newDate) = store.computeUpdatedStreak(current.streakDays, current.lastStudyDate)
            current.copy(
                quizHistory = (listOf(attempt) + current.quizHistory).take(5),
                streakDays = newStreak,
                lastStudyDate = newDate
            ).also { store.save(it) }
        }
    }

    fun saveToDictionary(word: String, furigana: String, romaji: String, meaning: String) {
        _progress.update { current ->
            val alreadyExists = current.savedDictionary.any { it.word == word }
            if (alreadyExists) {
                showMessage("「$word」 sudah ada di kamus perangkat.")
                return@update current
            }
            val entry = SavedDictEntry(
                word = word,
                furigana = furigana,
                romaji = romaji,
                meaning = meaning,
                savedAtMillis = System.currentTimeMillis()
            )
            showMessage("「$word」 tersimpan di kamus perangkat.")
            current.copy(savedDictionary = listOf(entry) + current.savedDictionary)
                .also { store.save(it) }
        }
    }

    fun removeFromDictionary(word: String) {
        _progress.update { current ->
            current.copy(savedDictionary = current.savedDictionary.filterNot { it.word == word })
                .also { store.save(it) }
        }
    }

    fun unlockFullAccessDemo() {
        _progress.update { current ->
            current.copy(hasFullAccess = true).also { store.save(it) }
        }
        showMessage("Terima kasih banyak! Semua unit, Dokkai, Matome, dan Cheatsheet terbuka seumur hidup.")
    }

    fun resetFullAccessDemo() {
        _progress.update { current ->
            current.copy(hasFullAccess = false).also { store.save(it) }
        }
        showMessage("Mode kembali ke akses gratis.")
    }

    fun exportProgressJson(): String = store.exportJson(_progress.value)

    fun importProgressJson(rawJson: String): Boolean {
        val result = store.importJson(rawJson)
        return result.fold(
            onSuccess = { loaded ->
                _progress.value = loaded
                showMessage("Progres berhasil diimpor (${loaded.memorizedIds.size} item hafal).")
                true
            },
            onFailure = {
                showMessage("File JSON tidak valid atau rusak.")
                false
            }
        )
    }

    fun resetAllProgress() {
        val empty = ProgressSnapshot()
        store.save(empty)
        _progress.value = empty
        showMessage("Seluruh progres lokal telah diatur ulang.")
    }

    fun memorizedCountForLevel(level: JlptLevel): Int {
        val mem = _progress.value.memorizedIds
        return when (level) {
            JlptLevel.KANA -> KanaData.allKana.count { it.id in mem }
            else -> {
                val v = CurriculumData.allVocab.count { it.level == level && it.id in mem }
                val g = CurriculumData.allGrammar.count { it.level == level && it.id in mem }
                val k = KanjiData.kanjiList.count { it.level == level && it.id in mem }
                v + g + k
            }
        }
    }

    // Pomodoro Focus Timer controls
    fun setTimerMode(mode: TimerMode) {
        pauseTimer()
        _timerState.update {
            it.copy(mode = mode, remainingSeconds = mode.minutes * 60, isRunning = false)
        }
    }

    fun selectLofiTrack(track: LofiTrack) {
        _timerState.update { it.copy(selectedTrack = track) }
        if (_timerState.value.isRunning) {
            lofiEngine.start(track)
        }
    }

    fun toggleTimer() {
        if (_timerState.value.isRunning) {
            pauseTimer()
        } else {
            startTimer()
        }
    }

    private fun startTimer() {
        val track = _timerState.value.selectedTrack
        if (track != LofiTrack.NONE) {
            lofiEngine.start(track)
        }
        _timerState.update { it.copy(isRunning = true) }
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _timerState.value
                if (!current.isRunning) break
                if (current.remainingSeconds > 1) {
                    _timerState.update { it.copy(remainingSeconds = it.remainingSeconds - 1) }
                } else {
                    // Session completed!
                    lofiEngine.stop()
                    val finishedMode = current.mode
                    if (finishedMode == TimerMode.FOCUS) {
                        _progress.update { p ->
                            val (st, dt) = store.computeUpdatedStreak(p.streakDays, p.lastStudyDate)
                            p.copy(
                                totalFocusMinutes = p.totalFocusMinutes + finishedMode.minutes,
                                completedPomodoros = p.completedPomodoros + 1,
                                streakDays = st,
                                lastStudyDate = dt
                            ).also { store.save(it) }
                        }
                        showMessage("Sesi fokus selesai! Istirahat sejenak sebelum lanjut.")
                    } else {
                        showMessage("Waktu istirahat selesai! Siap belajar kembali?")
                    }
                    _timerState.update {
                        it.copy(
                            isRunning = false,
                            remainingSeconds = finishedMode.minutes * 60
                        )
                    }
                    break
                }
            }
        }
    }

    fun pauseTimer() {
        timerJob?.cancel()
        timerJob = null
        lofiEngine.stop()
        _timerState.update { it.copy(isRunning = false) }
    }

    fun resetTimer() {
        pauseTimer()
        _timerState.update { it.copy(remainingSeconds = it.mode.minutes * 60) }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        lofiEngine.stop()
        tts.shutdown()
    }
}
