package com.seven.crown.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val CrownColors = darkColorScheme(
    primary = RoyalGold,
    onPrimary = Obsidian,
    primaryContainer = SurfaceCharcoal,
    onPrimaryContainer = BrightGold,
    secondary = MetallicAmber,
    onSecondary = Obsidian,
    background = Obsidian,
    onBackground = PureWhite,
    surface = ObsidianRaised,
    onSurface = PureWhite,
    surfaceVariant = SurfaceCharcoal,
    onSurfaceVariant = MutedSilver,
    outline = RoyalGold,
)

private val CrownTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        letterSpacing = 1.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
    ),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 22.sp),
    labelLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        letterSpacing = 0.5.sp,
    ),
)

@Composable
fun SevenSCrownTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CrownColors,
        typography = CrownTypography,
        content = content,
    )
}
