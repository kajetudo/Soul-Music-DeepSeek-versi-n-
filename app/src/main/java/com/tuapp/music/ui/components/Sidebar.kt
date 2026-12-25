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
fun Sidebar(modifier: Modifier = Modifier, compact: Boolean = false) {
    Column(
        modifier = modifier
            .width(if (compact) 72.dp else 190.dp)
            .fillMaxHeight()
            .background(Color(0xFF202020))
            .padding(8.dp)
    ) {
        if (!compact) {
            Text("User - 0710", color = Color(0xFFBBBBBB), style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(8.dp))
        }
        SideItem(Icons.Default.Home, "Inicio", true, compact)
        SideItem(Icons.Default.Explore, "Explorar", false, compact)
        if (!compact) {
            Text("COLECCIÓN", color = Color(0xFF888888),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(top = 12.dp, bottom = 4.dp))
        }
        SideItem(Icons.Default.Radio, "Mixex & Radio", false, compact)
        SideItem(Icons.Default.Podcasts, "Podcast", false, compact)
        SideItem(Icons.Default.Person, "Artistas", false, compact)
        SideItem(Icons.Default.Album, "Álbumes", false, compact)
        SideItem(Icons.Default.MusicNote, "Canciones", false, compact)
        SideItem(Icons.Default.VideoLibrary, "Videos", false, compact)
        SideItem(Icons.Default.QueueMusic, "Playlists", false, compact)
    }
}

@Composable
private fun SideItem(icon: androidx.compose.ui.graphics.vector.ImageVector,
                     label: String, selected: Boolean, compact: Boolean) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(
                if (selected) Color(0xFF3A3A3A) else Color.Transparent,
                RoundedCornerShape(8.dp)
            )
            .padding(horizontal = if (compact) 0.dp else 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (compact) Arrangement.Center else Arrangement.Start
    ) {
        Icon(icon, null, tint = Color(0xFFCCCCCC), modifier = Modifier.size(20.dp))
        if (!compact) {
            Spacer(Modifier.width(8.dp))
            Text(label, color = Color(0xFFDDDDDD), style = MaterialTheme.typography.bodySmall)
        }
    }
}
