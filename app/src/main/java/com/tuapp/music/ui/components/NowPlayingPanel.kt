package com.tuapp.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tuapp.music.data.LocalMusicRepository

@Composable
fun NowPlayingPanel(song: LocalMusicRepository.Song?) {
    Column(
        Modifier
            .width(240.dp)
            .fillMaxHeight()
            .background(Color(0xFF262626))
            .padding(12.dp)
    ) {
        Box(
            Modifier.fillMaxWidth().aspectRatio(1f)
                .background(Color(0xFF3A3A3A), RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.height(12.dp))
        Text(song?.title ?: "Sin título", color = Color.White,
            style = MaterialTheme.typography.titleMedium)
        Text(song?.artist ?: "Artista", color = Color(0xFFAAAAAA),
            style = MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(12.dp))
        Text("Lyric", color = Color.White,
            style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(8.dp))
        Text("· Letra no disponible ·", color = Color(0xFF777777),
            style = MaterialTheme.typography.bodySmall)
    }
}
