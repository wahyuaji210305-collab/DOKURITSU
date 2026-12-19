package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.core.LofiTrack
import com.example.data.ProgressSnapshot
import com.example.ui.TimerMode
import com.example.ui.TimerState
import com.example.ui.components.EditorialCard
import com.example.ui.components.PrimaryPillButton
import com.example.ui.components.SecondaryOutlinePillButton
import com.example.ui.components.SectionKicker
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.CreamSurfaceVariant
import com.example.ui.theme.DisplaySerifFontFamily
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedStone
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft

@Composable
fun TimerScreen(
    timerState: TimerState,
    progress: ProgressSnapshot,
    onSelectMode: (TimerMode) -> Unit,
    onSelectTrack: (LofiTrack) -> Unit,
    onToggleTimer: () -> Unit,
    onResetTimer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalSec = timerState.mode.minutes * 60
    val frac = timerState.remainingSeconds.toFloat() / totalSec.toFloat().coerceAtLeast(1f)
    val mins = timerState.remainingSeconds / 60
    val secs = timerState.remainingSeconds % 60
    val timeLabel = "%02d:%02d".format(mins, secs)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CreamIvory),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                SectionKicker("POMODORO & SUASANA LOFI")
                Spacer(Modifier.height(4.dp))
                Text("Dokuritsu Focus Timer", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Belajar terfokus 25 menit dengan musik latar lofi offline yang menenangkan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = BodyCharcoal
                )
            }
        }

        // Cozy sumi-e study desk illustration
        item {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = R.drawable.img_lofi_study_1797703633084),
                    contentDescription = "Ilustrasi meja belajar Jepang tenang",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(145.dp)
                )
            }
        }

        // Mode switcher pills
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TimerMode.entries.forEach { m ->
                    val active = m == timerState.mode
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(CircleShape)
                            .background(if (active) InkBlack else CreamSurface)
                            .border(BorderStroke(1.dp, if (active) InkBlack else HairlineWarm), CircleShape)
                            .clickable { onSelectMode(m) }
                            .padding(vertical = 10.dp)
                            .testTag("timer_mode_${m.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (m == TimerMode.LONG_BREAK) "Panjang" else m.label,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (active) CreamSurface else InkBlack
                        )
                    }
                }
            }
        }

        // Countdown Enso Ring
        item {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 26.dp, horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.size(210.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeW = 14.dp.toPx()
                            val inset = strokeW / 2f
                            drawArc(
                                color = CreamSurfaceVariant,
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                topLeft = Offset(inset, inset),
                                size = Size(size.width - strokeW, size.height - strokeW),
                                style = Stroke(width = strokeW)
                            )
                            drawArc(
                                color = if (timerState.mode == TimerMode.FOCUS) VermilionRed else InkBlack,
                                startAngle = -90f,
                                sweepAngle = 360f * frac,
                                useCenter = false,
                                topLeft = Offset(inset, inset),
                                size = Size(size.width - strokeW, size.height - strokeW),
                                style = Stroke(width = strokeW, cap = StrokeCap.Round)
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = timerState.mode.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = VermilionRed
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = timeLabel,
                                fontFamily = DisplaySerifFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 44.sp,
                                color = InkBlack
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = if (timerState.isRunning) "Sedang berjalan" else "Siap dimulai",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedStone
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SecondaryOutlinePillButton(
                            text = "Reset",
                            onClick = onResetTimer,
                            modifier = Modifier.weight(0.6f)
                        )
                        PrimaryPillButton(
                            text = if (timerState.isRunning) "Jeda" else "Mulai Fokus",
                            onClick = onToggleTimer,
                            modifier = Modifier
                                .weight(1.2f)
                                .testTag("timer_toggle_button")
                        )
                    }
                }
            }
        }

        // Offline Lofi Audio Picker
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionKicker("MUSIK LATAR LOFI (100% OFFLINE)")
                LofiTrack.entries.forEach { track ->
                    val selected = track == timerState.selectedTrack
                    EditorialCard(
                        containerColor = if (selected) VermilionSoft else CreamSurface,
                        borderColor = if (selected) VermilionRed.copy(alpha = 0.5f) else HairlineWarm,
                        onClick = { onSelectTrack(track) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(if (selected) VermilionRed else CreamSurfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (track == LofiTrack.NONE) Icons.Filled.VolumeOff else Icons.Filled.MusicNote,
                                    contentDescription = null,
                                    tint = if (selected) CreamSurface else InkBlack,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.label, style = MaterialTheme.typography.titleSmall, color = InkBlack)
                                Text(track.description, style = MaterialTheme.typography.bodySmall, color = BodyCharcoal)
                            }
                            if (selected) {
                                Icon(
                                    imageVector = if (timerState.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = null,
                                    tint = VermilionRed,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Focus Stats
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                EditorialCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        SectionKicker("SESI FOKUS")
                        Text(
                            "${progress.completedPomodoros}",
                            style = MaterialTheme.typography.displaySmall
                        )
                        Text("pomodoro selesai", style = MaterialTheme.typography.bodySmall, color = MutedStone)
                    }
                }
                EditorialCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        SectionKicker("TOTAL WAKTU")
                        Text(
                            "${progress.totalFocusMinutes}m",
                            style = MaterialTheme.typography.displaySmall
                        )
                        Text("menit fokus tercatat", style = MaterialTheme.typography.bodySmall, color = MutedStone)
                    }
                }
            }
        }
    }
}
