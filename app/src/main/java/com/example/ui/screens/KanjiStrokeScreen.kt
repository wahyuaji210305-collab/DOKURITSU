package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.KanjiData
import com.example.data.KanjiStroke
import com.example.data.ProgressSnapshot
import com.example.data.StrokePt
import com.example.ui.components.EditorialCard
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
import kotlinx.coroutines.delay
import kotlin.math.hypot
import kotlin.math.sqrt

@Composable
fun KanjiStrokeScreen(
    initialKanjiId: String?,
    progress: ProgressSnapshot,
    onBack: () -> Unit,
    onToggleMemorized: (String) -> Unit,
    onSpeak: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val kanjiList = KanjiData.kanjiList
    var selectedKanji by remember {
        mutableStateOf(kanjiList.firstOrNull { it.id == initialKanjiId } ?: kanjiList.first())
    }
    var isQuizMode by remember { mutableStateOf(false) }
    var showGuide by remember { mutableStateOf(true) }

    // Animation state
    var animToken by remember { mutableIntStateOf(0) }
    var animStrokeIndex by remember { mutableIntStateOf(selectedKanji.strokes.size) }
    var animStrokeProgress by remember { mutableFloatStateOf(1f) }
    var isAnimating by remember { mutableStateOf(false) }

    // Quiz drawing state
    var quizStrokeIdx by remember { mutableIntStateOf(0) }
    var quizFeedback by remember { mutableStateOf<String?>(null) }
    var quizFeedbackOk by remember { mutableStateOf(true) }
    val currentUserPath = remember { mutableStateListOf<StrokePt>() }
    var lastWrongPath by remember { mutableStateOf<List<StrokePt>>(emptyList()) }

    fun resetQuiz() {
        quizStrokeIdx = 0
        quizFeedback = "Gambar coretan ke-1 dari ${selectedKanji.strokes.size}."
        quizFeedbackOk = true
        currentUserPath.clear()
        lastWrongPath = emptyList()
    }

    LaunchedEffect(selectedKanji.id, isQuizMode) {
        if (isQuizMode) {
            isAnimating = false
            resetQuiz()
        } else {
            animToken++
        }
    }

    LaunchedEffect(animToken, selectedKanji.id, isQuizMode) {
        if (isQuizMode) return@LaunchedEffect
        isAnimating = true
        for (i in selectedKanji.strokes.indices) {
            animStrokeIndex = i
            val steps = 18
            for (s in 1..steps) {
                animStrokeProgress = s.toFloat() / steps
                delay(28L)
            }
            delay(180L)
        }
        animStrokeIndex = selectedKanji.strokes.size
        animStrokeProgress = 1f
        isAnimating = false
    }

    val isMemorized = selectedKanji.id in progress.memorizedIds

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamIvory)
    ) {
        SubScreenTopBar(
            title = "Studio Coretan Kanji",
            subtitle = "Animasi urutan & kuis menulis 15 kanji N5",
            onBack = onBack,
            trailing = {
                IconButton(onClick = { onToggleMemorized(selectedKanji.id) }) {
                    Icon(
                        imageVector = if (isMemorized) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = "Tandai kanji hafal",
                        tint = if (isMemorized) MatchaGreen else MutedStone
                    )
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 28.dp)
        ) {
            // Horizontal selector for all 15 Kanji
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(kanjiList, key = { it.id }) { kj ->
                    val selected = kj.id == selectedKanji.id
                    val done = kj.id in progress.memorizedIds
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                when {
                                    selected -> InkBlack
                                    done -> MatchaSoft
                                    else -> CreamSurface
                                }
                            )
                            .border(
                                BorderStroke(1.dp, if (selected) InkBlack else HairlineWarm),
                                RoundedCornerShape(14.dp)
                            )
                            .clickable { selectedKanji = kj }
                            .testTag("kanji_pick_${kj.id}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = kj.char,
                            fontFamily = JapaneseSerifFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = when {
                                selected -> CreamSurface
                                done -> MatchaGreen
                                else -> InkBlack
                            }
                        )
                    }
                }
            }

            // Mode switcher pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(CircleShape)
                        .background(if (!isQuizMode) VermilionRed else CreamSurface)
                        .border(BorderStroke(1.dp, if (!isQuizMode) VermilionRed else HairlineWarm), CircleShape)
                        .clickable { isQuizMode = false }
                        .padding(vertical = 11.dp)
                        .testTag("kanji_mode_anim"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Animasi Coretan",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (!isQuizMode) CreamSurface else InkBlack
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(CircleShape)
                        .background(if (isQuizMode) VermilionRed else CreamSurface)
                        .border(BorderStroke(1.dp, if (isQuizMode) VermilionRed else HairlineWarm), CircleShape)
                        .clickable { isQuizMode = true }
                        .padding(vertical = 11.dp)
                        .testTag("kanji_mode_quiz"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Kuis Coretan",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isQuizMode) CreamSurface else InkBlack
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            // Genkouyoushi Drawing / Animation Canvas Card
            EditorialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .background(CreamSurface)
                        .pointerInput(isQuizMode, selectedKanji.id, quizStrokeIdx) {
                            if (!isQuizMode || quizStrokeIdx >= selectedKanji.strokes.size) return@pointerInput
                            detectDragGestures(
                                onDragStart = { offset ->
                                    lastWrongPath = emptyList()
                                    currentUserPath.clear()
                                    currentUserPath.add(
                                        StrokePt(
                                            (offset.x / size.width).coerceIn(0f, 1f),
                                            (offset.y / size.height).coerceIn(0f, 1f)
                                        )
                                    )
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    currentUserPath.add(
                                        StrokePt(
                                            (change.position.x / size.width).coerceIn(0f, 1f),
                                            (change.position.y / size.height).coerceIn(0f, 1f)
                                        )
                                    )
                                },
                                onDragEnd = {
                                    val drawn = currentUserPath.toList()
                                    val expected = selectedKanji.strokes[quizStrokeIdx]
                                    val check = evaluateStroke(drawn, expected)
                                    currentUserPath.clear()
                                    if (check.passed) {
                                        quizStrokeIdx++
                                        quizFeedbackOk = true
                                        quizFeedback = if (quizStrokeIdx >= selectedKanji.strokes.size) {
                                            "Sempurna! Semua ${selectedKanji.strokes.size} coretan benar."
                                        } else {
                                            "Benar! Lanjut coretan ke-${quizStrokeIdx + 1} dari ${selectedKanji.strokes.size}."
                                        }
                                    } else {
                                        lastWrongPath = drawn
                                        quizFeedbackOk = false
                                        quizFeedback = check.hint
                                    }
                                }
                            )
                        }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                        // Subtle genkouyoushi crosshairs
                        drawLine(
                            color = HairlineWarm,
                            start = Offset(size.width / 2f, 16f),
                            end = Offset(size.width / 2f, size.height - 16f),
                            strokeWidth = 2f,
                            pathEffect = dash
                        )
                        drawLine(
                            color = HairlineWarm,
                            start = Offset(16f, size.height / 2f),
                            end = Offset(size.width - 16f, size.height / 2f),
                            strokeWidth = 2f,
                            pathEffect = dash
                        )

                        // Ghost template strokes
                        if (showGuide) {
                            selectedKanji.strokes.forEach { st ->
                                drawNormalizedStroke(
                                    pts = st.points,
                                    color = CreamSurfaceVariant,
                                    strokeWidth = size.minDimension * 0.085f
                                )
                            }
                        }

                        if (!isQuizMode) {
                            // Animated playback strokes
                            selectedKanji.strokes.forEachIndexed { idx, st ->
                                when {
                                    idx < animStrokeIndex -> drawNormalizedStroke(
                                        pts = st.points,
                                        color = InkBlack,
                                        strokeWidth = size.minDimension * 0.075f
                                    )
                                    idx == animStrokeIndex -> drawNormalizedStroke(
                                        pts = st.points,
                                        color = VermilionRed,
                                        strokeWidth = size.minDimension * 0.078f,
                                        fraction = animStrokeProgress
                                    )
                                }
                            }
                        } else {
                            // Completed quiz strokes
                            for (i in 0 until quizStrokeIdx.coerceAtMost(selectedKanji.strokes.size)) {
                                drawNormalizedStroke(
                                    pts = selectedKanji.strokes[i].points,
                                    color = InkBlack,
                                    strokeWidth = size.minDimension * 0.075f
                                )
                            }
                            // Subtle hint dot on the start point of the expected next stroke
                            if (quizStrokeIdx < selectedKanji.strokes.size && showGuide) {
                                val nextStart = selectedKanji.strokes[quizStrokeIdx].points.first()
                                drawCircle(
                                    color = VermilionRed.copy(alpha = 0.85f),
                                    radius = size.minDimension * 0.032f,
                                    center = Offset(nextStart.x * size.width, nextStart.y * size.height)
                                )
                            }
                            // Last wrong stroke fade trace
                            if (lastWrongPath.size > 1) {
                                drawNormalizedStroke(
                                    pts = lastWrongPath,
                                    color = VermilionRed.copy(alpha = 0.35f),
                                    strokeWidth = size.minDimension * 0.055f
                                )
                            }
                            // Active user stroke
                            if (currentUserPath.size > 1) {
                                drawNormalizedStroke(
                                    pts = currentUserPath,
                                    color = VermilionRed,
                                    strokeWidth = size.minDimension * 0.068f
                                )
                            }
                        }
                    }

                    // Stroke count badge top-right
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                            .clip(CircleShape)
                            .background(CreamIvory)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = if (isQuizMode) "$quizStrokeIdx/${selectedKanji.strokes.size}" else "${selectedKanji.strokeCount} coretan",
                            style = MaterialTheme.typography.labelMedium,
                            color = BodyCharcoal
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // Controls below canvas
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isQuizMode) {
                    PrimaryPillButton(
                        text = if (isAnimating) "Memutar..." else "Putar Ulang",
                        onClick = { animToken++ },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    SecondaryOutlinePillButton(
                        text = "Ulangi Kuis",
                        onClick = { resetQuiz() },
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(if (showGuide) VermilionSoft else CreamSurface)
                        .border(BorderStroke(1.dp, if (showGuide) VermilionRed else HairlineWarm), CircleShape)
                        .clickable { showGuide = !showGuide }
                        .padding(horizontal = 16.dp, vertical = 13.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isQuizMode) Icons.Filled.Visibility else Icons.Filled.PlayArrow,
                        contentDescription = "Panduan bayangan",
                        tint = if (showGuide) VermilionRed else BodyCharcoal,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (showGuide) "Panduan" else "Polos",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (showGuide) VermilionRed else InkBlack
                    )
                }
            }

            if (isQuizMode && !quizFeedback.isNullOrBlank()) {
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (quizFeedbackOk) MatchaSoft else VermilionSoft)
                        .padding(12.dp)
                ) {
                    Text(
                        text = quizFeedback ?: "",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = if (quizFeedbackOk) MatchaGreen else VermilionRed
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Kanji Detail Info Card
            EditorialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            SectionKicker("KANJI N5 · ${selectedKanji.strokeCount} CORETAN")
                            Text(
                                text = "${selectedKanji.char} — ${selectedKanji.meaning}",
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }
                        IconButton(onClick = { onSpeak(selectedKanji.exampleWord) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Dengar contoh kata kanji",
                                tint = VermilionRed
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CreamIvory)
                                .padding(10.dp)
                        ) {
                            Column {
                                Text("Onyomi", style = MaterialTheme.typography.labelSmall, color = MutedStone)
                                Text(selectedKanji.onyomi, fontFamily = JapaneseSerifFontFamily, fontWeight = FontWeight.Bold, color = InkBlack)
                            }
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CreamIvory)
                                .padding(10.dp)
                        ) {
                            Column {
                                Text("Kunyomi", style = MaterialTheme.typography.labelSmall, color = MutedStone)
                                Text(selectedKanji.kunyomi, fontFamily = JapaneseSerifFontFamily, fontWeight = FontWeight.Bold, color = InkBlack)
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Ingatan: ${selectedKanji.mnemonic}",
                        style = MaterialTheme.typography.bodySmall,
                        color = BodyCharcoal
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(VermilionSoft.copy(alpha = 0.6f))
                            .clickable { onSpeak(selectedKanji.exampleWord) }
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${selectedKanji.exampleWord} (${selectedKanji.exampleReading}) — ${selectedKanji.exampleMeaning}",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = InkBlack,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            Icons.Filled.Refresh,
                            contentDescription = null,
                            tint = Color.Transparent,
                            modifier = Modifier.size(1.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawNormalizedStroke(
    pts: List<StrokePt>,
    color: Color,
    strokeWidth: Float,
    fraction: Float = 1f
) {
    if (pts.size < 2 || fraction <= 0f) return
    val totalSegments = pts.size - 1
    val segLengths = FloatArray(totalSegments)
    var totalLen = 0f
    for (i in 0 until totalSegments) {
        val dx = (pts[i + 1].x - pts[i].x) * size.width
        val dy = (pts[i + 1].y - pts[i].y) * size.height
        val len = hypot(dx, dy)
        segLengths[i] = len
        totalLen += len
    }
    val targetLen = totalLen * fraction.coerceIn(0f, 1f)
    var accum = 0f
    val path = Path().apply {
        moveTo(pts[0].x * size.width, pts[0].y * size.height)
    }
    for (i in 0 until totalSegments) {
        val seg = segLengths[i]
        val next = pts[i + 1]
        if (accum + seg <= targetLen) {
            path.lineTo(next.x * size.width, next.y * size.height)
            accum += seg
        } else {
            val remain = (targetLen - accum).coerceAtLeast(0f)
            val ratio = if (seg > 0f) remain / seg else 0f
            val prev = pts[i]
            val px = (prev.x + (next.x - prev.x) * ratio) * size.width
            val py = (prev.y + (next.y - prev.y) * ratio) * size.height
            path.lineTo(px, py)
            break
        }
    }
    drawPath(
        path = path,
        color = color,
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

private data class StrokeEval(val passed: Boolean, val hint: String)

private fun evaluateStroke(user: List<StrokePt>, expected: KanjiStroke): StrokeEval {
    if (user.size < 2) {
        return StrokeEval(false, "Coretan terlalu pendek. Tarik garis lebih mantap.")
    }
    val uStart = user.first()
    val uEnd = user.last()
    val eStart = expected.points.first()
    val eEnd = expected.points.last()

    val startDist = hypot(uStart.x - eStart.x, uStart.y - eStart.y)
    val endDist = hypot(uEnd.x - eEnd.x, uEnd.y - eEnd.y)

    if (startDist > 0.28f) {
        return StrokeEval(false, "Titik mulai meleset. Ikuti titik merah untuk awal coretan.")
    }
    if (endDist > 0.34f) {
        // Check if drawn backwards
        val revStart = hypot(uStart.x - eEnd.x, uStart.y - eEnd.y)
        if (revStart < 0.24f) {
            return StrokeEval(false, "Arah coretan terbalik! Perhatikan urutan tarik garis.")
        }
        return StrokeEval(false, "Ujung coretan kurang tepat. Coba perpanjang atau sesuaikan arahnya.")
    }
    // Check direction vector similarity
    val ux = uEnd.x - uStart.x
    val uy = uEnd.y - uStart.y
    val ex = eEnd.x - eStart.x
    val ey = eEnd.y - eStart.y
    val uMag = sqrt(ux * ux + uy * uy).coerceAtLeast(0.001f)
    val eMag = sqrt(ex * ex + ey * ey).coerceAtLeast(0.001f)
    val cos = (ux * ex + uy * ey) / (uMag * eMag)
    if (cos < 0.25f) {
        return StrokeEval(false, "Arah garis kurang sesuai dengan aturan shodo kanji.")
    }
    return StrokeEval(true, "Benar!")
}
