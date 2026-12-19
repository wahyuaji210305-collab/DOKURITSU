package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.KanaData
import com.example.data.KanaGroup
import com.example.data.KanaItem
import com.example.data.KanaScript
import com.example.data.ProgressSnapshot
import com.example.ui.components.EditorialCard
import com.example.ui.components.HonestProgressBar
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KanaScreen(
    progress: ProgressSnapshot,
    onToggleMemorized: (String) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var script by remember { mutableStateOf(KanaScript.HIRAGANA) }
    var group by remember { mutableStateOf(KanaGroup.GOJUON) }
    var selectedItem by remember { mutableStateOf<KanaItem?>(null) }

    val items = remember(script, group) {
        KanaData.allKana.filter { it.script == script && it.group == group }
    }
    val totalMemorized = remember(progress.memorizedIds) {
        KanaData.allKana.count { it.id in progress.memorizedIds }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(5),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 28.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(span = { GridItemSpan(5) }) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    SectionKicker("FONDASI GRATIS TANPA BATAS")
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Hiragana & Katakana",
                        style = MaterialTheme.typography.displaySmall
                    )
                    Text(
                        text = "Total 208 huruf lengkap (Gojuon, Dakuten & Yoon). Ketuk huruf untuk dengar audio & tandai hafal.",
                        style = MaterialTheme.typography.bodySmall,
                        color = BodyCharcoal
                    )
                    Spacer(Modifier.height(12.dp))
                    EditorialCard {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Progres Kana",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "$totalMemorized / ${KanaData.allKana.size} hafal",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = VermilionRed
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            HonestProgressBar(progress = totalMemorized.toFloat() / KanaData.allKana.size)
                        }
                    }
                    Spacer(Modifier.height(12.dp))

                    // Script selector pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        KanaScript.entries.forEach { s ->
                            val selected = s == script
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(CircleShape)
                                    .background(if (selected) InkBlack else CreamSurface)
                                    .border(
                                        BorderStroke(1.dp, if (selected) InkBlack else HairlineWarm),
                                        CircleShape
                                    )
                                    .clickable { script = s }
                                    .padding(vertical = 12.dp)
                                    .testTag("kana_script_${s.name.lowercase()}"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${s.label} (104)",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) CreamSurface else InkBlack
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))

                    // Group chips
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        KanaGroup.entries.forEach { g ->
                            val count = KanaData.allKana.count { it.script == script && it.group == g }
                            FilterChip(
                                selected = group == g,
                                onClick = { group = g },
                                label = {
                                    Text(
                                        "${g.label} ($count)",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = VermilionSoft,
                                    selectedLabelColor = VermilionRed,
                                    containerColor = CreamSurface,
                                    labelColor = BodyCharcoal
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = group == g,
                                    borderColor = HairlineWarm,
                                    selectedBorderColor = VermilionRed
                                )
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                }
            }

            items(items, key = { it.id }) { kana ->
                val isMemorized = kana.id in progress.memorizedIds
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (isMemorized) MatchaSoft else CreamSurface)
                        .border(
                            BorderStroke(
                                1.dp,
                                if (isMemorized) MatchaGreen.copy(alpha = 0.45f) else HairlineWarm
                            ),
                            RoundedCornerShape(14.dp)
                        )
                        .clickable {
                            onSpeak(kana.char)
                            selectedItem = kana
                        }
                        .padding(vertical = 12.dp, horizontal = 4.dp)
                        .testTag("kana_cell_${kana.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = kana.char,
                            fontFamily = JapaneseSerifFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = if (kana.char.length > 1) 18.sp else 24.sp,
                            color = if (isMemorized) MatchaGreen else InkBlack,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = kana.romaji,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 11.sp,
                                color = if (isMemorized) MatchaGreen else MutedStone,
                                fontWeight = FontWeight.Medium
                            ),
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }

    selectedItem?.let { item ->
        val isMemorized = item.id in progress.memorizedIds
        ModalBottomSheet(
            onDismissRequest = { selectedItem = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = CreamSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .padding(bottom = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${item.script.label} · ${item.group.label}",
                    style = MaterialTheme.typography.labelSmall,
                    color = VermilionRed
                )
                Spacer(Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(CreamSurfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.char,
                        fontFamily = JapaneseSerifFontFamily,
                        fontSize = if (item.char.length > 1) 42.sp else 58.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkBlack
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    text = item.romaji,
                    style = MaterialTheme.typography.headlineLarge,
                    color = InkBlack
                )
                Spacer(Modifier.height(14.dp))
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = CreamIvory
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Contoh Kata",
                                style = MaterialTheme.typography.labelSmall,
                                color = MutedStone
                            )
                            Text(
                                text = item.exampleWord,
                                fontFamily = JapaneseSerifFontFamily,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkBlack
                            )
                            Text(
                                text = "${item.exampleReading} — ${item.exampleMeaning}",
                                style = MaterialTheme.typography.bodySmall,
                                color = BodyCharcoal
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(VermilionSoft)
                                .clickable { onSpeak(item.exampleWord) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Dengar contoh kata",
                                tint = VermilionRed
                            )
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SecondaryOutlinePillButton(
                        text = "Dengar",
                        onClick = { onSpeak(item.char) },
                        modifier = Modifier.weight(0.7f)
                    )
                    PrimaryPillButton(
                        text = if (isMemorized) "Batalkan Hafal" else "Tandai Sudah Hafal",
                        onClick = { onToggleMemorized(item.id) },
                        modifier = Modifier.weight(1.3f)
                    )
                }
                Spacer(Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (isMemorized) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = if (isMemorized) MatchaGreen else MutedStone,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isMemorized) "Sudah tercatat hafal di progres jujur Anda" else "Belum ditandai hafal",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isMemorized) MatchaGreen else MutedStone
                    )
                }
            }
        }
    }
}
