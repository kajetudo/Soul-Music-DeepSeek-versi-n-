package com.tuapp.music.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFFBB86FC),
    background = Color(0xFF1E1E1E),
    surface = Color(0xFF2A2A2A),
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun MusicAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, content = content)
}
