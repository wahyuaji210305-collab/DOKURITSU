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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import com.example.data.ProgressSnapshot
import com.example.ui.components.EditorialCard
import com.example.ui.components.EnsoCircleLogo
import com.example.ui.components.PillTag
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberSoft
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
fun CheatsheetScreen(
    initialTab: Int,
    progress: ProgressSnapshot,
    onBack: () -> Unit,
    onOpenFullAccess: () -> Unit
) {
    BackHandler(onBack = onBack)

    val sections = CheatsheetData.sections
    var tabIdx by remember { mutableIntStateOf(initialTab.coerceIn(sections.indices)) }
    val current = sections[tabIdx]
    // First cheatsheet (Perubahan Kata Kerja) previewed openly; Keigo & Josuushi unlocked via full access
    val isLocked = tabIdx > 0 && !progress.hasFullAccess

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Cheatsheet Ringkas",
            subtitle = "Perubahan Kata Kerja, Keigo & Josuushi",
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(current.title, style = MaterialTheme.typography.headlineMedium)
                        PillTag(
                            text = if (isLocked) "Terkunci" else "Terbuka",
                            containerColor = if (isLocked) AmberSoft else MatchaSoft,
                            contentColor = if (isLocked) AmberGold else MatchaGreen
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(current.subtitle, style = MaterialTheme.typography.bodySmall, color = BodyCharcoal)
                }
            }

            if (isLocked) {
                item {
                    EditorialCard(containerColor = AmberSoft, borderColor = AmberGold.copy(alpha = 0.4f)) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Filled.Lock, contentDescription = null, tint = AmberGold, modifier = Modifier.size(34.dp))
                            Text(
                                "Cheatsheet ${current.title}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = InkBlack
                            )
                            Text(
                                "Termasuk dalam Akses Penuh sekali traktir seikhlasnya seumur hidup. Semua perubahan kata kerja dasar tetap bisa dibuka gratis.",
                                style = MaterialTheme.typography.bodySmall,
                                color = BodyCharcoal
                            )
                            PrimaryPillButton(
                                text = "Lihat Akses Penuh Seumur Hidup",
                                onClick = onOpenFullAccess,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            } else {
                item {
                    EditorialCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                            // Header Row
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
}

@Composable
fun FullAccessScreen(
    hasFullAccess: Boolean,
    onBack: () -> Unit,
    onUnlockDemo: () -> Unit,
    onResetDemo: () -> Unit
) {
    BackHandler(onBack = onBack)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Akses Penuh Seumur Hidup",
            subtitle = "Sekali traktir seikhlasnya · Tanpa langganan",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EnsoCircleLogo(size = 76.dp)
            Text(
                text = "Belajar Mandiri, Adil untuk Semua.",
                style = MaterialTheme.typography.headlineLarge,
                color = InkBlack
            )
            Text(
                text = "Tidak ada biaya bulanan, tidak ada iklan mengganggu, dan tidak wajib membuat akun.",
                style = MaterialTheme.typography.bodyMedium,
                color = BodyCharcoal
            )

            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionKicker("SELALU GRATIS SELAMANYA", color = MatchaGreen)
                    listOf(
                        "Seluruh 208 huruf Hiragana & Katakana tanpa batas",
                        "Unit 1 setiap materi di semua level N5–N1",
                        "Animasi coretan kanji & mode kuis tulis",
                        "Audio pelafalan bahasa Jepang & Furigana",
                        "Progres jujur, streak, kamus perangkat & Export/Import JSON",
                        "Dokuritsu Focus Timer + musik latar lofi"
                    ).forEach { line ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MatchaGreen, modifier = Modifier.size(18.dp))
                            Text(line, style = MaterialTheme.typography.bodySmall, color = InkBlack)
                        }
                    }
                }
            }

            EditorialCard(
                containerColor = VermilionSoft,
                borderColor = VermilionRed.copy(alpha = 0.35f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionKicker("SEKALI TRAKTIR SEIKHLASNYA · SEUMUR HIDUP")
                    listOf(
                        "Semua unit terbuka penuh di level N5, N4, N3, N2 & N1",
                        "Semua bacaan Dokkai Tap-a-Word (termasuk Tokutei & N3)",
                        "Semua paket Matome no Mondai + pembahasan lengkap",
                        "Seluruh Cheatsheet lengkap: Kata Kerja, Keigo & Josuushi"
                    ).forEach { line ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.VolunteerActivism, contentDescription = null, tint = VermilionRed, modifier = Modifier.size(18.dp))
                            Text(line, style = MaterialTheme.typography.bodySmall, color = InkBlack)
                        }
                    }
                }
            }

            if (hasFullAccess) {
                EditorialCard(containerColor = MatchaSoft, modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "Akses Penuh Sudah Aktif!",
                            style = MaterialTheme.typography.titleMedium,
                            color = MatchaGreen
                        )
                        Text(
                            "Seluruh unit, Dokkai, Matome, dan Cheatsheet telah terbuka di perangkat ini.",
                            style = MaterialTheme.typography.bodySmall,
                            color = BodyCharcoal
                        )
                        SecondaryOutlinePillButton(
                            text = "Kembali ke Mode Gratis (Uji Coba)",
                            onClick = onResetDemo,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            } else {
                PrimaryPillButton(
                    text = "Aktifkan Akses Penuh (Mode Pratinjau)",
                    onClick = onUnlockDemo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("unlock_full_access_button")
                )
                Text(
                    text = "Catatan: Tidak ada pembayaran nyata yang diproses di pratinjau lokal ini. Tombol di atas mengaktifkan akses penuh secara lokal agar seluruh fitur terkunci dapat langsung Anda coba.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedStone
                )
            }
        }
    }
}
