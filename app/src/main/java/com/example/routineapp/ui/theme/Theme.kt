package com.example.routineapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Olive = Color(0xFF6B7D57)
private val Charcoal = Color(0xFF121212)

private val DarkColors = darkColorScheme(
    primary = Olive,
    secondary = Color(0xFFA7B49E),
    background = Charcoal,
    surface = Color(0xFF1A1A1A),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = Color(0xFFEDEDED),
    onSurface = Color(0xFFEDEDED)
)

private val LightColors = lightColorScheme(
    primary = Olive,
    secondary = Color(0xFF8AA07A),
    background = Color(0xFFF6F6F6),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF111111),
    onSurface = Color(0xFF111111)
)

@Composable
fun RoutineTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        typography = Typography(),
        content = content
    )
}
