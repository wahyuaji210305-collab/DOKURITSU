package com.example.core

import android.content.Context
import android.content.SharedPreferences
import com.example.data.ProgressSnapshot
import com.example.data.QuizAttempt
import com.example.data.SavedDictEntry
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProgressStore(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): ProgressSnapshot {
        val raw = prefs.getString(KEY_JSON, null) ?: return ProgressSnapshot()
        return runCatching { fromJson(raw) }.getOrDefault(ProgressSnapshot())
    }

    fun save(snapshot: ProgressSnapshot) {
        prefs.edit().putString(KEY_JSON, toJson(snapshot)).apply()
    }

    fun exportJson(snapshot: ProgressSnapshot): String = toJson(snapshot, pretty = true)

    fun importJson(rawJson: String): Result<ProgressSnapshot> = runCatching {
        val parsed = fromJson(rawJson)
        save(parsed)
        parsed
    }

    fun todayIso(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    fun computeUpdatedStreak(currentStreak: Int, lastDate: String): Pair<Int, String> {
        val today = todayIso()
        if (lastDate == today) return currentStreak.coerceAtLeast(1) to today
        if (lastDate.isBlank()) return 1 to today

        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val lastMillis = runCatching { sdf.parse(lastDate)?.time }.getOrNull() ?: return 1 to today
        val todayMillis = runCatching { sdf.parse(today)?.time }.getOrNull() ?: return 1 to today
        val diffDays = ((todayMillis - lastMillis) / 86_400_000L).toInt()
        return when (diffDays) {
            1 -> (currentStreak + 1) to today
            0 -> currentStreak.coerceAtLeast(1) to today
            else -> 1 to today
        }
    }

    private fun toJson(snapshot: ProgressSnapshot, pretty: Boolean = false): String {
        val root = JSONObject()
        root.put("app", "DOKURITSU")
        root.put("schemaVersion", 1)
        root.put("streakDays", snapshot.streakDays)
        root.put("lastStudyDate", snapshot.lastStudyDate)
        root.put("totalFocusMinutes", snapshot.totalFocusMinutes)
        root.put("completedPomodoros", snapshot.completedPomodoros)
        root.put("hasFullAccess", snapshot.hasFullAccess)

        val memArr = JSONArray()
        snapshot.memorizedIds.sorted().forEach { memArr.put(it) }
        root.put("memorizedIds", memArr)

        val quizArr = JSONArray()
        snapshot.quizHistory.take(5).forEach { q ->
            quizArr.put(
                JSONObject().apply {
                    put("id", q.id)
                    put("title", q.title)
                    put("levelCode", q.levelCode)
                    put("score", q.score)
                    put("total", q.total)
                    put("timestampMillis", q.timestampMillis)
                }
            )
        }
        root.put("quizHistory", quizArr)

        val dictArr = JSONArray()
        snapshot.savedDictionary.forEach { d ->
            dictArr.put(
                JSONObject().apply {
                    put("word", d.word)
                    put("furigana", d.furigana)
                    put("romaji", d.romaji)
                    put("meaning", d.meaning)
                    put("savedAtMillis", d.savedAtMillis)
                }
            )
        }
        root.put("savedDictionary", dictArr)

        return if (pretty) root.toString(2) else root.toString()
    }

    private fun fromJson(raw: String): ProgressSnapshot {
        val root = JSONObject(raw)
        val memSet = mutableSetOf<String>()
        val memArr = root.optJSONArray("memorizedIds")
        if (memArr != null) {
            for (i in 0 until memArr.length()) {
                val id = memArr.optString(i)
                if (id.isNotBlank()) memSet.add(id)
            }
        }

        val quizList = mutableListOf<QuizAttempt>()
        val quizArr = root.optJSONArray("quizHistory")
        if (quizArr != null) {
            for (i in 0 until quizArr.length()) {
                val obj = quizArr.optJSONObject(i) ?: continue
                quizList.add(
                    QuizAttempt(
                        id = obj.optString("id", "q_$i"),
                        title = obj.optString("title", "Kuis"),
                        levelCode = obj.optString("levelCode", "N5"),
                        score = obj.optInt("score", 0),
                        total = obj.optInt("total", 1).coerceAtLeast(1),
                        timestampMillis = obj.optLong("timestampMillis", 0L)
                    )
                )
            }
        }

        val dictList = mutableListOf<SavedDictEntry>()
        val dictArr = root.optJSONArray("savedDictionary")
        if (dictArr != null) {
            for (i in 0 until dictArr.length()) {
                val obj = dictArr.optJSONObject(i) ?: continue
                val word = obj.optString("word")
                if (word.isNotBlank()) {
                    dictList.add(
                        SavedDictEntry(
                            word = word,
                            furigana = obj.optString("furigana"),
                            romaji = obj.optString("romaji"),
                            meaning = obj.optString("meaning"),
                            savedAtMillis = obj.optLong("savedAtMillis", 0L)
                        )
                    )
                }
            }
        }

        return ProgressSnapshot(
            memorizedIds = memSet,
            quizHistory = quizList.take(5),
            savedDictionary = dictList,
            streakDays = root.optInt("streakDays", 0),
            lastStudyDate = root.optString("lastStudyDate", ""),
            totalFocusMinutes = root.optInt("totalFocusMinutes", 0),
            completedPomodoros = root.optInt("completedPomodoros", 0),
            hasFullAccess = root.optBoolean("hasFullAccess", false)
        )
    }

    companion object {
        private const val PREFS_NAME = "dokuritsu_local_progress"
        private const val KEY_JSON = "progress_snapshot_v1"
    }
}
