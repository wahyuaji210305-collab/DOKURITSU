package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumData
import com.example.data.JlptLevel
import com.example.data.ProgressSnapshot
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
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.InkBlack
import com.example.ui.theme.JapaneseSerifFontFamily
import com.example.ui.theme.MatchaGreen
import com.example.ui.theme.MatchaSoft
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun FlashcardScreen(
    level: JlptLevel,
    unitNumber: Int,
    progress: ProgressSnapshot,
    onBack: () -> Unit,
    onToggleMemorized: (String) -> Unit,
    onSpeak: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val deck = remember(level, unitNumber) {
        CurriculumData.vocabFor(level, unitNumber)
    }
    var index by remember(level, unitNumber) { mutableIntStateOf(0) }
    var isFlipped by remember(level, unitNumber) { mutableStateOf(false) }

    if (deck.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamIvory)
        ) {
            SubScreenTopBar(
                title = "Flashcard ${level.code} · Unit $unitNumber",
                subtitle = "Belum ada kartu untuk unit ini",
                onBack = onBack
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Belum ada kartu kosakata unik untuk ${level.code} Unit $unitNumber.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = BodyCharcoal,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    val card = deck[index.coerceIn(deck.indices)]
    val isMemorized = card.id in progress.memorizedIds
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 360),
        label = "flashcard_flip"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Flashcard ${level.code} · Unit $unitNumber",
            subtitle = "Kartu ${index + 1} dari ${deck.size}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HonestProgressBar(progress = (index + 1).toFloat() / deck.size)
            Spacer(Modifier.height(22.dp))

            // 3D Flippable Card
            EditorialCard(
                containerColor = CreamSurface,
                borderColor = if (isMemorized) MatchaGreen.copy(alpha = 0.5f) else HairlineWarm,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 12f * density
                    }
                    .testTag("flashcard_surface"),
                onClick = { isFlipped = !isFlipped }
            ) {
                if (rotation <= 90f) {
                    // FRONT FACE
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        PillTag(text = "${level.code} · ${card.partOfSpeech}")
                        Spacer(Modifier.height(24.dp))
                        Text(
                            text = card.word,
                            fontFamily = JapaneseSerifFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 52.sp,
                            color = InkBlack,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Flip,
                                contentDescription = null,
                                tint = MutedStone,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Ketuk kartu untuk membalik",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStone
                            )
                        }
                    }
                } else {
                    // BACK FACE (mirrored so text reads left-to-right)
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { rotationY = 180f }
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        SectionKicker("BACAAN & ARTI")
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = card.furigana,
                            fontFamily = JapaneseSerifFontFamily,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = VermilionRed
                        )
                        Text(
                            text = card.romaji,
                            style = MaterialTheme.typography.titleMedium,
                            color = MutedStone
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = card.meaning,
                            style = MaterialTheme.typography.displaySmall,
                            color = InkBlack,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(18.dp))
                        HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = card.exampleJp,
                            fontFamily = JapaneseSerifFontFamily,
                            fontSize = 18.sp,
                            color = InkBlack,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = card.exampleFurigana,
                            style = MaterialTheme.typography.bodySmall,
                            color = VermilionRed,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = card.exampleId,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(16.dp))
                        // Audio buttons on the BACK side as requested
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(VermilionSoft)
                                    .clickable { onSpeak(card.word) }
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                                    .testTag("flashcard_audio_word"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Audio kata",
                                    tint = VermilionRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text("Kata", style = MaterialTheme.typography.labelLarge, color = VermilionRed)
                            }
                            Row(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(CreamIvory)
                                    .clickable { onSpeak(card.exampleJp) }
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                                    .testTag("flashcard_audio_sentence"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Audio contoh kalimat",
                                    tint = InkBlack,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text("Kalimat", style = MaterialTheme.typography.labelLarge, color = InkBlack)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            // Honest memorize pill
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .background(if (isMemorized) MatchaSoft else CreamSurface)
                    .clickable { onToggleMemorized(card.id) }
                    .padding(vertical = 12.dp)
                    .testTag("flashcard_memorize_toggle"),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isMemorized) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                    contentDescription = null,
                    tint = if (isMemorized) MatchaGreen else BodyCharcoal,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (isMemorized) "Sudah Hafal (Tersimpan)" else "Tandai Sudah Hafal",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isMemorized) MatchaGreen else InkBlack
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SecondaryOutlinePillButton(
                    text = "Sebelumnya",
                    onClick = {
                        isFlipped = false
                        index = if (index > 0) index - 1 else deck.lastIndex
                    },
                    modifier = Modifier.weight(1f)
                )
                PrimaryPillButton(
                    text = "Berikutnya",
                    onClick = {
                        isFlipped = false
                        index = (index + 1) % deck.size
                    },
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
