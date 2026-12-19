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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.data.DokkaiAndMatomeData
import com.example.data.JlptLevel
import com.example.data.QuestionType
import com.example.ui.components.EditorialCard
import com.example.ui.components.HonestProgressBar
import com.example.ui.components.PillTag
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.CreamSurfaceVariant
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.InkBlack
import com.example.ui.theme.JapaneseSerifFontFamily
import com.example.ui.theme.MatchaGreen
import com.example.ui.theme.MatchaSoft
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MatomeQuizScreen(
    level: JlptLevel?,
    unitNumber: Int? = null,
    title: String,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onFinishQuiz: (title: String, levelCode: String, score: Int, total: Int) -> Unit
) {
    BackHandler(onBack = onBack)

    val isUnitScoped = unitNumber != null
    var activeLevelFilter by remember(level, unitNumber) { mutableStateOf(level) }
    val questions = remember(activeLevelFilter, unitNumber) {
        DokkaiAndMatomeData.matomeQuestionsFor(activeLevelFilter, unitNumber)
    }

    var idx by remember(activeLevelFilter, unitNumber) { mutableIntStateOf(0) }
    var score by remember(activeLevelFilter, unitNumber) { mutableIntStateOf(0) }
    var selectedOpt by remember(activeLevelFilter, unitNumber, idx) { mutableStateOf<Int?>(null) }
    val selectedOrder = remember(activeLevelFilter, unitNumber, idx) { mutableStateListOf<Int>() }
    var checked by remember(activeLevelFilter, unitNumber, idx) { mutableStateOf(false) }
    var isCorrect by remember(activeLevelFilter, unitNumber, idx) { mutableStateOf(false) }
    var finished by remember(activeLevelFilter, unitNumber) { mutableStateOf(false) }

    if (questions.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamIvory)
        ) {
            SubScreenTopBar(
                title = title,
                subtitle = "Belum ada soal unik untuk unit ini",
                onBack = onBack
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Belum ada soal unik untuk ${level?.code ?: ""} Unit ${unitNumber ?: "-"}.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = BodyCharcoal,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    val q = questions[idx.coerceIn(questions.indices)]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = title,
            subtitle = if (isUnitScoped) {
                "${level?.code ?: ""} Unit $unitNumber · ${questions.size} soal unik khusus unit ini"
            } else {
                "Standar JFT-Basic bertahap N5 hingga N1 · Terbuka penuh"
            },
            onBack = onBack
        )

        // Level filter strip (only shown in global Matome mode)
        if (!isUnitScoped) {
            val filterOptions: List<JlptLevel?> = listOf(
                null, JlptLevel.N5, JlptLevel.N4, JlptLevel.N3, JlptLevel.N2, JlptLevel.N1
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filterOptions) { lv ->
                    val selected = activeLevelFilter == lv
                    val count = if (lv == null) DokkaiAndMatomeData.matomeQuestions.size
                    else DokkaiAndMatomeData.matomeQuestions.count { it.level == lv }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (selected) InkBlack else CreamSurface)
                            .border(BorderStroke(1.dp, if (selected) InkBlack else HairlineWarm), CircleShape)
                            .clickable { activeLevelFilter = lv }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "${lv?.code ?: "Semua"} ($count)",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (selected) CreamSurface else InkBlack
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (finished) {
                val pct = (score * 100) / questions.size.coerceAtLeast(1)
                EditorialCard(containerColor = if (pct >= 60) MatchaSoft else VermilionSoft) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        SectionKicker(
                            "HASIL MATOME NO MONDAI",
                            color = if (pct >= 60) MatchaGreen else VermilionRed
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "$score / ${questions.size} ($pct%)",
                            style = MaterialTheme.typography.displaySmall,
                            color = InkBlack
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = if (pct >= 80) {
                                "Luar biasa! Pemahaman Anda sangat mantap."
                            } else if (pct >= 60) {
                                "Bagus! Ulangi beberapa soal untuk hasil maksimal."
                            } else {
                                "Jangan menyerah! Pelajari pembahasan lalu coba lagi."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Skor tersimpan ke riwayat 5 percobaan terakhir di Profil.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(18.dp))
                        PrimaryPillButton(
                            text = "Selesai",
                            onClick = onBack,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Soal ${idx + 1} / ${questions.size}", style = MaterialTheme.typography.titleSmall)
                    PillTag(text = "${q.level.code} · ${q.type.label}")
                }
                HonestProgressBar(progress = (idx + 1).toFloat() / questions.size)

                // JFT-Basic difficulty progression label
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(CreamSurfaceVariant)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = q.jftStandardNote,
                        style = MaterialTheme.typography.labelMedium,
                        color = BodyCharcoal
                    )
                }

                EditorialCard {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = q.promptJp,
                                fontFamily = JapaneseSerifFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 21.sp,
                                lineHeight = 30.sp,
                                color = InkBlack,
                                modifier = Modifier.weight(1f)
                            )
                            if (q.type != QuestionType.SENTENCE_ORDER) {
                                IconButton(onClick = { onSpeak(q.promptJp) }) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Dengar soal",
                                        tint = VermilionRed
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = q.promptHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone
                        )
                    }
                }

                if (q.type == QuestionType.SENTENCE_ORDER) {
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
                                .padding(14.dp)
                        ) {
                            Text("Kalimat Anda:", style = MaterialTheme.typography.labelSmall, color = MutedStone)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = if (selectedOrder.isEmpty()) "Ketuk potongan kata sesuai urutan..." else
                                    selectedOrder.joinToString(" ") { q.orderTokens[it] },
                                fontFamily = JapaneseSerifFontFamily,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (selectedOrder.isEmpty()) MutedStone else InkBlack
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        q.orderTokens.forEachIndexed { tIdx, tok ->
                            val used = tIdx in selectedOrder
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (used) CreamIvory else CreamSurface)
                                    .border(
                                        BorderStroke(1.dp, if (used) HairlineWarm else InkBlack.copy(alpha = 0.4f)),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .clickable(enabled = !used && !checked) { selectedOrder.add(tIdx) }
                                    .padding(horizontal = 14.dp, vertical = 12.dp)
                            ) {
                                Text(
                                    text = tok,
                                    fontFamily = JapaneseSerifFontFamily,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (used) MutedStone.copy(alpha = 0.4f) else InkBlack
                                )
                            }
                        }
                    }
                    if (!checked && selectedOrder.isNotEmpty()) {
                        SecondaryOutlinePillButton(
                            text = "Ulangi Urutan",
                            onClick = { selectedOrder.clear() }
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        q.options.forEachIndexed { optIdx, opt ->
                            val isSelected = selectedOpt == optIdx
                            val showRight = checked && optIdx == q.correctIndex
                            val showWrong = checked && isSelected && optIdx != q.correctIndex
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        when {
                                            showRight -> MatchaSoft
                                            showWrong -> VermilionSoft
                                            isSelected -> VermilionSoft.copy(alpha = 0.7f)
                                            else -> CreamSurface
                                        }
                                    )
                                    .border(
                                        BorderStroke(
                                            1.dp,
                                            when {
                                                showRight -> MatchaGreen
                                                showWrong || isSelected -> VermilionRed
                                                else -> HairlineWarm
                                            }
                                        ),
                                        RoundedCornerShape(14.dp)
                                    )
                                    .clickable(enabled = !checked) { selectedOpt = optIdx }
                                    .padding(15.dp)
                                    .testTag("matome_option_$optIdx")
                            ) {
                                Text(
                                    text = "${optIdx + 1}.  $opt",
                                    fontFamily = JapaneseSerifFontFamily,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = when {
                                        showRight -> MatchaGreen
                                        showWrong -> VermilionRed
                                        else -> InkBlack
                                    }
                                )
                            }
                        }
                    }
                }

                if (checked) {
                    EditorialCard(
                        containerColor = if (isCorrect) MatchaSoft else VermilionSoft,
                        borderColor = if (isCorrect) MatchaGreen.copy(alpha = 0.4f) else VermilionRed.copy(alpha = 0.4f)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (isCorrect) "Jawaban Benar!" else "Kurang Tepat",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isCorrect) MatchaGreen else VermilionRed
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Pembahasan: ${q.explanation}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkBlack
                            )
                        }
                    }
                }

                PrimaryPillButton(
                    text = if (!checked) "Cek Jawaban" else if (idx == questions.lastIndex) "Lihat Hasil" else "Soal Selanjutnya",
                    enabled = checked || (if (q.type == QuestionType.SENTENCE_ORDER) selectedOrder.size == q.orderTokens.size else selectedOpt != null),
                    onClick = {
                        if (!checked) {
                            isCorrect = if (q.type == QuestionType.SENTENCE_ORDER) {
                                selectedOrder.toList() == q.correctOrder
                            } else {
                                selectedOpt == q.correctIndex
                            }
                            if (isCorrect) score++
                            checked = true
                        } else if (idx < questions.lastIndex) {
                            idx++
                        } else {
                            onFinishQuiz(
                                title,
                                activeLevelFilter?.code ?: "N5-N1",
                                score,
                                questions.size
                            )
                            finished = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("matome_submit_button")
                )
            }
        }
    }
}
