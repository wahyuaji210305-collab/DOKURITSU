package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.data.JlptLevel
import com.example.data.ProgressSnapshot
import com.example.data.StudyRoute
import com.example.data.UnitCategory
import com.example.ui.components.EditorialCard
import com.example.ui.components.HonestProgressBar
import com.example.ui.components.PillTag
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.formatIndonesianNumber
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.CreamSurfaceVariant
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MatchaGreen
import com.example.ui.theme.MatchaSoft
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun LevelDetailScreen(
    level: JlptLevel,
    progress: ProgressSnapshot,
    memorizedCount: Int,
    onBack: () -> Unit,
    onNavigate: (StudyRoute) -> Unit
) {
    BackHandler(onBack = onBack)

    val units = remember(level, progress.hasFullAccess) {
        CurriculumData.buildUnitsForLevel(level, progress.hasFullAccess)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "${level.title} (${level.subtitle})",
            subtitle = "${formatIndonesianNumber(level.totalItems)} item · Unit 1 selalu gratis",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                EditorialCard {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                SectionKicker("RINGKASAN LEVEL ${level.code}")
                                Text(
                                    text = "$memorizedCount / ${formatIndonesianNumber(level.totalItems)} hafal",
                                    style = MaterialTheme.typography.headlineSmall
                                )
                            }
                            if (level.badgeLabel != null) {
                                PillTag(text = level.badgeLabel)
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        HonestProgressBar(progress = memorizedCount.toFloat() / level.totalItems)
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = "Alur Belajar: pilih unit → tandai hafal → flashcard → cocokkan → matome.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone
                        )
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PrimaryPillButton(
                                text = "Flashcard U1",
                                onClick = {
                                    onNavigate(StudyRoute.Flashcards(level, UnitCategory.VOCAB, 1))
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("level_flashcard_button")
                            )
                            SecondaryOutlinePillButton(
                                text = "Matome",
                                onClick = {
                                    onNavigate(
                                        StudyRoute.MatomeQuiz(
                                            level = if (level == JlptLevel.N1) null else level,
                                            title = "Matome ${level.code}"
                                        )
                                    )
                                },
                                modifier = Modifier
                                    .weight(0.9f)
                                    .testTag("level_matome_button")
                            )
                        }
                    }
                }
            }

            // Quick Study Mode Pills for this level
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    EditorialCard(
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(StudyRoute.MatchGame(level)) }
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Filled.Extension, contentDescription = null, tint = VermilionRed, modifier = Modifier.size(18.dp))
                            Text("Cocokkan", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                    EditorialCard(
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(StudyRoute.ScrambleGame(level)) }
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Filled.Spellcheck, contentDescription = null, tint = VermilionRed, modifier = Modifier.size(18.dp))
                            Text("Susun Huruf", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }

            item {
                SectionKicker("DAFTAR UNIT (${level.vocabUnits} KOSAKATA · ${level.kanjiUnits} KANJI · ${level.grammarUnits} TATA BAHASA)")
            }

            items(units, key = { it.id }) { unit ->
                val locked = !unit.isUnlocked
                EditorialCard(
                    containerColor = if (locked) CreamSurfaceVariant.copy(alpha = 0.6f) else CreamSurface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("unit_card_${unit.id}"),
                    onClick = {
                        if (locked) {
                            onNavigate(StudyRoute.FullAccessSheet)
                        } else if (unit.category == UnitCategory.KANJI) {
                            onNavigate(StudyRoute.KanjiStudio())
                        } else {
                            onNavigate(StudyRoute.UnitStudy(level, unit.category, unit.unitNumber))
                        }
                    }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    when {
                                        locked -> CreamSurfaceVariant
                                        unit.category == UnitCategory.KANJI -> VermilionSoft
                                        else -> InkBlack
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when {
                                    locked -> Icons.Filled.Lock
                                    unit.category == UnitCategory.KANJI -> Icons.Filled.Brush
                                    unit.category == UnitCategory.GRAMMAR -> Icons.Filled.Quiz
                                    else -> Icons.Filled.Style
                                },
                                contentDescription = null,
                                tint = when {
                                    locked -> MutedStone
                                    unit.category == UnitCategory.KANJI -> VermilionRed
                                    else -> CreamSurface
                                },
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = unit.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (locked) BodyCharcoal else InkBlack
                                )
                                if (unit.unitNumber == 1) {
                                    PillTag(
                                        text = "Gratis",
                                        containerColor = MatchaSoft,
                                        contentColor = MatchaGreen
                                    )
                                }
                            }
                            Text(
                                text = "${unit.category.label} · ${unit.itemCount} item" +
                                    if (locked) " · Terkunci" else "",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStone
                            )
                        }
                        Icon(
                            imageVector = if (locked) Icons.Filled.Lock else Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = if (locked) "Terkunci" else "Buka unit",
                            tint = if (locked) MutedStone else InkBlack,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
