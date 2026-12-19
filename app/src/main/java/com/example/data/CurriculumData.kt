package com.example.data

object CurriculumData {

    // 220 strictly unique vocab items across 11 distinct units (20 items per unit, zero overlap)
    val allVocab: List<VocabItem> by lazy { VocabN5N4Data.all + VocabN3N2N1Data.all }

    // 35 strictly unique grammar rules across 7 distinct units (5 rules per unit, zero overlap)
    val allGrammar: List<GrammarItem> by lazy { GrammarAndUnitQuizData.allGrammar }

    // Strict unit lookup — NEVER falls back to Unit 1 or another level
    fun vocabFor(level: JlptLevel, unit: Int? = null): List<VocabItem> =
        allVocab.filter { it.level == level && (unit == null || it.unit == unit) }

    // Strict unit lookup — NEVER falls back to Unit 1 or another level
    fun grammarFor(level: JlptLevel, unit: Int? = null): List<GrammarItem> =
        allGrammar.filter { it.level == level && (unit == null || it.unit == unit) }

    fun availableVocabUnitsFor(level: JlptLevel): List<Int> =
        allVocab.filter { it.level == level }.map { it.unit }.distinct().sorted()

    fun availableGrammarUnitsFor(level: JlptLevel): List<Int> =
        allGrammar.filter { it.level == level }.map { it.unit }.distinct().sorted()

    // ALL units are 100% open & free from the start — zero locks anywhere!
    // Only lists units that possess their own unique non-overlapping dataset.
    fun buildUnitsForLevel(level: JlptLevel): List<StudyUnitInfo> {
        if (level == JlptLevel.KANA) {
            return listOf(
                StudyUnitInfo("kana_h_1", level, UnitCategory.VOCAB, 1, "Hiragana Gojuon", 46, true),
                StudyUnitInfo("kana_h_2", level, UnitCategory.VOCAB, 2, "Hiragana Dakuten", 25, true),
                StudyUnitInfo("kana_h_3", level, UnitCategory.VOCAB, 3, "Hiragana Yoon", 33, true),
                StudyUnitInfo("kana_k_1", level, UnitCategory.VOCAB, 4, "Katakana Gojuon", 46, true),
                StudyUnitInfo("kana_k_2", level, UnitCategory.VOCAB, 5, "Katakana Dakuten", 25, true),
                StudyUnitInfo("kana_k_3", level, UnitCategory.VOCAB, 6, "Katakana Yoon", 33, true)
            )
        }
        val list = mutableListOf<StudyUnitInfo>()
        availableVocabUnitsFor(level).forEach { u ->
            val count = vocabFor(level, u).size
            list += StudyUnitInfo(
                id = "${level.id}_vocab_$u",
                level = level,
                category = UnitCategory.VOCAB,
                unitNumber = u,
                title = "Kosakata Unit $u",
                itemCount = count,
                hasFullContent = true
            )
        }
        KanjiData.availableUnitsFor(level).forEach { u ->
            val count = KanjiData.kanjiFor(level, u).size
            list += StudyUnitInfo(
                id = "${level.id}_kanji_$u",
                level = level,
                category = UnitCategory.KANJI,
                unitNumber = u,
                title = "Kanji Unit $u",
                itemCount = count,
                hasFullContent = true
            )
        }
        availableGrammarUnitsFor(level).forEach { u ->
            val count = grammarFor(level, u).size
            list += StudyUnitInfo(
                id = "${level.id}_grammar_$u",
                level = level,
                category = UnitCategory.GRAMMAR,
                unitNumber = u,
                title = "Tata Bahasa Unit $u",
                itemCount = count,
                hasFullContent = true
            )
        }
        return list
    }
}
