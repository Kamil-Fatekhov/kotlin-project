package com.kamil.playlistmaker.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PlaylistBlue = Color(0xFF3772E7)
val PlaylistInk = Color(0xFF1A1B22)
val PlaylistGrey = Color(0xFFAEAFB4)

private val PlaylistColors = lightColorScheme(
    primary = PlaylistBlue,
    onPrimary = Color.White,
    background = Color.White,
    onBackground = PlaylistInk,
    surface = Color.White,
    onSurface = PlaylistInk,
)

@Composable
fun PlaylistMakerTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = PlaylistColors, content = content)
}
