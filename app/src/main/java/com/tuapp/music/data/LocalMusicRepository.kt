package com.tuapp.music.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.provider.MediaStore
import android.util.LruCache

object LocalMusicRepository {

    data class Song(
        val id: Long,
        val title: String,
        val artist: String,
        val album: String,
        val durationMs: Long,
        val uri: Uri,
        val lyrics: String? = null
    )

    private val artCache = LruCache<Long, Bitmap>(50)

    fun loadLocalAudio(context: Context): List<Song> {
        val list = mutableListOf<Song>()
        val projection = arrayOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST,
            MediaStore.Audio.Media.ALBUM,
            MediaStore.Audio.Media.DURATION
        )
        val selection = "${MediaStore.Audio.Media.IS_MUSIC} != 0"
        val cursor = context.contentResolver.query(
            MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
            projection, selection, null,
            "${MediaStore.Audio.Media.TITLE} ASC"
        )
        cursor?.use {
            val idCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val titleCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
            val artistCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
            val albumCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM)
            val durCol = it.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)

            while (it.moveToNext()) {
                val id = it.getLong(idCol)
                val uri = android.content.ContentUris.withAppendedId(
                    MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, id
                )
                val mmr = MediaMetadataRetriever()
                var lyrics: String? = null
                var embeddedArt: Bitmap? = null
                try {
                    mmr.setDataSource(context, uri)
                    lyrics = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_GENRE)
                        ?.takeIf { false } // placeholder
                    val pic = mmr.embeddedPicture
                    if (pic != null) {
                        embeddedArt = BitmapFactory.decodeByteArray(pic, 0, pic.size)
                    }
                    lyrics = mmr.extractMetadata(34) // METADATA_KEY_LYRICS (API 30+)
                } catch (_: Exception) {}

                mmr.release()

                if (embeddedArt != null) artCache.put(id, embeddedArt)

                list.add(
                    Song(
                        id = id,
                        title = it.getString(titleCol) ?: "Desconocido",
                        artist = it.getString(artistCol) ?: "Artista desconocido",
                        album = it.getString(albumCol) ?: "Álbum desconocido",
                        durationMs = it.getLong(durCol),
                        uri = uri,
                        lyrics = lyrics
                    )
                )
            }
        }
        return list
    }

    fun getArtwork(id: Long): Bitmap? = artCache.get(id)
}
