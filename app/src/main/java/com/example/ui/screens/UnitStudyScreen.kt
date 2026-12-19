package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumData
import com.example.data.JlptLevel
import com.example.data.ProgressSnapshot
import com.example.data.UnitCategory
import com.example.ui.components.EditorialCard
import com.example.ui.components.PillTag
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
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
fun UnitStudyScreen(
    level: JlptLevel,
    category: UnitCategory,
    unitNumber: Int,
    progress: ProgressSnapshot,
    onBack: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenQuiz: () -> Unit = {},
    onOpenMatch: () -> Unit = {},
    onOpenScramble: () -> Unit = {},
    onToggleMemorized: (String) -> Unit,
    onSpeak: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    var showFurigana by remember { mutableStateOf(true) }
    val vocabItems = remember(level, unitNumber) {
        CurriculumData.vocabFor(level, unitNumber)
    }
    val grammarItems = remember(level, unitNumber) {
        CurriculumData.grammarFor(level, unitNumber)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "${category.label} ${level.code} · Unit $unitNumber",
            subtitle = "Ketuk ikon suara untuk mendengar pelafalan ja-JP",
            onBack = onBack,
            trailing = {
                if (category == UnitCategory.VOCAB) {
                    IconButton(onClick = onOpenFlashcards) {
                        Icon(
                            imageVector = Icons.Filled.Style,
                            contentDescription = "Buka flashcard",
                            tint = VermilionRed
                        )
                    }
                }
            }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tampilkan Furigana",
                style = MaterialTheme.typography.titleSmall,
                color = BodyCharcoal
            )
            Switch(
                checked = showFurigana,
                onCheckedChange = { showFurigana = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = CreamSurface,
                    checkedTrackColor = VermilionRed,
                    uncheckedThumbColor = InkBlack,
                    uncheckedTrackColor = HairlineWarm
                )
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (category == UnitCategory.VOCAB) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        PrimaryPillButton(
                            text = "Latihan Flashcard Unit $unitNumber (${vocabItems.size} kartu)",
                            onClick = onOpenFlashcards,
                            enabled = vocabItems.isNotEmpty(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("unit_open_flashcards")
                        )
                        if (vocabItems.isNotEmpty()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SecondaryOutlinePillButton(
                                    text = "Kuis Unit $unitNumber",
                                    onClick = onOpenQuiz,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("unit_open_quiz")
                                )
                                SecondaryOutlinePillButton(
                                    text = "Cocokkan",
                                    onClick = onOpenMatch,
                                    modifier = Modifier
                                        .weight(0.85f)
                                        .testTag("unit_open_match")
                                )
                                SecondaryOutlinePillButton(
                                    text = "Susun",
                                    onClick = onOpenScramble,
                                    modifier = Modifier
                                        .weight(0.75f)
                                        .testTag("unit_open_scramble")
                                )
                            }
                        }
                    }
                }

                items(vocabItems, key = { it.id }) { item ->
                    val memorized = item.id in progress.memorizedIds
                    EditorialCard(
                        containerColor = if (memorized) MatchaSoft.copy(alpha = 0.55f) else CreamSurface,
                        borderColor = if (memorized) MatchaGreen.copy(alpha = 0.4f) else HairlineWarm
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    if (showFurigana && item.furigana != item.word) {
                                        Text(
                                            text = item.furigana,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = VermilionRed
                                        )
                                    }
                                    Text(
                                        text = item.word,
                                        fontFamily = JapaneseSerifFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 26.sp,
                                        color = InkBlack
                                    )
                                    Text(
                                        text = "${item.romaji} · ${item.meaning}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = BodyCharcoal
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    PillTag(
                                        text = item.partOfSpeech,
                                        containerColor = CreamIvory,
                                        contentColor = MutedStone
                                    )
                                }
                                IconButton(
                                    onClick = { onSpeak(item.word) },
                                    modifier = Modifier.testTag("speak_vocab_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Dengar kata",
                                        tint = VermilionRed
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleMemorized(item.id) },
                                    modifier = Modifier.testTag("memorize_vocab_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = if (memorized) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                        contentDescription = "Tandai sudah hafal",
                                        tint = if (memorized) MatchaGreen else MutedStone
                                    )
                                }
                            }
                            Spacer(Modifier.height(10.dp))
                            HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
                            Spacer(Modifier.height(10.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onSpeak(item.exampleJp) }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (showFurigana) item.exampleFurigana else item.exampleJp,
                                        fontFamily = JapaneseSerifFontFamily,
                                        fontSize = 14.5.sp,
                                        color = InkBlack
                                    )
                                    Text(
                                        text = item.exampleId,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MutedStone
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(VermilionSoft),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Putar contoh kalimat",
                                        tint = VermilionRed,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                items(grammarItems, key = { it.id }) { g ->
                    val memorized = g.id in progress.memorizedIds
                    EditorialCard(
                        containerColor = if (memorized) MatchaSoft.copy(alpha = 0.55f) else CreamSurface,
                        borderColor = if (memorized) MatchaGreen.copy(alpha = 0.4f) else HairlineWarm
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    PillTag(text = g.level.code)
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = g.pattern,
                                        fontFamily = JapaneseSerifFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 22.sp,
                                        color = InkBlack
                                    )
                                    Text(
                                        text = g.meaning,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = VermilionRed
                                    )
                                }
                                IconButton(onClick = { onToggleMemorized(g.id) }) {
                                    Icon(
                                        imageVector = if (memorized) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                        contentDescription = "Tandai pola hafal",
                                        tint = if (memorized) MatchaGreen else MutedStone
                                    )
                                }
                            }
                            Spacer(Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(CreamIvory)
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = "Pola: ${g.formula}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = InkBlack
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = g.note,
                                style = MaterialTheme.typography.bodySmall,
                                color = BodyCharcoal
                            )
                            Spacer(Modifier.height(10.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onSpeak(g.exampleJp) }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (showFurigana) g.exampleFurigana else g.exampleJp,
                                        fontFamily = JapaneseSerifFontFamily,
                                        fontSize = 15.sp,
                                        color = InkBlack
                                    )
                                    Text(
                                        text = g.exampleId,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MutedStone
                                    )
                                }
                                IconButton(onClick = { onSpeak(g.exampleJp) }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Dengar contoh",
                                        tint = VermilionRed
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
