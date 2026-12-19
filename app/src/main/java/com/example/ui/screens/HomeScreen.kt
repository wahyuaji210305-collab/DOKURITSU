package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.JlptLevel
import com.example.data.ProgressSnapshot
import com.example.data.StudyRoute
import com.example.ui.components.BrandHeaderBlock
import com.example.ui.components.EditorialCard
import com.example.ui.components.HonestProgressBar
import com.example.ui.components.PillTag
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.components.formatIndonesianNumber
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.CreamSurfaceVariant
import com.example.ui.theme.DisplaySerifFontFamily
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.HeroItalicSerifStyle
import com.example.ui.theme.InkBlack
import com.example.ui.theme.JapaneseSerifFontFamily
import com.example.ui.theme.MatchaGreen
import com.example.ui.theme.MatchaSoft
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun HomeScreen(
    progress: ProgressSnapshot,
    memorizedCountFor: (JlptLevel) -> Int,
    onOpenLevel: (JlptLevel) -> Unit,
    onNavigate: (StudyRoute) -> Unit,
    onOpenKana: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamIvory),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Brand Logo + Kicker + Hero Title Block
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    BrandHeaderBlock(modifier = Modifier.weight(1f))
                    Spacer(Modifier.width(8.dp))
                    // Honest Streak chip
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (progress.streakDays > 0) VermilionSoft else CreamSurfaceVariant)
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = "Streak belajar",
                            tint = if (progress.streakDays > 0) VermilionRed else MutedStone,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "${progress.streakDays} hr",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = if (progress.streakDays > 0) VermilionRed else BodyCharcoal,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                Spacer(Modifier.height(22.dp))

                // Exact 2-line hero display serif title: DOKU / RITSU!
                Text(
                    text = "DOKU",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 58.sp,
                        lineHeight = 52.sp,
                        color = InkBlack,
                        fontWeight = FontWeight.Black
                    )
                )
                Text(
                    text = "RITSU!",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 58.sp,
                        lineHeight = 52.sp,
                        color = InkBlack,
                        fontWeight = FontWeight.Black
                    )
                )
                Spacer(Modifier.height(8.dp))
                // Small red underline accent
                Box(
                    modifier = Modifier
                        .width(44.dp)
                        .height(3.5.dp)
                        .clip(CircleShape)
                        .background(VermilionRed)
                )
                Spacer(Modifier.height(12.dp))
                // Exact italic serif tagline
                Text(
                    text = "Tanpa LPK, mandiri dulu.",
                    style = HeroItalicSerifStyle.copy(fontStyle = FontStyle.Italic)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Kuasai JLPT N5 hingga N1 secara mandiri, tanpa LPK, tanpa guru.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = BodyCharcoal
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Dibuat oleh pembelajar mandiri, untuk pembelajar mandiri.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedStone
                )

                Spacer(Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PrimaryPillButton(
                        text = "Mulai Belajar N5",
                        onClick = { onOpenLevel(JlptLevel.N5) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("hero_start_n5_button")
                    )
                    SecondaryOutlinePillButton(
                        text = "Coba Kana",
                        onClick = onOpenKana,
                        modifier = Modifier
                            .weight(0.8f)
                            .testTag("hero_open_kana_button")
                    )
                }

                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
            }
        }

        // Honest Progress Summary Card
        item {
            EditorialCard(containerColor = CreamSurface) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            SectionKicker("PROGRES JUJUR")
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "${progress.memorizedIds.size} item ditandai hafal",
                                style = MaterialTheme.typography.headlineSmall
                            )
                        }
                        PillTag(
                            text = if (progress.hasFullAccess) "Akses Penuh" else "Tanpa Login",
                            containerColor = if (progress.hasFullAccess) MatchaSoft else CreamSurfaceVariant,
                            contentColor = if (progress.hasFullAccess) MatchaGreen else BodyCharcoal
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    val totalGoal = 8405f
                    HonestProgressBar(progress = progress.memorizedIds.size / totalGoal)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Bar hanya naik jika Anda sendiri menandai \"Sudah Hafal\". Total jalur: 8.405 item N5–N1 + Kana.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedStone
                    )
                }
            }
        }

        // Interactive Quick Studio Actions
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionKicker("LATIHAN INTERAKTIF")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickFeatureTile(
                        title = "Coretan Kanji",
                        subtitle = "Animasi & kuis tulis",
                        icon = Icons.Filled.Brush,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quick_kanji_stroke"),
                        onClick = { onNavigate(StudyRoute.KanjiStudio()) }
                    )
                    QuickFeatureTile(
                        title = "Matome JLPT",
                        subtitle = "12 soal + bahas",
                        icon = Icons.Filled.Quiz,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quick_matome"),
                        onClick = { onNavigate(StudyRoute.MatomeQuiz(title = "Matome no Mondai")) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickFeatureTile(
                        title = "Cocokkan Kata",
                        subtitle = "Game pasangan",
                        icon = Icons.Filled.Extension,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quick_match_game"),
                        onClick = { onNavigate(StudyRoute.MatchGame(JlptLevel.N5)) }
                    )
                    QuickFeatureTile(
                        title = "Susun Huruf",
                        subtitle = "Rangkai kata utuh",
                        icon = Icons.Filled.Spellcheck,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quick_scramble_game"),
                        onClick = { onNavigate(StudyRoute.ScrambleGame(JlptLevel.N5)) }
                    )
                }
            }
        }

        // Exact JLPT Path Header
        item {
            Column {
                SectionKicker("JALUR LEVEL RESMI")
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Pilih Level Belajar",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Unit 1 gratis di semua level. Kosakata & kanji 20 item/unit, tata bahasa 15 item/unit.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedStone
                )
            }
        }

        items(JlptLevel.entries, key = { it.id }) { level ->
            val memCount = memorizedCountFor(level)
            val ratio = (memCount.toFloat() / level.totalItems.toFloat()).coerceIn(0f, 1f)
            EditorialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("level_card_${level.id}"),
                onClick = {
                    if (level == JlptLevel.KANA) onOpenKana() else onOpenLevel(level)
                }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Kanji/Level square stamp (hanko aesthetic)
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                when {
                                    level == JlptLevel.KANA -> CreamSurfaceVariant
                                    level == JlptLevel.N4 -> VermilionSoft
                                    else -> InkBlack
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = level.code,
                            fontFamily = if (level == JlptLevel.KANA) JapaneseSerifFontFamily else DisplaySerifFontFamily,
                            fontWeight = FontWeight.Black,
                            fontSize = if (level == JlptLevel.KANA) 18.sp else 20.sp,
                            color = when {
                                level == JlptLevel.KANA -> InkBlack
                                level == JlptLevel.N4 -> VermilionRed
                                else -> CreamSurface
                            }
                        )
                    }

                    Spacer(Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = level.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = InkBlack,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                            if (level.badgeLabel != null) {
                                PillTag(
                                    text = level.badgeLabel,
                                    containerColor = if (level == JlptLevel.N4) VermilionSoft else MatchaSoft,
                                    contentColor = if (level == JlptLevel.N4) VermilionRed else MatchaGreen
                                )
                            }
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "${level.subtitle} · ${formatIndonesianNumber(level.totalItems)} item",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BodyCharcoal
                        )
                        Spacer(Modifier.height(8.dp))
                        HonestProgressBar(progress = ratio)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "$memCount dari ${formatIndonesianNumber(level.totalItems)} hafal",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedStone
                        )
                    }

                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Buka level ${level.title}",
                        tint = MutedStone,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        // Cheatsheet / Pelajaran Tambahan Banner
        item {
            EditorialCard(
                containerColor = CreamSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_cheatsheet_card"),
                onClick = { onNavigate(StudyRoute.Cheatsheet(0)) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(InkBlack),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = "Cheatsheet",
                            tint = CreamSurface,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        SectionKicker("PELAJARAN TAMBAHAN")
                        Text(
                            text = "Cheatsheet Ringkas",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Perubahan Kata Kerja · Keigo · Josuushi",
                            style = MaterialTheme.typography.bodySmall,
                            color = BodyCharcoal
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Buka cheatsheet",
                        tint = InkBlack,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        // Traktir Seikhlasnya Card (if not unlocked)
        if (!progress.hasFullAccess) {
            item {
                EditorialCard(
                    containerColor = AmberSoft,
                    borderColor = AmberGold.copy(alpha = 0.35f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_full_access_card"),
                    onClick = { onNavigate(StudyRoute.FullAccessSheet) }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LockOpen,
                            contentDescription = "Akses penuh",
                            tint = AmberGold,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Akses Penuh Seumur Hidup",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkBlack
                            )
                            Text(
                                text = "Sekali traktir seikhlasnya — buka semua unit N5–N1, semua Dokkai, Matome & Cheatsheet.",
                                style = MaterialTheme.typography.bodySmall,
                                color = BodyCharcoal
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickFeatureTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    EditorialCard(
        modifier = modifier,
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(VermilionSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = VermilionRed,
                    modifier = Modifier.size(19.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = InkBlack,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MutedStone,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
