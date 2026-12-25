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

@Composable
fun Sidebar() {
    Column(
        modifier = Modifier
            .width(180.dp)
            .fillMaxHeight()
            .background(Color(0xFF2A2A2A))
            .padding(12.dp)
    ) {
        Text("User - 0710", color = Color(0xFFBBBBBB),
            style = MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(12.dp))
        SideItem(Icons.Default.Home, "Inicio", true)
        SideItem(Icons.Default.Explore, "Explorar")
        Text("COLECCIÓN", color = Color(0xFF888888),
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(top = 12.dp, bottom = 4.dp))
        SideItem(Icons.Default.Radio, "Mixex & Radio")
        SideItem(Icons.Default.Podcasts, "Podcast")
        SideItem(Icons.Default.Person, "Artistas")
        SideItem(Icons.Default.Album, "Álbumes")
        SideItem(Icons.Default.MusicNote, "Canciones")
        SideItem(Icons.Default.VideoLibrary, "Videos")
        SideItem(Icons.Default.QueueMusic, "Playlists")
    }
}

@Composable
private fun SideItem(icon: androidx.compose.ui.graphics.vector.ImageVector,
                     label: String, selected: Boolean = false) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(
                if (selected) Color(0xFF3A3A3A) else Color.Transparent,
                RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Color(0xFFCCCCCC), modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(label, color = Color(0xFFDDDDDD),
            style = MaterialTheme.typography.bodySmall)
    }
}
