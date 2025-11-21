package com.example.nesterovhomework.core_ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppColors(
    val primary: Color,
    val fontPrimary: Color,
    val primaryLight: Color,
    val primaryDark: Color,
    val error: Color,
    val positive: Color,
    val attention: Color,
    val backgroundPrimary: Color,
    val backgroundSecondary: Color,
    val backgroundTertiary: Color,
    val backgroundDisable: Color,
    val backgroundInvert: Color,
    val fontSecondary: Color,
    val fontDisable: Color,
    val fontPrimaryInvert: Color,
    val borderPrimary: Color,
    val borderSecondary: Color,
    val iconPrimary: Color,
    val iconSecondary: Color,
    val iconDisable: Color,
    val iconPrimaryInvert: Color
)

val LightAppColors = AppColors(
    primaryLight = PrimaryLight,
    primaryDark = PrimaryDark,
    error = DayError,
    positive = DayPositive,
    attention = DayAttention,
    backgroundSecondary = BackgroundDaySecondary,
    backgroundTertiary = BackgroundDayTertiary,
    backgroundDisable = BackgroundDayDisable,
    backgroundInvert = BackgroundDayInvert,
    fontSecondary = FontDaySecondary,
    fontDisable = FontDayDisable,
    fontPrimaryInvert = FontDayPrimaryInvert,
    borderPrimary = BorderDayPrimary,
    borderSecondary = BorderDaySecondary,
    iconPrimary = IconDayPrimary,
    iconSecondary = IconDaySecondary,
    iconDisable = IconDayDisable,
    iconPrimaryInvert = IconDayPrimaryInvert,
    primary = Primary,
    fontPrimary = FontDayPrimary,
    backgroundPrimary = BackgroundDayPrimary
)

val DarkAppColors = AppColors(
    primaryLight = PrimaryLight,
    primaryDark = PrimaryDark,
    error = DayError,
    positive = DayPositive,
    attention = DayAttention,
    backgroundSecondary = BackgroundDaySecondary,
    backgroundTertiary = BackgroundDayTertiary,
    backgroundDisable = BackgroundDayDisable,
    backgroundInvert = BackgroundDayInvert,
    fontSecondary = FontDaySecondary,
    fontDisable = FontDayDisable,
    fontPrimaryInvert = FontDayPrimaryInvert,
    borderPrimary = BorderDayPrimary,
    borderSecondary = BorderDaySecondary,
    iconPrimary = IconDayPrimary,
    iconSecondary = IconDaySecondary,
    iconDisable = IconDayDisable,
    iconPrimaryInvert = IconDayPrimaryInvert,
    primary = Primary,
    fontPrimary = FontDayPrimary,
    backgroundPrimary = BackgroundDayPrimary
)

val LocalAppColors = staticCompositionLocalOf { LightAppColors }

@Composable
fun NesterovHomeworkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkAppColors else LightAppColors

    CompositionLocalProvider(LocalAppColors provides colors) {
        MaterialTheme(
            colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme(),
            typography = AppTypography,
            shapes = AppThemeShapes,
            content = content
        )
    }
}

object AppTheme {
    val colors: AppColors
        @Composable
        get() = LocalAppColors.current
}