package com.tuapp.music.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tuapp.music.data.LocalMusicRepository

@Composable
fun HomeScreen(songs: List<LocalMusicRepository.Song>,
               onSongClick: (LocalMusicRepository.Song) -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = "", onValueChange = {},
            placeholder = { Text("Search: Artistas, Álbumes...") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text("Escuchado Recientemente", color = Color.White,
            style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(songs) { s ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onSongClick(s) }
                        .padding(vertical = 6.dp)
                        .background(Color(0xFF2C2C2C), RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(s.title, color = Color.White)
                        Text(s.artist, color = Color(0xFFAAAAAA),
                            style = MaterialTheme.typography.labelSmall)
                    }
                    Text("${s.durationMs / 1000}s",
                        color = Color(0xFF999999))
                }
            }
        }
    }
}
