package com.example.pr5_taztdinova.ui.theme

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

class StoreStylePalette {
    val lightPrimary = Color(0xFF2E6B52)
    val lightOnPrimary = Color(0xFFFFFFFF)
    val lightPrimaryContainer = Color(0xFFD5EDE1)
    val lightOnPrimaryContainer = Color(0xFF0E3826)
    val lightSecondary = Color(0xFF4F6358)
    val lightSecondaryContainer = Color(0xFFE3EFE8)
    val lightOnSecondaryContainer = Color(0xFF1D3328)
    val lightTertiaryContainer = Color(0xFFF6E4D2)
    val lightOnTertiaryContainer = Color(0xFF5A3310)
    val lightBackground = Color(0xFFF3F6F4)
    val lightOnBackground = Color(0xFF18201C)
    val lightSurface = Color(0xFFFFFFFF)
    val lightOnSurface = Color(0xFF18201C)
    val lightSurfaceVariant = Color(0xFFE5ECE8)
    val lightOnSurfaceVariant = Color(0xFF4B5B53)
    val lightOutline = Color(0xFFC8D6CE)

    val darkPrimary = Color(0xFF7FD4AE)
    val darkOnPrimary = Color(0xFF063824)
    val darkPrimaryContainer = Color(0xFF184D38)
    val darkOnPrimaryContainer = Color(0xFFD5EDE1)
    val darkSecondary = Color(0xFFB3CCC0)
    val darkSecondaryContainer = Color(0xFF23382E)
    val darkOnSecondaryContainer = Color(0xFFD2E8DC)
    val darkTertiaryContainer = Color(0xFF4D341E)
    val darkOnTertiaryContainer = Color(0xFFF8DFC7)
    val darkBackground = Color(0xFF111715)
    val darkOnBackground = Color(0xFFE2EAE5)
    val darkSurface = Color(0xFF1A221F)
    val darkOnSurface = Color(0xFFE2EAE5)
    val darkSurfaceVariant = Color(0xFF26302C)
    val darkOnSurfaceVariant = Color(0xFFB5C4BC)
    val darkOutline = Color(0xFF3A4942)
}

private val Palette = StoreStylePalette()

private val LightStoreScheme = lightColorScheme(
    primary = Palette.lightPrimary,
    onPrimary = Palette.lightOnPrimary,
    primaryContainer = Palette.lightPrimaryContainer,
    onPrimaryContainer = Palette.lightOnPrimaryContainer,
    secondary = Palette.lightSecondary,
    secondaryContainer = Palette.lightSecondaryContainer,
    onSecondaryContainer = Palette.lightOnSecondaryContainer,
    tertiaryContainer = Palette.lightTertiaryContainer,
    onTertiaryContainer = Palette.lightOnTertiaryContainer,
    background = Palette.lightBackground,
    onBackground = Palette.lightOnBackground,
    surface = Palette.lightSurface,
    onSurface = Palette.lightOnSurface,
    surfaceVariant = Palette.lightSurfaceVariant,
    onSurfaceVariant = Palette.lightOnSurfaceVariant,
    outline = Palette.lightOutline
)

private val DarkStoreScheme = darkColorScheme(
    primary = Palette.darkPrimary,
    onPrimary = Palette.darkOnPrimary,
    primaryContainer = Palette.darkPrimaryContainer,
    onPrimaryContainer = Palette.darkOnPrimaryContainer,
    secondary = Palette.darkSecondary,
    secondaryContainer = Palette.darkSecondaryContainer,
    onSecondaryContainer = Palette.darkOnSecondaryContainer,
    tertiaryContainer = Palette.darkTertiaryContainer,
    onTertiaryContainer = Palette.darkOnTertiaryContainer,
    background = Palette.darkBackground,
    onBackground = Palette.darkOnBackground,
    surface = Palette.darkSurface,
    onSurface = Palette.darkOnSurface,
    surfaceVariant = Palette.darkSurfaceVariant,
    onSurfaceVariant = Palette.darkOnSurfaceVariant,
    outline = Palette.darkOutline
)

private val StoreShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp)
)

private val StoreTypography = Typography(
    headlineSmall = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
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
fun StoreTheme(
    darkMode: Boolean,
    content: @Composable () -> Unit
) {
    val scheme = if (darkMode) {
        DarkStoreScheme
    } else {
        LightStoreScheme
    }

    MaterialTheme(
        colorScheme = scheme,
        shapes = StoreShapes,
        typography = StoreTypography,
        content = content
    )
}
