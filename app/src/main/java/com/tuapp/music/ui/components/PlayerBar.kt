package com.tuapp.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tuapp.music.data.LocalMusicRepository

@Composable
fun PlayerBar(song: LocalMusicRepository.Song?,
              onPlayPause: () -> Unit,
              modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .height(64.dp)
            .background(Color(0xFF2E2E2E), RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(44.dp)
            .background(Color(0xFF444444), RoundedCornerShape(8.dp)))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(song?.title ?: "Sin reproducción",
                color = Color.White, style = MaterialTheme.typography.bodyMedium)
            Text(song?.artist ?: "—",
                color = Color(0xFFAAAAAA), style = MaterialTheme.typography.labelSmall)
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.Shuffle, null, tint = Color.White)
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.SkipPrevious, null, tint = Color.White)
        }
        IconButton(onClick = onPlayPause) {
            Icon(Icons.Default.PlayArrow, null, tint = Color.White)
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.SkipNext, null, tint = Color.White)
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.Repeat, null, tint = Color.White)
        }
    }
}
