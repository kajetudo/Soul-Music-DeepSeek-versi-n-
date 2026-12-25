package com.tuapp.music.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun HomeScreen(
    songs: List<LocalMusicRepository.Song>,
    onSongClick: (LocalMusicRepository.Song) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = "", onValueChange = {},
            placeholder = { Text("Search: Artistas, Álbumes, Eps, Singles, Podcast") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF555555),
                unfocusedBorderColor = Color(0xFF444444),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White
            )
        )
        Spacer(Modifier.height(16.dp))
        Text("Escuchado Recientemente", color = Color.White,
            style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(songs.take(12)) { s ->
                RecentCard(s, onSongClick)
            }
        }

        Spacer(Modifier.height(20.dp))
        Text("Recomendados", color = Color.White,
            style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(songs) { s ->
                RecommendCard(s, onSongClick)
            }
        }
    }
}

@Composable
private fun RecentCard(s: LocalMusicRepository.Song, onClick: (LocalMusicRepository.Song) -> Unit) {
    Row(
        Modifier
            .width(220.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF262626))
            .clickable { onClick(s) }
            .padding(8.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        val bmp = LocalMusicRepository.getArtwork(s.id)
        if (bmp != null) {
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp))
            )
        } else {
            Box(Modifier.size(48.dp).background(Color(0xFF3A3A3A), RoundedCornerShape(8.dp)))
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(s.title, color = Color.White, maxLines = 1,
                style = MaterialTheme.typography.bodySmall)
            Text(s.artist, color = Color(0xFFAAAAAA), maxLines = 1,
                style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun RecommendCard(s: LocalMusicRepository.Song, onClick: (LocalMusicRepository.Song) -> Unit) {
    Column(
        Modifier
            .width(150.dp)
            .clickable { onClick(s) }
    ) {
        val bmp = LocalMusicRepository.getArtwork(s.id)
        if (bmp != null) {
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(14.dp))
            )
        } else {
            Box(
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(Color(0xFF2E2E2E), RoundedCornerShape(14.dp))
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(s.title, color = Color.White, maxLines = 1,
            style = MaterialTheme.typography.bodySmall)
        Text(s.artist, color = Color(0xFFAAAAAA), maxLines = 1,
            style = MaterialTheme.typography.labelSmall)
    }
}
