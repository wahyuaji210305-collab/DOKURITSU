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
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.data.JlptLevel
import com.example.data.StudyRoute
import com.example.data.UnitCategory
import com.example.ui.components.EditorialCard
import com.example.ui.components.HonestProgressBar
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.formatIndonesianNumber
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun LevelDetailScreen(
    level: JlptLevel,
    memorizedCount: Int,
    onBack: () -> Unit,
    onNavigate: (StudyRoute) -> Unit
) {
    BackHandler(onBack = onBack)

    val units = remember(level) { CurriculumData.buildUnitsForLevel(level) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "${level.title} (${level.subtitle})",
            subtitle = "${formatIndonesianNumber(level.totalItems)} item · ${level.routePath}",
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
                        SectionKicker("RINGKASAN LEVEL ${level.code}")
                        Text(
                            text = "$memorizedCount / ${formatIndonesianNumber(level.totalItems)} hafal",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = level.jftDescription,
                            style = MaterialTheme.typography.bodySmall,
                            color = BodyCharcoal
                        )
                        Spacer(Modifier.height(10.dp))
                        HonestProgressBar(progress = memorizedCount.toFloat() / level.totalItems)
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Alur belajar: pilih unit → pelajari & tandai hafal → uji dengan flashcard, cocokkan, kuis & matome.",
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
                                text = "Matome ${level.code}",
                                onClick = {
                                    onNavigate(
                                        StudyRoute.MatomeQuiz(
                                            level = level,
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
                val vCount = CurriculumData.availableVocabUnitsFor(level).size
                val kCount = com.example.data.KanjiData.availableUnitsFor(level).size
                val gCount = CurriculumData.availableGrammarUnitsFor(level).size
                SectionKicker("UNIT UNIK TERBUKA ($vCount KOSAKATA · $kCount KANJI · $gCount TATA BAHASA)")
            }

            items(units, key = { it.id }) { unit ->
                EditorialCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("unit_card_${unit.id}"),
                    onClick = {
                        if (unit.category == UnitCategory.KANJI) {
                            onNavigate(
                                StudyRoute.KanjiStudio(
                                    level = level,
                                    unitNumber = unit.unitNumber
                                )
                            )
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
                                    if (unit.category == UnitCategory.KANJI) VermilionSoft else InkBlack
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when (unit.category) {
                                    UnitCategory.KANJI -> Icons.Filled.Brush
                                    UnitCategory.GRAMMAR -> Icons.Filled.Quiz
                                    UnitCategory.VOCAB -> Icons.Filled.Style
                                },
                                contentDescription = null,
                                tint = if (unit.category == UnitCategory.KANJI) VermilionRed else CreamSurface,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = unit.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = InkBlack
                            )
                            Text(
                                text = "${unit.category.label} · ${unit.itemCount} item",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStone
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Buka unit",
                            tint = InkBlack,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
