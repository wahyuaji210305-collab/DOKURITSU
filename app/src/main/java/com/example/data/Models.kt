package com.example.data

enum class JlptLevel(
    val id: String,
    val code: String,
    val title: String,
    val subtitle: String,
    val routePath: String,
    val jftDescription: String,
    val totalItems: Int,
    val vocabUnits: Int,
    val kanjiUnits: Int,
    val grammarUnits: Int
) {
    KANA(
        id = "kana",
        code = "かな",
        title = "Hiragana & Katakana",
        subtitle = "Fondasi",
        routePath = "/dashboard/kana",
        jftDescription = "Seluruh huruf dasar, dakuten, handakuten, dan yoon",
        totalItems = 208,
        vocabUnits = 11,
        kanjiUnits = 0,
        grammarUnits = 0
    ),
    N5(
        id = "n5",
        code = "N5",
        title = "N5 - Pemula",
        subtitle = "Dasar",
        routePath = "/dashboard/n5",
        jftDescription = "Mengikuti standar JFT-Basic level paling dasar",
        totalItems = 804,
        vocabUnits = 27,
        kanjiUnits = 6,
        grammarUnits = 10
    ),
    N4(
        id = "n4",
        code = "N4",
        title = "N4 - Pra-Menengah",
        subtitle = "Lanjutan",
        routePath = "/dashboard/n4",
        jftDescription = "Mengikuti standar JFT-Basic, naik satu tingkat dari N5",
        totalItems = 859,
        vocabUnits = 28,
        kanjiUnits = 8,
        grammarUnits = 10
    ),
    N3(
        id = "n3",
        code = "N3",
        title = "N3 - Menengah",
        subtitle = "Pro",
        routePath = "/dashboard/n3",
        jftDescription = "Mengikuti standar JFT-Basic, naik satu tingkat dari N4",
        totalItems = 2266,
        vocabUnits = 75,
        kanjiUnits = 18,
        grammarUnits = 27
    ),
    N2(
        id = "n2",
        code = "N2",
        title = "N2 - Menengah Atas",
        subtitle = "Bisnis",
        routePath = "/dashboard/n2",
        jftDescription = "Mengikuti standar JFT-Basic, naik satu tingkat dari N3",
        totalItems = 2179,
        vocabUnits = 72,
        kanjiUnits = 19,
        grammarUnits = 24
    ),
    N1(
        id = "n1",
        code = "N1",
        title = "N1 - Mahir",
        subtitle = "Native",
        routePath = "/dashboard/n1",
        jftDescription = "Mengikuti standar JFT-Basic level tertinggi",
        totalItems = 2089,
        vocabUnits = 68,
        kanjiUnits = 22,
        grammarUnits = 20
    )
}

enum class UnitCategory(val label: String, val defaultSize: Int) {
    VOCAB("Kosakata", 20),
    KANJI("Kanji", 20),
    GRAMMAR("Tata Bahasa", 15)
}

enum class KanaScript(val label: String) {
    HIRAGANA("Hiragana"),
    KATAKANA("Katakana")
}

enum class KanaGroup(val label: String) {
    GOJUON("Gojuon"),
    DAKUTEN("Dakuten"),
    YOON("Yoon")
}

data class KanaItem(
    val id: String,
    val script: KanaScript,
    val group: KanaGroup,
    val char: String,
    val romaji: String,
    val row: String,
    val exampleWord: String,
    val exampleReading: String,
    val exampleMeaning: String
)

data class VocabItem(
    val id: String,
    val level: JlptLevel,
    val unit: Int,
    val word: String,
    val furigana: String,
    val romaji: String,
    val meaning: String,
    val exampleJp: String,
    val exampleFurigana: String,
    val exampleId: String,
    val partOfSpeech: String
)

data class GrammarItem(
    val id: String,
    val level: JlptLevel,
    val unit: Int,
    val pattern: String,
    val reading: String,
    val meaning: String,
    val formula: String,
    val note: String,
    val exampleJp: String,
    val exampleFurigana: String,
    val exampleId: String
)

data class StrokePt(val x: Float, val y: Float)

data class KanjiStroke(val points: List<StrokePt>)

