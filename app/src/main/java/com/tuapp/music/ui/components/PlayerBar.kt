package com.tuapp.music.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.tuapp.music.data.LocalMusicRepository

@Composable
fun PlayerBar(
    song: LocalMusicRepository.Song?,
    isPlaying: Boolean,
    progress: Float,
    onPlayPause: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "progress")

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xDD242424), Color(0xEE1A1A1A))
                )
            )
    ) {
        Column(Modifier.padding(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val bmp = song?.let { LocalMusicRepository.getArtwork(it.id) }
                if (bmp != null) {
                    Image(
                        bitmap = bmp.asImageBitmap(),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(48.dp).clip(RoundedCornerShape(10.dp))
                    )
                } else {
                    Box(Modifier.size(48.dp).background(Color(0xFF3A3A3A), RoundedCornerShape(10.dp)))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(song?.title ?: "Sin reproducción", color = Color.White,
                        style = MaterialTheme.typography.bodyMedium, maxLines = 1)
                    Text(song?.artist ?: "—", color = Color(0xFFB0B0B0),
                        style = MaterialTheme.typography.labelSmall, maxLines = 1)
                }
                IconButton(onClick = {}) { Icon(Icons.Default.Shuffle, null, tint = Color.White) }
                IconButton(onClick = {}) { Icon(Icons.Default.SkipPrevious, null, tint = Color.White) }
                IconButton(onClick = onPlayPause) {
                    Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, null, tint = Color.White)
                }
                IconButton(onClick = {}) { Icon(Icons.Default.SkipNext, null, tint = Color.White) }
                IconButton(onClick = {}) { Icon(Icons.Default.Repeat, null, tint = Color.White) }
            }
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp).height(3.dp),
                color = Color(0xFFE0E0E0),
                trackColor = Color(0xFF404040)
            )
        }
    }
}
