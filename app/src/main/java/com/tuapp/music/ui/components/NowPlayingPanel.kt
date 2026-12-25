package com.tuapp.music.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.tuapp.music.data.LocalMusicRepository

@Composable
fun NowPlayingPanel(song: LocalMusicRepository.Song?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(300.dp)
            .fillMaxHeight()
            .background(Color(0xFF1B1B1B))
            .padding(16.dp)
    ) {
        val bmp = song?.let { LocalMusicRepository.getArtwork(it.id) }
        if (bmp != null) {
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(16.dp))
            )
        } else {
            Box(Modifier.fillMaxWidth().aspectRatio(1f)
                .background(Color(0xFF2E2E2E), RoundedCornerShape(16.dp)))
        }
        Spacer(Modifier.height(16.dp))
        Text(song?.title ?: "Sin título", color = Color.White,
            style = MaterialTheme.typography.titleLarge, maxLines = 2)
        Text(song?.artist ?: "Artista", color = Color(0xFFB0B0B0),
            style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(16.dp))
        Text("Lyric", color = Color.White, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        val lyrics = song?.lyrics?.trim().orEmpty()
        if (lyrics.isEmpty()) {
            Text("· Letra no disponible ·", color = Color(0xFF777777),
                style = MaterialTheme.typography.bodySmall)
        } else {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                lyrics.split("\n").forEach { line ->
                    Text(
                        line,
                        color = if (line.isNotBlank()) Color(0xFFE0E0E0) else Color.Transparent,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}
