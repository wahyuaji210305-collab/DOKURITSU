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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DokkaiAndMatomeData
import com.example.data.DokkaiToken
import com.example.data.ProgressSnapshot
import com.example.ui.components.EditorialCard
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

@Composable
fun DokkaiListScreen(
    progress: ProgressSnapshot,
    onOpenPassage: (String) -> Unit,
    onOpenFullAccess: () -> Unit,
    onSpeak: (String) -> Unit,
    onRemoveDict: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Bacaan, 1 = Kamus Tersimpan

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamIvory),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                SectionKicker("PEMAHAMAN BACAAN INTERAKTIF")
                Spacer(Modifier.height(4.dp))
                Text("Dokkai Tap-a-Word", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Ketuk kata bergaris putus untuk melihat arti & simpan langsung ke kamus perangkat.",
                    style = MaterialTheme.typography.bodySmall,
                    color = BodyCharcoal
                )
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Bacaan (${DokkaiAndMatomeData.dokkaiList.size})", "Kamus (${progress.savedDictionary.size})")
                        .forEachIndexed { i, lbl ->
                            val active = selectedTab == i
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(CircleShape)
                                    .background(if (active) InkBlack else CreamSurface)
                                    .border(BorderStroke(1.dp, if (active) InkBlack else HairlineWarm), CircleShape)
                                    .clickable { selectedTab = i }
                                    .padding(vertical = 11.dp)
                                    .testTag("dokkai_tab_$i"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    lbl,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (active) CreamSurface else InkBlack
                                )
                            }
                        }
                }
            }
        }

        if (selectedTab == 0) {
            items(DokkaiAndMatomeData.dokkaiList, key = { it.id }) { p ->
                val unlocked = p.isFree || progress.hasFullAccess
                EditorialCard(
                    containerColor = if (unlocked) CreamSurface else CreamSurfaceVariant.copy(alpha = 0.65f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dokkai_card_${p.id}"),
                    onClick = { if (unlocked) onOpenPassage(p.id) else onOpenFullAccess() }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                PillTag(text = p.level.code)
                                PillTag(
                                    text = if (p.isFree) "Gratis" else if (unlocked) "Terbuka" else "Terkunci",
                                    containerColor = if (unlocked) MatchaSoft else CreamSurfaceVariant,
                                    contentColor = if (unlocked) MatchaGreen else MutedStone
                                )
                            }
                            Text(
                                text = "${p.minutesRead} mnt baca",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStone
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = p.title,
                            fontFamily = JapaneseSerifFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp,
                            color = InkBlack
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = p.subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal
                        )
                        Spacer(Modifier.height(10.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (unlocked) "Mulai membaca" else "Buka dengan Akses Penuh",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (unlocked) VermilionRed else BodyCharcoal
                            )
                            Icon(
                                imageVector = if (unlocked) Icons.AutoMirrored.Filled.ArrowForward else Icons.Filled.Lock,
                                contentDescription = null,
                                tint = if (unlocked) VermilionRed else MutedStone,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        } else {
            if (progress.savedDictionary.isEmpty()) {
                item {
                    EditorialCard(containerColor = CreamSurface) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Kamus perangkat masih kosong", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Buka bacaan Dokkai lalu ketuk kata bergaris putus untuk menyimpannya di sini.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStone
                            )
                        }
                    }
                }
            } else {
                items(progress.savedDictionary, key = { it.word }) { entry ->
                    EditorialCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                if (entry.furigana.isNotBlank()) {
                                    Text(entry.furigana, style = MaterialTheme.typography.bodySmall, color = VermilionRed)
                                }
                                Text(
                                    entry.word,
                                    fontFamily = JapaneseSerifFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = InkBlack
                                )
                                Text(
                                    "${entry.romaji} · ${entry.meaning}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BodyCharcoal
                                )
                            }
                            IconButton(onClick = { onSpeak(entry.word) }) {
                                Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Dengar kata", tint = VermilionRed)
                            }
                            IconButton(onClick = { onRemoveDict(entry.word) }) {
                                Icon(Icons.Filled.DeleteOutline, contentDescription = "Hapus kata", tint = MutedStone)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun DokkaiReaderScreen(
    passageId: String,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onSaveWord: (word: String, furigana: String, romaji: String, meaning: String) -> Unit
) {
    BackHandler(onBack = onBack)

    val passage = remember(passageId) {
        DokkaiAndMatomeData.dokkaiList.firstOrNull { it.id == passageId }
            ?: DokkaiAndMatomeData.dokkaiList.first()
    }
    var showFurigana by remember { mutableStateOf(true) }
    var showTranslation by remember { mutableStateOf(false) }
    var tappedToken by remember { mutableStateOf<DokkaiToken?>(null) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var quizChecked by remember { mutableStateOf(false) }

    val fullText = remember(passage.id) { passage.tokens.joinToString("") { it.text } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = passage.title,
            subtitle = "Dokkai ${passage.level.code} · Tap-a-Word",
            onBack = onBack,
            trailing = {
                IconButton(onClick = { onSpeak(fullText) }) {
                    Icon(
                        Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Bacakan seluruh teks",
                        tint = VermilionRed
                    )
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Tampilkan Furigana", style = MaterialTheme.typography.titleSmall, color = BodyCharcoal)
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

            EditorialCard {
                Column(modifier = Modifier.padding(18.dp)) {
                    SectionKicker("KETUK KATA BERGARIS PUTUS")
                    Spacer(Modifier.height(12.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        passage.tokens.forEach { tok ->
                            val dashedModifier = if (tok.isLookupWord) {
                                Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable {
                                        tappedToken = tok
                                        onSpeak(tok.text)
                                    }
                                    .drawBehind {
                                        val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
                                        drawLine(
                                            color = VermilionRed.copy(alpha = 0.7f),
                                            start = Offset(0f, size.height),
                                            end = Offset(size.width, size.height),
                                            strokeWidth = 3f,
                                            pathEffect = dash
                                        )
                                    }
                                    .padding(horizontal = 2.dp, vertical = 2.dp)
                            } else {
                                Modifier.padding(vertical = 2.dp)
                            }

                            Column(
                                modifier = dashedModifier,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                if (showFurigana && !tok.furigana.isNullOrBlank()) {
                                    Text(
                                        text = tok.furigana,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 9.5.sp,
                                            color = VermilionRed,
                                            lineHeight = 11.sp
                                        )
                                    )
                                } else if (showFurigana) {
                                    Spacer(Modifier.height(11.dp))
                                }
                                Text(
                                    text = tok.text,
                                    fontFamily = JapaneseSerifFontFamily,
                                    fontSize = 20.sp,
                                    fontWeight = if (tok.isLookupWord) FontWeight.SemiBold else FontWeight.Normal,
                                    color = InkBlack
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
                    Spacer(Modifier.height(12.dp))

                    SecondaryOutlinePillButton(
                        text = if (showTranslation) "Sembunyikan Terjemahan" else "Lihat Terjemahan Lengkap",
                        onClick = { showTranslation = !showTranslation },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (showTranslation) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = passage.fullTranslation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal
                        )
                    }
                }
            }

            // Comprehension Mini-Quiz
            EditorialCard {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionKicker("PERTANYAAN PEMAHAMAN")
                    Text(
                        text = passage.question,
                        fontFamily = JapaneseSerifFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = InkBlack
                    )
                    passage.options.forEachIndexed { i, opt ->
                        val selected = selectedAnswer == i
                        val isRight = quizChecked && i == passage.correctIndex
                        val isWrong = quizChecked && selected && i != passage.correctIndex
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    when {
                                        isRight -> MatchaSoft
                                        isWrong -> VermilionSoft
                                        selected -> VermilionSoft.copy(alpha = 0.6f)
                                        else -> CreamIvory
                                    }
                                )
                                .border(
                                    BorderStroke(
                                        1.dp,
                                        when {
                                            isRight -> MatchaGreen
                                            isWrong || selected -> VermilionRed
                                            else -> HairlineWarm
                                        }
                                    ),
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable(enabled = !quizChecked) { selectedAnswer = i }
                                .padding(12.dp)
                        ) {
                            Text(
                                text = opt,
                                fontFamily = JapaneseSerifFontFamily,
                                color = if (isRight) MatchaGreen else if (isWrong) VermilionRed else InkBlack
                            )
                        }
                    }
                    if (quizChecked) {
                        Text(
                            text = "Pembahasan: ${passage.explanation}",
                            style = MaterialTheme.typography.bodySmall,
                            color = BodyCharcoal
                        )
                    } else {
                        PrimaryPillButton(
                            text = "Periksa Jawaban",
                            enabled = selectedAnswer != null,
                            onClick = { quizChecked = true },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }

    tappedToken?.let { tok ->
        ModalBottomSheet(
            onDismissRequest = { tappedToken = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = CreamSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SectionKicker("KAMUS TAP-A-WORD")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        if (!tok.furigana.isNullOrBlank()) {
                            Text(tok.furigana, style = MaterialTheme.typography.bodyMedium, color = VermilionRed)
                        }
                        Text(
                            tok.text,
                            fontFamily = JapaneseSerifFontFamily,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = InkBlack
                        )
                        Text(tok.romaji, style = MaterialTheme.typography.bodySmall, color = MutedStone)
                    }
                    IconButton(onClick = { onSpeak(tok.text) }) {
                        Icon(
                            Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Dengar pelafalan",
                            tint = VermilionRed
                        )
                    }
                }
                Text(
                    tok.meaning,
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkBlack
                )
                if (tok.note.isNotBlank()) {
                    Text(tok.note, style = MaterialTheme.typography.bodySmall, color = BodyCharcoal)
                }
                Spacer(Modifier.height(6.dp))
                PrimaryPillButton(
                    text = "Simpan ke Kamus Perangkat",
                    onClick = {
                        onSaveWord(tok.text, tok.furigana ?: "", tok.romaji, tok.meaning)
                        tappedToken = null
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
