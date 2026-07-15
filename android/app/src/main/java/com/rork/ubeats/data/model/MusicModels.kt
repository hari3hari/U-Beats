package com.rork.ubeats.data.model

import kotlinx.serialization.Serializable

enum class AudioQuality(val label: String, val bitrate: String) {
    NORMAL("128 kbps", "128"),
    HIGH("320 kbps", "320"),
    LOSSLESS_FLAC("FLAC", "1411"),
    LOSSLESS_ALAC("ALAC", "1411"),
    LOSSLESS_WAV("WAV", "1536");

    val isLossless: Boolean get() = this == LOSSLESS_FLAC || this == LOSSLESS_ALAC || this == LOSSLESS_WAV
}

enum class AudioFormat(val ext: String, val mime: String) {
    MP3("mp3", "audio/mpeg"),
    AAC("aac", "audio/aac"),
    FLAC("flac", "audio/flac"),
    ALAC("m4a", "audio/mp4"),
    WAV("wav", "audio/wav")
}

@Serializable
data class Track(
    val id: String,
    val title: String,
    val artistId: String,
    val artistName: String,
    val albumId: String,
    val albumTitle: String,
    val albumArtUrl: String,
    val audioUrl: String,
    val durationMs: Long = 0L,
    val format: AudioFormat = AudioFormat.MP3,
    val quality: AudioQuality = AudioQuality.HIGH,
    val genre: String = "",
    val releaseDate: String = "",
    val playCount: Long = 0L,
    val isExplicit: Boolean = false,
    val lyrics: String = "",
    val isFavorite: Boolean = false,
    val isDownloaded: Boolean = false
) {
    val durationFormatted: String
        get() {
            val totalSeconds = durationMs / 1000
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            return "%d:%02d".format(minutes, seconds)
        }

    val qualityBadge: String
        get() = when (quality) {
            AudioQuality.LOSSLESS_FLAC -> "FLAC"
            AudioQuality.LOSSLESS_ALAC -> "ALAC"
            AudioQuality.LOSSLESS_WAV -> "WAV"
            AudioQuality.HIGH -> "320"
            AudioQuality.NORMAL -> "128"
        }
}

@Serializable
data class Album(
    val id: String,
    val title: String,
    val artistId: String,
    val artistName: String,
    val coverUrl: String,
    val year: Int = 2025,
    val genre: String = "",
    val trackCount: Int = 0,
    val tracks: List<Track> = emptyList(),
    val isFeatured: Boolean = false
)

@Serializable
data class Artist(
    val id: String,
    val name: String,
    val imageUrl: String,
    val bio: String = "",
    val monthlyListeners: Long = 0L,
    val verified: Boolean = false,
    val genres: List<String> = emptyList(),
    val albums: List<Album> = emptyList(),
    val topTracks: List<Track> = emptyList()
)

@Serializable
data class Playlist(
    val id: String,
    val title: String,
    val description: String,
    val coverUrl: String,
    val trackIds: List<String> = emptyList(),
    val trackCount: Int = 0,
    val isUserCreated: Boolean = false,
    val createdAt: String = ""
)

data class QueueItem(
    val track: Track,
    val position: Int
)
