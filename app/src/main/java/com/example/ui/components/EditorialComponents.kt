package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppTab
import com.example.ui.theme.BodyCharcoal
import com.example.ui.theme.CreamIvory
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.DisplaySerifFontFamily
import com.example.ui.theme.HairlineWarm
import com.example.ui.theme.InkBlack
import com.example.ui.theme.JapaneseSerifFontFamily
import com.example.ui.theme.MutedStone
import com.example.ui.theme.OutlineInk
import com.example.ui.theme.VermilionRed
import com.example.ui.theme.VermilionSoft
import java.text.NumberFormat
import java.util.Locale

fun formatIndonesianNumber(value: Int): String {
    val nf = NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"))
    return nf.format(value)
}

@Composable
fun EnsoCircleLogo(
    size: Dp = 44.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeW = this.size.minDimension * 0.115f
            val inset = strokeW * 0.6f
            // Outer organic brush enso arc (slightly open at top-right)
            drawArc(
                color = InkBlack,
                startAngle = -35f,
                sweepAngle = 318f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = Size(this.size.width - inset * 2, this.size.height - inset * 2),
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
            // Secondary dry-brush wispy accent line
            drawArc(
                color = InkBlack.copy(alpha = 0.55f),
                startAngle = 28f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(inset * 1.45f, inset * 1.45f),
                size = Size(this.size.width - inset * 2.9f, this.size.height - inset * 2.9f),
                style = Stroke(width = strokeW * 0.25f, cap = StrokeCap.Round)
            )
        }
        Text(
            text = "独立",
            color = VermilionRed,
            fontFamily = JapaneseSerifFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = (size.value * 0.31f).sp,
            letterSpacing = (-0.5).sp
        )
    }
}

@Composable
fun BrandHeaderBlock(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            EnsoCircleLogo(size = 44.dp)
            Column {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                color = InkBlack,
                                fontFamily = DisplaySerifFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 21.sp,
                                letterSpacing = 0.4.sp
                            )
                        ) {
                            append("DOKURITSU")
                        }
                        withStyle(
                            SpanStyle(
                                color = VermilionRed,
                                fontFamily = DisplaySerifFontFamily,
                                fontWeight = FontWeight.Black,
                                fontSize = 21.sp
                            )
                        ) {
                            append("!")
                        }
                    }
                )
                Text(
                    text = "PORTAL JLPT N5-N1 · BELAJAR MANDIRI",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = VermilionRed,
                        letterSpacing = 1.35.sp,
                        fontSize = 9.5.sp
                    )
                )
            }
        }
    }
}

@Composable
fun SubScreenTopBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    trailing: @Composable (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(CreamIvory)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = InkBlack
                )
            }
            Spacer(Modifier.width(4.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkBlack,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedStone,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            if (trailing != null) {
                trailing()
            }
        }
        HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
    }
}

@Composable
fun PrimaryPillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 22.dp, vertical = 14.dp)
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = VermilionRed,
            contentColor = CreamSurface,
            disabledContainerColor = HairlineWarm,
            disabledContentColor = MutedStone
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp, pressedElevation = 0.dp),
        contentPadding = contentPadding,
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun SecondaryOutlinePillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(horizontal = 20.dp, vertical = 14.dp)
) {
    OutlinedButton(
        onClick = onClick,
        shape = CircleShape,
        border = BorderStroke(1.dp, OutlineInk.copy(alpha = 0.55f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Transparent,
            contentColor = InkBlack
        ),
        contentPadding = contentPadding,
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun EditorialCard(
    modifier: Modifier = Modifier,
    containerColor: Color = CreamSurface,
    borderColor: Color = HairlineWarm,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(18.dp)
    val base = modifier
        .clip(shape)
        .background(containerColor)
        .border(BorderStroke(1.dp, borderColor), shape)
    val interactive = if (onClick != null) base.clickable(onClick = onClick) else base
    Box(modifier = interactive) {
        content()
    }
}

@Composable
fun SectionKicker(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = VermilionRed
) {
    Text(
        text = text.uppercase(Locale.ROOT),
        style = MaterialTheme.typography.labelSmall.copy(
            color = color,
            letterSpacing = 1.6.sp
        ),
        modifier = modifier
    )
}

@Composable
fun PillTag(
    text: String,
    containerColor: Color = VermilionSoft,
    contentColor: Color = VermilionRed,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = CircleShape,
        color = containerColor,
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium.copy(
                color = contentColor,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            maxLines = 1
        )
    }
}

@Composable
fun HonestProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    trackColor: Color = Color(0xFFEAE2D1),
    fillColor: Color = VermilionRed
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(CircleShape)
            .background(trackColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .height(6.dp)
                .clip(CircleShape)
                .background(fillColor)
        )
    }
}

@Composable
fun DokuritsuBottomNav(
    activeTab: AppTab,
    onSelectTab: (AppTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = CreamSurface,
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            HorizontalDivider(color = HairlineWarm, thickness = 1.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppTab.entries.forEach { tab ->
                    val isSelected = tab == activeTab
                    val activeIcon = when (tab) {
                        AppTab.HOME -> Icons.Filled.Home
                        AppTab.KANA -> Icons.Filled.Translate
                        AppTab.DOKKAI -> Icons.Filled.AutoStories
                        AppTab.TIMER -> Icons.Filled.Timer
                        AppTab.PROFILE -> Icons.Filled.Person
                    }
                    val inactiveIcon = when (tab) {
                        AppTab.HOME -> Icons.Outlined.Home
                        AppTab.KANA -> Icons.Outlined.Translate
                        AppTab.DOKKAI -> Icons.Outlined.AutoStories
                        AppTab.TIMER -> Icons.Outlined.Timer
                        AppTab.PROFILE -> Icons.Outlined.Person
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectTab(tab) }
                            .padding(vertical = 6.dp)
                            .testTag("nav_${tab.name.lowercase()}"),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(if (isSelected) VermilionSoft else Color.Transparent)
                                .padding(horizontal = 14.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isSelected) activeIcon else inactiveIcon,
                                contentDescription = tab.label,
                                tint = if (isSelected) VermilionRed else BodyCharcoal,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) VermilionRed else BodyCharcoal
                            ),
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
