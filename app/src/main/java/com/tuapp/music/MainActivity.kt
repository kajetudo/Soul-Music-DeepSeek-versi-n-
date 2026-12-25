package com.tuapp.music

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.tuapp.music.data.LocalMusicRepository
import com.tuapp.music.ui.components.*
import com.tuapp.music.ui.screens.HomeScreen
import com.tuapp.music.ui.theme.MusicAppTheme

class MainActivity : ComponentActivity() {

    private lateinit var player: ExoPlayer
    private var songs by mutableStateOf<List<LocalMusicRepository.Song>>(emptyList())
    private var currentSong by mutableStateOf<LocalMusicRepository.Song?>(null)
    private var isPlaying by mutableStateOf(false)
    private var progress by mutableStateOf(0f)

    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> if (granted) loadSongs() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        player = ExoPlayer.Builder(this).build()

        val perm = if (Build.VERSION.SDK_INT >= 33)
            Manifest.permission.READ_MEDIA_AUDIO
        else
            Manifest.permission.READ_EXTERNAL_STORAGE
        requestPermission.launch(perm)

        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(playing: Boolean) {
                isPlaying = playing
            }
        })

        setContent {
            MusicAppTheme {
                val config = LocalConfiguration.current
                val isLandscape = config.screenWidthDp > config.screenHeightDp

                Box(Modifier.fillMaxSize().background(Color(0xFF181818))) {
                    Row(Modifier.fillMaxSize()) {
                        Sidebar(compact = !isLandscape)
                        Box(Modifier.weight(1f).fillMaxHeight()) {
                            HomeScreen(songs) { s ->
                                currentSong = s
                                player.setMediaItem(MediaItem.fromUri(s.uri))
                                player.prepare()
                                player.play()
                            }
                        }
                        if (isLandscape) {
                            NowPlayingPanel(currentSong)
                        }
                    }
                    PlayerBar(
                        song = currentSong,
                        isPlaying = isPlaying,
                        progress = progress,
                        onPlayPause = {
                            if (player.isPlaying) player.pause() else player.play()
                        },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }

                // Actualizar progreso
                LaunchedEffect(player) {
                    while (true) {
                        val dur = player.duration
                        if (dur > 0) {
                            progress = (player.currentPosition.toFloat() / dur.toFloat()).coerceIn(0f, 1f)
                        }
                        kotlinx.coroutines.delay(500)
                    }
                }
            }
        }
    }

    private fun loadSongs() {
        songs = LocalMusicRepository.loadLocalAudio(this)
    }

    override fun onDestroy() {
        player.release()
        super.onDestroy()
    }
}
