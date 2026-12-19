package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumData
import com.example.data.JlptLevel
import com.example.ui.components.EditorialCard
import com.example.ui.components.HonestProgressBar
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.InkBlack
import com.example.ui.theme.JapaneseSerifFontFamily
import com.example.ui.theme.MatchaGreen
import com.example.ui.theme.MatchaSoft
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun MatchGameScreen(
    level: JlptLevel,
    unitNumber: Int = 1,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onFinishRound: (score: Int, total: Int) -> Unit
) {
    BackHandler(onBack = onBack)

    var roundSeed by remember(level, unitNumber) { mutableIntStateOf(0) }
    val pool = remember(level, unitNumber, roundSeed) {
        CurriculumData.vocabFor(level, unitNumber).shuffled().take(6)
    }
    val leftWords = remember(pool) { pool.shuffled() }
    val rightMeanings = remember(pool) { pool.shuffled() }

    var selectedWordId by remember(roundSeed) { mutableStateOf<String?>(null) }
    val matchedIds = remember(roundSeed) { mutableStateListOf<String>() }
    var wrongFlash by remember(roundSeed) { mutableStateOf(false) }
    var mistakes by remember(roundSeed) { mutableIntStateOf(0) }
    var roundSaved by remember(roundSeed) { mutableStateOf(false) }

    if (pool.isEmpty()) {
        Column(modifier = Modifier.fillMaxSize().background(CreamIvory)) {
            SubScreenTopBar(
                title = "Cocokkan Kata (${level.code} · Unit $unitNumber)",
                subtitle = "Belum ada kosakata untuk unit ini",
                onBack = onBack
            )
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Text("Belum ada kosakata unik untuk unit ini.", color = BodyCharcoal)
            }
        }
        return
    }

    val isDone = matchedIds.size == pool.size && pool.isNotEmpty()
    if (isDone && !roundSaved) {
        roundSaved = true
        val score = (pool.size - mistakes).coerceAtLeast(1)
        onFinishRound(score, pool.size)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Cocokkan Kata (${level.code} · U$unitNumber)",
            subtitle = "Pasangkan kosakata unik unit ini dengan artinya",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Terpasang: ${matchedIds.size} / ${pool.size}",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    "Salah: $mistakes",
                    style = MaterialTheme.typography.titleSmall,
                    color = if (mistakes > 0) VermilionRed else MutedStone
                )
            }
            HonestProgressBar(progress = matchedIds.size.toFloat() / pool.size.coerceAtLeast(1))

            if (isDone) {
                EditorialCard(containerColor = MatchaSoft) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        SectionKicker("SELESAI", color = MatchaGreen)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Hebat! Semua pasangan cocok",
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Kesalahan: $mistakes kali. Skor tersimpan ke riwayat kuis.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(16.dp))
                        PrimaryPillButton(
                            text = "Main Ronde Baru",
                            onClick = { roundSeed++ },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            } else {
                if (wrongFlash) {
                    Text(
                        "Belum cocok — coba pasangkan dengan arti yang tepat.",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = VermilionRed
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SectionKicker("JEPANG")
                        leftWords.forEach { item ->
                            val matched = item.id in matchedIds
                            val selected = selectedWordId == item.id
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        when {
                                            matched -> MatchaSoft
                                            selected -> VermilionSoft
                                            else -> CreamSurface
                                        }
                                    )
                                    .border(
                                        BorderStroke(
                                            1.dp,
                                            when {
                                                matched -> MatchaGreen.copy(alpha = 0.45f)
                                                selected -> VermilionRed
                                                else -> HairlineWarm
                                            }
                                        ),
                                        RoundedCornerShape(14.dp)
                                    )
                                    .clickable(enabled = !matched) {
                                        onSpeak(item.word)
                                        selectedWordId = item.id
                                        wrongFlash = false
                                    }
                                    .padding(vertical = 14.dp, horizontal = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = item.word,
                                        fontFamily = JapaneseSerifFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = if (matched) MatchaGreen else InkBlack
                                    )
                                    Text(
                                        text = item.furigana,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (matched) MatchaGreen else MutedStone
                                    )
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SectionKicker("ARTI")
                        rightMeanings.forEach { item ->
                            val matched = item.id in matchedIds
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(if (matched) MatchaSoft else CreamSurface)
                                    .border(
                                        BorderStroke(1.dp, if (matched) MatchaGreen.copy(alpha = 0.45f) else HairlineWarm),
                                        RoundedCornerShape(14.dp)
                                    )
                                    .clickable(enabled = !matched && selectedWordId != null) {
                                        if (selectedWordId == item.id) {
                                            matchedIds.add(item.id)
                                            selectedWordId = null
                                            wrongFlash = false
                                        } else {
                                            mistakes++
                                            wrongFlash = true
                                        }
                                    }
                                    .padding(vertical = 20.dp, horizontal = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.meaning,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = if (matched) MatchaGreen else InkBlack,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScrambleGameScreen(
    level: JlptLevel,
    unitNumber: Int = 1,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onFinishRound: (score: Int, total: Int) -> Unit
) {
    BackHandler(onBack = onBack)

    val words = remember(level, unitNumber) {
        CurriculumData.vocabFor(level, unitNumber)
            .filter { it.furigana.length >= 2 }
            .shuffled()
            .take(5)
    }
    var idx by remember(level, unitNumber) { mutableIntStateOf(0) }
    var score by remember(level, unitNumber) { mutableIntStateOf(0) }
    var checked by remember(level, unitNumber) { mutableStateOf(false) }
    var isCorrect by remember(level, unitNumber) { mutableStateOf(false) }
    var finished by remember(level, unitNumber) { mutableStateOf(false) }

    if (words.isEmpty()) {
        Column(modifier = Modifier.fillMaxSize().background(CreamIvory)) {
            SubScreenTopBar(
                title = "Susun Huruf (${level.code} · Unit $unitNumber)",
                subtitle = "Belum ada kosakata untuk unit ini",
                onBack = onBack
            )
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Text("Belum ada kosakata unik untuk unit ini.", color = BodyCharcoal)
            }
        }
        return
    }

    val currentWord = words[idx.coerceIn(words.indices)]
    val chars = remember(currentWord.id) {
        currentWord.furigana.map { it.toString() }.shuffled()
    }
    val chosenIndices = remember(currentWord.id) { mutableStateListOf<Int>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Susun Huruf (${level.code} · U$unitNumber)",
            subtitle = "Rangkai hiragana menjadi kata unik dari unit ini",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (finished) {
                EditorialCard(containerColor = MatchaSoft) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        SectionKicker("HASIL SUSUN HURUF", color = MatchaGreen)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "$score / ${words.size} Benar",
                            style = MaterialTheme.typography.displaySmall,
                            color = InkBlack
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Skor otomatis disimpan ke riwayat kuis terakhir.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(16.dp))
                        PrimaryPillButton(text = "Kembali", onClick = onBack, modifier = Modifier.fillMaxWidth())
                    }
                }
            } else {
                Text(
                    "Soal ${idx + 1} dari ${words.size} · Skor: $score",
                    style = MaterialTheme.typography.titleSmall
                )
                HonestProgressBar(progress = (idx + 1).toFloat() / words.size)

                EditorialCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        SectionKicker("ARTI KATA")
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = currentWord.meaning,
                            style = MaterialTheme.typography.displaySmall,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Petunjuk kanji: ${currentWord.word} (${currentWord.partOfSpeech})",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone
                        )
                    }
                }

                // Answer slot box
                EditorialCard(
                    containerColor = when {
                        !checked -> CreamSurface
                        isCorrect -> MatchaSoft
                        else -> VermilionSoft
                    }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val built = chosenIndices.joinToString("") { chars[it] }
                        Text(
                            text = built.ifEmpty { "Ketuk huruf di bawah..." },
                            fontFamily = JapaneseSerifFontFamily,
                            fontSize = if (built.isEmpty()) 15.sp else 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (built.isEmpty()) MutedStone else InkBlack
                        )
                    }
                }

                // Shuffled character tiles
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    chars.forEachIndexed { cIdx, ch ->
                        val used = cIdx in chosenIndices
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (used) CreamIvory else CreamSurface)
                                .border(
                                    BorderStroke(1.dp, if (used) HairlineWarm.copy(alpha = 0.5f) else InkBlack.copy(alpha = 0.35f)),
                                    RoundedCornerShape(14.dp)
                                )
                                .clickable(enabled = !used && !checked) {
                                    chosenIndices.add(cIdx)
                                }
                                .padding(horizontal = 20.dp, vertical = 14.dp)
                                .testTag("scramble_tile_$cIdx")
                        ) {
                            Text(
                                text = ch,
                                fontFamily = JapaneseSerifFontFamily,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (used) MutedStone.copy(alpha = 0.3f) else InkBlack
                            )
                        }
                    }
                }

                if (checked) {
                    EditorialCard(
                        containerColor = if (isCorrect) MatchaSoft else VermilionSoft
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (isCorrect) "Benar!" else "Jawaban tepat: ${currentWord.furigana} (${currentWord.romaji})",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isCorrect) MatchaGreen else VermilionRed
                            )
                            Text(
                                text = currentWord.exampleJp,
                                fontFamily = JapaneseSerifFontFamily,
                                color = InkBlack
                            )
                        }
                    }
                }

                Spacer(Modifier.weight(1f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SecondaryOutlinePillButton(
                        text = "Reset",
                        onClick = { if (!checked) chosenIndices.clear() },
                        modifier = Modifier.weight(0.6f)
                    )
                    PrimaryPillButton(
                        text = if (!checked) "Periksa" else if (idx == words.lastIndex) "Lihat Skor" else "Soal Berikut",
                        enabled = checked || chosenIndices.size == chars.size,
                        onClick = {
                            if (!checked) {
                                val built = chosenIndices.joinToString("") { chars[it] }
                                isCorrect = built == currentWord.furigana
                                if (isCorrect) score++
                                onSpeak(currentWord.word)
                                checked = true
                            } else if (idx < words.lastIndex) {
                                idx++
                                checked = false
                            } else {
                                onFinishRound(score, words.size)
                                finished = true
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
