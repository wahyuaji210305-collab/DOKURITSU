package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DokuritsuColorScheme = lightColorScheme(
    primary = VermilionRed,
    onPrimary = CreamSurface,
    primaryContainer = VermilionSoft,
    onPrimaryContainer = VermilionDark,
    secondary = InkBlack,
    onSecondary = CreamIvory,
    secondaryContainer = CreamSurfaceVariant,
    onSecondaryContainer = InkBlack,
    tertiary = MatchaGreen,
    onTertiary = CreamSurface,
    tertiaryContainer = MatchaSoft,
    onTertiaryContainer = MatchaGreen,
    background = CreamIvory,
    onBackground = InkBlack,
    surface = CreamSurface,
    onSurface = InkBlack,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = BodyCharcoal,
    outline = HairlineWarm,
    outlineVariant = OutlineInk,
    error = VermilionDark,
    onError = CreamSurface
)

val DokuritsuShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DokuritsuTheme(
    content: @Composable () -> Unit
) {
    // Strictly preserve the cream ivory #FAF6EE editorial theme per user brief
    MaterialTheme(
        colorScheme = DokuritsuColorScheme,
        typography = DokuritsuTypography,
        shapes = DokuritsuShapes,
        content = content
    )
}
