package com.techstore.catalog.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Primary80 = Color(0xFF00B4D8)
val Primary40 = Color(0xFF0077B6)
val PrimaryContainer = Color(0xFF023E8A)

val Secondary80 = Color(0xFF90E0EF)
val Secondary40 = Color(0xFF0096C7)

val Tertiary80 = Color(0xFF00F5FF)
val Tertiary40 = Color(0xFF00B4D8)

val SurfaceDark = Color(0xFF0A0E1A)
val SurfaceVariantDark = Color(0xFF111827)
val OnSurfaceDark = Color(0xFFE2E8F0)

val SurfaceLight = Color(0xFFF0F4FF)
val OnSurfaceLight = Color(0xFF0A0E1A)

private val DarkColorScheme = darkColorScheme(
    primary = Primary80,
    onPrimary = Color(0xFF000D1A),
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = Color(0xFFB3E5FC),
    secondary = Secondary80,
    onSecondary = Color(0xFF000D1A),
    secondaryContainer = Color(0xFF004E6A),
    onSecondaryContainer = Color(0xFFB3E5FC),
    tertiary = Tertiary80,
    onTertiary = Color(0xFF000D1A),
    background = SurfaceDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceVariantDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = Color(0xFF1A2235),
    onSurfaceVariant = Color(0xFFB0BEC5),
    outline = Color(0xFF37474F),
    error = Color(0xFFFF6B6B),
    onError = Color(0xFF1A0000)
)

private val LightColorScheme = lightColorScheme(
    primary = Primary40,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD0EEFF),
    onPrimaryContainer = Color(0xFF001E30),
    secondary = Secondary40,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFBEE9FF),
    onSecondaryContainer = Color(0xFF001F2A),
    tertiary = Tertiary40,
    onTertiary = Color.White,
    background = SurfaceLight,
    onBackground = OnSurfaceLight,
    surface = Color.White,
    onSurface = OnSurfaceLight,
    surfaceVariant = Color(0xFFDCE8FF),
    onSurfaceVariant = Color(0xFF3A4A5C),
    outline = Color(0xFF7A90A4),
    error = Color(0xFFD32F2F),
    onError = Color.White
)

@Composable
fun TechStoreCatalogTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
