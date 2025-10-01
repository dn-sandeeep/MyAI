package com.sandeep.geminiapitesting.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF353ff2),
    onPrimary = Color.White,
    secondary = Color(0xFF353ff2),
    onSecondary = Color.White,
    background = Color(0xFF121212),
    surface = Color(0xFFb160f0),
    onSurface = Color.White,
)


@Composable
fun GeminiAPITestingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
