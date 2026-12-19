package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ProgressSnapshot
import com.example.data.StudyRoute
import com.example.ui.components.EditorialCard
import com.example.ui.components.EnsoCircleLogo
import com.example.ui.components.PillTag
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MatchaGreen
import com.example.ui.theme.MatchaSoft
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfileScreen(
    progress: ProgressSnapshot,
    exportJsonProvider: () -> String,
    onImportJson: (String) -> Boolean,
    onResetProgress: () -> Unit,
    onNavigate: (StudyRoute) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showResetConfirm by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openOutputStream(uri)?.use { os ->
                    os.write(exportJsonProvider().toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                onShowMessage("Progres diekspor sebagai file JSON!")
            }.onFailure {
                onShowMessage("Gagal menyimpan file ekspor.")
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            val content = runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
            }.getOrNull()
            if (!content.isNullOrBlank()) {
                onImportJson(content)
            } else {
                onShowMessage("File kosong atau tidak dapat dibaca.")
            }
        }
    }

    val dateFormatter = remember { SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("id-ID")) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamIvory),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                EnsoCircleLogo(size = 56.dp)
                Column {
                    SectionKicker("PEMBELAJAR MANDIRI · LOKAL")
                    Text("Profil & Progres", style = MaterialTheme.typography.displaySmall)
                    Text(
                        "Tanpa akun, tanpa login. Semua data tersimpan di perangkat ini.",
                        style = MaterialTheme.typography.bodySmall,
                        color = BodyCharcoal
                    )
                }
            }
        }

        // Honest KPI Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorialCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        SectionKicker("HAFAL JUJUR")
                        Text("${progress.memorizedIds.size}", style = MaterialTheme.typography.displaySmall)
                        Text("item ditandai", style = MaterialTheme.typography.bodySmall, color = MutedStone)
                    }
                }
                EditorialCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(
                                Icons.Filled.LocalFireDepartment,
                                contentDescription = null,
                                tint = VermilionRed,
                                modifier = Modifier.size(14.dp)
                            )
                            SectionKicker("STREAK")
                        }
                        Text("${progress.streakDays} hr", style = MaterialTheme.typography.displaySmall)
                        Text(
                            if (progress.lastStudyDate.isBlank()) "mulai hari ini" else "terakhir ${progress.lastStudyDate}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone
                        )
                    }
                }
            }
        }

        // Full Access Status Card
        item {
            EditorialCard(
                containerColor = if (progress.hasFullAccess) MatchaSoft else AmberSoft,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("profile_access_card"),
                onClick = { onNavigate(StudyRoute.FullAccessSheet) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.LockOpen,
                        contentDescription = null,
                        tint = if (progress.hasFullAccess) MatchaGreen else AmberGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            if (progress.hasFullAccess) "Akses Penuh Aktif (Seumur Hidup)" else "Status: Akses Gratis",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkBlack
                        )
                        Text(
                            if (progress.hasFullAccess) "Terima kasih telah mendukung DOKURITSU! Semua unit terbuka."
                            else "Unit 1 semua level & Kana gratis. Ketuk untuk lihat opsi sekali traktir.",
                            style = MaterialTheme.typography.bodySmall,
                            color = BodyCharcoal
                        )
                    }
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = InkBlack)
                }
            }
        }

        // Cheatsheet link
        item {
            EditorialCard(
                onClick = { onNavigate(StudyRoute.Cheatsheet(0)) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(VermilionSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.MenuBook, contentDescription = null, tint = VermilionRed)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Cheatsheet Pelajaran Tambahan", style = MaterialTheme.typography.titleSmall)
                        Text("Perubahan Kata Kerja, Keigo, dan Josuushi", style = MaterialTheme.typography.bodySmall, color = MutedStone)
                    }
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = MutedStone)
                }
            }
        }

        // Last 5 Quiz Attempts
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionKicker("RIWAYAT 5 PERCOBAAN KUIS TERAKHIR")
                if (progress.quizHistory.isEmpty()) {
                    EditorialCard {
                        Text(
                            "Belum ada riwayat kuis. Selesaikan Matome no Mondai, Cocokkan, atau Susun Huruf untuk melihat skor Anda di sini.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }

        items(progress.quizHistory.take(5), key = { it.id }) { q ->
            val pct = (q.score * 100) / q.total.coerceAtLeast(1)
            EditorialCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(q.title, style = MaterialTheme.typography.titleSmall, color = InkBlack)
                        Text(
                            "${q.levelCode} · ${dateFormatter.format(Date(q.timestampMillis))}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone
                        )
                    }
                    PillTag(
                        text = "${q.score}/${q.total} ($pct%)",
                        containerColor = if (pct >= 60) MatchaSoft else VermilionSoft,
                        contentColor = if (pct >= 60) MatchaGreen else VermilionRed
                    )
                }
            }
        }

        // Export / Import JSON Section
        item {
            EditorialCard {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionKicker("CADANGAN DATA (1 FILE JSON)")
                    Text(
                        "Simpan atau pindahkan progres belajar, kamus perangkat, dan riwayat kuis Anda ke HP lain tanpa akun.",
                        style = MaterialTheme.typography.bodySmall,
                        color = BodyCharcoal
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PrimaryPillButton(
                            text = "Export JSON",
                            onClick = { exportLauncher.launch("dokuritsu-progres.json") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("export_json_button")
                        )
                        SecondaryOutlinePillButton(
                            text = "Import JSON",
                            onClick = { importLauncher.launch(arrayOf("application/json", "*/*")) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("import_json_button")
                        )
                    }
                }
            }
        }

        item {
            TextButton(
                onClick = { showResetConfirm = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.RestartAlt, contentDescription = null, tint = VermilionRed, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    "Atur Ulang Semua Progres Lokal",
                    color = VermilionRed,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            containerColor = CreamSurface,
            title = { Text("Atur ulang progres?", style = MaterialTheme.typography.headlineSmall) },
            text = {
                Text(
                    "Semua tanda hafal, riwayat kuis, kamus perangkat, dan catatan pomodoro di HP ini akan dihapus. Disarankan Export JSON dulu.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                    }
                ) {
                    Text("Hapus & Reset", color = VermilionRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("Batal", color = InkBlack)
                }
            }
        )
    }
}
