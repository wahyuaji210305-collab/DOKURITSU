package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CheatsheetData
import com.example.ui.components.EditorialCard
import com.example.ui.components.SectionKicker
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.CreamSurfaceVariant
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.InkBlack
import com.example.ui.theme.JapaneseSerifFontFamily
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun CheatsheetScreen(
    initialTab: Int,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val sections = CheatsheetData.sections
    var tabIdx by remember { mutableIntStateOf(initialTab.coerceIn(sections.indices)) }
    val current = sections[tabIdx]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Cheatsheet DOKURITSU 独立",
            subtitle = "Perubahan Kata Kerja, Keigo & Josuushi · Terbuka penuh",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("Kata Kerja", "Keigo", "Josuushi").forEachIndexed { i, lbl ->
                        val active = i == tabIdx
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(CircleShape)
                                .background(if (active) InkBlack else CreamSurface)
                                .border(BorderStroke(1.dp, if (active) InkBlack else HairlineWarm), CircleShape)
                                .clickable { tabIdx = i }
                                .padding(vertical = 10.dp)
                                .testTag("cheatsheet_tab_$i"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = lbl,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (active) CreamSurface else InkBlack
                            )
                        }
                    }
                }
            }

            item {
                Column {
                    Text(current.title, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(4.dp))
                    Text(current.subtitle, style = MaterialTheme.typography.bodySmall, color = BodyCharcoal)
                }
            }

            item {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        Row(
                            modifier = Modifier
                                .background(CreamSurfaceVariant)
                                .padding(vertical = 12.dp, horizontal = 14.dp)
                        ) {
                            current.headers.forEachIndexed { hIdx, h ->
                                Text(
                                    text = h,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = InkBlack,
                                    modifier = Modifier.width(if (hIdx == 0) 118.dp else 128.dp)
                                )
                            }
                        }
                        current.rows.forEachIndexed { rIdx, row ->
                            HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
                            Row(
                                modifier = Modifier
                                    .background(if (rIdx % 2 == 0) CreamSurface else CreamIvory)
                                    .padding(vertical = 11.dp, horizontal = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    row.col1,
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = VermilionRed,
                                    modifier = Modifier.width(118.dp)
                                )
                                Text(
                                    row.col2,
                                    fontFamily = JapaneseSerifFontFamily,
                                    fontSize = 13.sp,
                                    color = InkBlack,
                                    modifier = Modifier.width(128.dp)
                                )
                                Text(
                                    row.col3,
                                    fontFamily = JapaneseSerifFontFamily,
                                    fontSize = 13.sp,
                                    color = InkBlack,
                                    modifier = Modifier.width(128.dp)
                                )
                                if (current.headers.size > 3) {
                                    Text(
                                        row.col4,
                                        fontFamily = JapaneseSerifFontFamily,
                                        fontSize = 13.sp,
                                        color = BodyCharcoal,
                                        modifier = Modifier.width(128.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                EditorialCard(containerColor = VermilionSoft, borderColor = VermilionRed.copy(alpha = 0.25f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionKicker("TIPS CEPAT")
                        Spacer(Modifier.height(4.dp))
                        Text(current.tip, style = MaterialTheme.typography.bodyMedium, color = InkBlack)
                    }
                }
            }
        }
    }
}