enum class MinnaVolume(val label: String) {
    MINNA_1("Minna I"),
    MINNA_2("Minna II")
}

data class KanjiItem(
    val id: String,
    val level: JlptLevel,
    val unit: Int,
    val minnaVolume: MinnaVolume,
    val minnaChapter: Int,
    val char: String,
    val meaning: String,
    val onyomi: String,
    val kunyomi: String,
    val romaji: String,
    val strokeCount: Int,
    val mnemonic: String,
    val exampleWord: String,
    val exampleReading: String,
    val exampleMeaning: String,
    val strokes: List<KanjiStroke>
)

data class DokkaiToken(
    val text: String,
    val furigana: String? = null,
    val isLookupWord: Boolean = false,
    val romaji: String = "",
    val meaning: String = "",
    val note: String = ""
)

data class DokkaiPassage(
    val id: String,
    val level: JlptLevel,
    val title: String,
    val subtitle: String,
    val minutesRead: Int,
    val tokens: List<DokkaiToken>,
    val fullTranslation: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

enum class QuestionType(val label: String) {
    FILL_BLANK("Isi Rumpang"),
    KANJI_READING("Baca Kanji"),
    SENTENCE_ORDER("Susun Kalimat")
}

data class MatomeQuestion(
    val id: String,
    val level: JlptLevel,
    val unit: Int = 1,
    val type: QuestionType,
    val jftStandardNote: String,
    val promptJp: String,
    val promptHint: String,
    val options: List<String>,
    val correctIndex: Int = 0,
    val orderTokens: List<String> = emptyList(),
    val correctOrder: List<Int> = emptyList(),
    val explanation: String
)

data class QuizAttempt(
    val id: String,
    val title: String,
    val levelCode: String,
    val score: Int,
    val total: Int,
    val timestampMillis: Long
)

data class SavedDictEntry(
    val word: String,
    val furigana: String,
    val romaji: String,
    val meaning: String,
    val savedAtMillis: Long
)

data class StudyUnitInfo(
    val id: String,
    val level: JlptLevel,
    val category: UnitCategory,
    val unitNumber: Int,
    val title: String,
    val itemCount: Int,
    val hasFullContent: Boolean
)

data class CheatsheetRow(
    val col1: String,
    val col2: String,
    val col3: String,
    val col4: String = ""
)

data class CheatsheetSection(
    val id: String,
    val title: String,
    val subtitle: String,
    val headers: List<String>,
    val rows: List<CheatsheetRow>,
    val tip: String
)

data class ProgressSnapshot(
    val memorizedIds: Set<String> = emptySet(),
    val quizHistory: List<QuizAttempt> = emptyList(),
    val savedDictionary: List<SavedDictEntry> = emptyList(),
    val streakDays: Int = 0,
    val lastStudyDate: String = "",
    val totalFocusMinutes: Int = 0,
    val completedPomodoros: Int = 0
)

enum class AppTab(val label: String) {
    HOME("Rumah"),
    KANA("Kana"),
    DOKKAI("Dokkai"),
    TIMER("Timer"),
    PROFILE("Profil")
}

sealed interface StudyRoute {
    data class LevelDetail(val level: JlptLevel) : StudyRoute
    data class UnitStudy(val level: JlptLevel, val category: UnitCategory, val unitNumber: Int) : StudyRoute
    data class Flashcards(val level: JlptLevel, val category: UnitCategory, val unitNumber: Int) : StudyRoute
    data class KanjiStudio(
        val initialKanjiId: String? = null,
        val level: JlptLevel? = null,
        val unitNumber: Int? = null
    ) : StudyRoute
    data class MatchGame(val level: JlptLevel, val unitNumber: Int = 1) : StudyRoute
    data class ScrambleGame(val level: JlptLevel, val unitNumber: Int = 1) : StudyRoute
    data class MatomeQuiz(
        val level: JlptLevel? = null,
        val unitNumber: Int? = null,
        val title: String = "Matome no Mondai"
    ) : StudyRoute
    data class DokkaiReader(val passageId: String) : StudyRoute
    data class Cheatsheet(val initialTab: Int = 0) : StudyRoute
}
