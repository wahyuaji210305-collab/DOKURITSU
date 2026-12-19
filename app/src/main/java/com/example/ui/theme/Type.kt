package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val DisplaySerifFontFamily = FontFamily(
    Font(R.font.playfair_display, FontWeight.Normal),
    Font(R.font.playfair_display, FontWeight.Medium),
    Font(R.font.playfair_display, FontWeight.SemiBold),
    Font(R.font.playfair_display, FontWeight.Bold),
    Font(R.font.playfair_display, FontWeight.ExtraBold),
    Font(R.font.playfair_display, FontWeight.Black)
)

val BodySansFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val JapaneseSerifFontFamily = FontFamily(
    Font(R.font.noto_serif_jp, FontWeight.Normal),
    Font(R.font.noto_serif_jp, FontWeight.Medium),
    Font(R.font.noto_serif_jp, FontWeight.Bold)
)

val DokuritsuTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = DisplaySerifFontFamily,
        fontWeight = FontWeight.Black,
        fontSize = 54.sp,
        lineHeight = 52.sp,
        letterSpacing = (-1.5).sp,
        color = InkBlack
    ),
    displayMedium = TextStyle(
        fontFamily = DisplaySerifFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.8).sp,
        color = InkBlack
    ),
    displaySmall = TextStyle(
        fontFamily = DisplaySerifFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.3).sp,
        color = InkBlack
    ),
    headlineLarge = TextStyle(
        fontFamily = DisplaySerifFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        color = InkBlack
    ),
    headlineMedium = TextStyle(
        fontFamily = DisplaySerifFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        color = InkBlack
    ),
    headlineSmall = TextStyle(
        fontFamily = DisplaySerifFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        color = InkBlack
    ),
    titleLarge = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        color = InkBlack
    ),
    titleMedium = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 21.sp,
        color = InkBlack
    ),
    titleSmall = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        color = InkBlack
    ),
    bodyLarge = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp,
        color = BodyCharcoal
    ),
    bodyMedium = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.5.sp,
        lineHeight = 20.sp,
        color = BodyCharcoal
    ),
    bodySmall = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 17.sp,
        color = MutedStone
    ),
    labelLarge = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 13.5.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.2.sp
    ),
    labelMedium = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.5.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.6.sp
    ),
    labelSmall = TextStyle(
        fontFamily = BodySansFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.6.sp
    )
)

val HeroItalicSerifStyle = TextStyle(
    fontFamily = DisplaySerifFontFamily,
    fontStyle = FontStyle.Italic,
    fontWeight = FontWeight.Normal,
    fontSize = 19.sp,
    lineHeight = 26.sp,
    color = BodyCharcoal
)
