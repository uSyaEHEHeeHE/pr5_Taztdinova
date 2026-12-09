package com.example.pr5_1_taztdinova.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class CollegeColorPalette {
    val lightPrimary = Color(0xFF5B4B8A)
    val lightOnPrimary = Color(0xFFFFFFFF)
    val lightPrimaryContainer = Color(0xFFE7E2F4)
    val lightOnPrimaryContainer = Color(0xFF231842)
    val lightSecondaryContainer = Color(0xFFEEEAF7)
    val lightOnSecondaryContainer = Color(0xFF332952)
    val lightBackground = Color(0xFFF6F5FA)
    val lightOnBackground = Color(0xFF1D1B22)
    val lightSurface = Color(0xFFFFFFFF)
    val lightOnSurface = Color(0xFF1D1B22)
    val lightOnSurfaceVariant = Color(0xFF595466)
    val lightOutline = Color(0xFFD6D0E3)

    val darkPrimary = Color(0xFFC5B8F2)
    val darkOnPrimary = Color(0xFF2B1D52)
    val darkPrimaryContainer = Color(0xFF3F3268)
    val darkOnPrimaryContainer = Color(0xFFE7E2F4)
    val darkSecondaryContainer = Color(0xFF2C2640)
    val darkOnSecondaryContainer = Color(0xFFDCD5F0)
    val darkBackground = Color(0xFF14131A)
    val darkOnBackground = Color(0xFFE6E3EE)
    val darkSurface = Color(0xFF1E1C26)
    val darkOnSurface = Color(0xFFE6E3EE)
    val darkOnSurfaceVariant = Color(0xFFB8B2C7)
    val darkOutline = Color(0xFF3F3A4F)
}

private val Palette = CollegeColorPalette()

private val LightCollegeScheme = lightColorScheme(
    primary = Palette.lightPrimary,
    onPrimary = Palette.lightOnPrimary,
    primaryContainer = Palette.lightPrimaryContainer,
    onPrimaryContainer = Palette.lightOnPrimaryContainer,
    secondaryContainer = Palette.lightSecondaryContainer,
    onSecondaryContainer = Palette.lightOnSecondaryContainer,
    background = Palette.lightBackground,
    onBackground = Palette.lightOnBackground,
    surface = Palette.lightSurface,
    onSurface = Palette.lightOnSurface,
    onSurfaceVariant = Palette.lightOnSurfaceVariant,
    outline = Palette.lightOutline
)

private val DarkCollegeScheme = darkColorScheme(
    primary = Palette.darkPrimary,
    onPrimary = Palette.darkOnPrimary,
    primaryContainer = Palette.darkPrimaryContainer,
    onPrimaryContainer = Palette.darkOnPrimaryContainer,
    secondaryContainer = Palette.darkSecondaryContainer,
    onSecondaryContainer = Palette.darkOnSecondaryContainer,
    background = Palette.darkBackground,
    onBackground = Palette.darkOnBackground,
    surface = Palette.darkSurface,
    onSurface = Palette.darkOnSurface,
    onSurfaceVariant = Palette.darkOnSurfaceVariant,
    outline = Palette.darkOutline
)

private val CollegeShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp)
)

private val CollegeTypography = Typography(
    headlineSmall = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 21.sp,
        lineHeight = 27.sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
fun CollegeTheme(
    darkMode: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkMode) {
        DarkCollegeScheme
    } else {
        LightCollegeScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = CollegeShapes,
        typography = CollegeTypography,
        content = content
    )
}
