package com.rork.ubeats.data

import com.rork.ubeats.data.model.Album
import com.rork.ubeats.data.model.Artist
import com.rork.ubeats.data.model.AudioFormat
import com.rork.ubeats.data.model.AudioQuality
import com.rork.ubeats.data.model.Playlist
import com.rork.ubeats.data.model.Track

/**
 * Sample music catalog using royalty-free / public-domain audio sources.
 * All tracks point to Internet Archive and similar legal sources.
 */
object MusicRepository {

    // Royalty-free audio sample URLs (Internet Archive / public domain)
    private const val SAMPLE_AUDIO_1 = "https://archive.org/download/MLKDream/MLKDream_512kb.mp3"
    private const val SAMPLE_AUDIO_2 = "https://archive.org/download/MartinLutherKing-IHaveADream/MartinLutherKing-IHaveADream.mp3"
    private const val SAMPLE_AUDIO_3 = "https://archive.org/download/testmp3testmp3/testmp3.mp3"

    // Placeholder album art — gradient-generated via UI
    private const val ART_BASE = "https://picsum.photos/seed"

    private fun art(seed: String): String = "$ART_BASE/$seed/400/400"

    val artists: List<Artist> = listOf(
        Artist(
            id = "a1",
            name = "Luna Vega",
            imageUrl = art("lunavega"),
            bio = "Electronic producer crafting dreamy soundscapes from her bedroom studio in Lisbon. Her music blends ambient textures with driving beats.",
            monthlyListeners = 248_500,
            verified = true,
            genres = listOf("Electronic", "Ambient", "Dream Pop")
        ),
        Artist(
            id = "a2",
            name = "The Midnight Collective",
            imageUrl = art("midnightcol"),
            bio = "A five-piece jazz fusion band from New Orleans pushing boundaries between traditional jazz and modern electronic production.",
            monthlyListeners = 156_200,
            verified = true,
            genres = listOf("Jazz", "Fusion", "Experimental")
        ),
        Artist(
            id = "a3",
            name = "Kai Rivers",
            imageUrl = art("kairivers"),
            bio = "Singer-songwriter from Nashville. Acoustic-driven folk with heartfelt storytelling and raw, honest vocals.",
            monthlyListeners = 89_300,
            verified = false,
            genres = listOf("Folk", "Acoustic", "Indie")
        ),
        Artist(
            id = "a4",
            name = "Nova Sound",
            imageUrl = art("novasound"),
            bio = "Lo-fi hip-hop producer from Tokyo. Creating chill beats for studying, relaxing, and late-night drives.",
            monthlyListeners = 412_800,
            verified = true,
            genres = listOf("Lo-Fi", "Hip-Hop", "Chill")
        ),
        Artist(
            id = "a5",
            name = "Echo Park",
            imageUrl = art("echopark"),
            bio = "Indie rock quartet from LA. Garage rock energy with shoegaze atmospherics and soaring melodies.",
            monthlyListeners = 67_400,
            verified = false,
            genres = listOf("Indie Rock", "Shoegaze", "Alternative")
        ),
        Artist(
            id = "a6",
            name = "Aria Stone",
            imageUrl = art("ariastone"),
            bio = "Classically trained pianist and composer. Modern classical pieces blending piano with subtle electronic elements.",
            monthlyListeners = 192_600,
            verified = true,
            genres = listOf("Classical", "Piano", "Contemporary")
        )
    )

    val albums: List<Album> = listOf(
        Album(
            id = "al1",
            title = "Neon Dreams",
            artistId = "a1",
            artistName = "Luna Vega",
            coverUrl = art("neondreams"),
            year = 2025,
            genre = "Electronic",
            trackCount = 4,
            isFeatured = true
        ),
        Album(
            id = "al2",
            title = "Midnight Sessions Vol. II",
            artistId = "a2",
            artistName = "The Midnight Collective",
            coverUrl = art("midnight2"),
            year = 2025,
            genre = "Jazz",
            trackCount = 3,
            isFeatured = true
        ),
        Album(
            id = "al3",
            title = "Whispered Truths",
            artistId = "a3",
            artistName = "Kai Rivers",
            coverUrl = art("whispered"),
            year = 2024,
            genre = "Folk",
            trackCount = 3
        ),
        Album(
            id = "al4",
            title = "Tokyo Nights",
            artistId = "a4",
            artistName = "Nova Sound",
            coverUrl = art("tokyonights"),
            year = 2025,
            genre = "Lo-Fi",
            trackCount = 4,
            isFeatured = true
        ),
        Album(
            id = "al5",
            title = "Static Bloom",
            artistId = "a5",
            artistName = "Echo Park",
            coverUrl = art("staticbloom"),
            year = 2025,
            genre = "Indie Rock",
            trackCount = 3
        ),
        Album(
            id = "al6",
            title = "Silent Reverie",
            artistId = "a6",
            artistName = "Aria Stone",
            coverUrl = art("silentrev"),
            year = 2024,
            genre = "Classical",
            trackCount = 3
        )
    )

    val tracks: List<Track> = listOf(
        // Luna Vega — Neon Dreams
        Track("t1", "Neon Skyline", "a1", "Luna Vega", "al1", "Neon Dreams", art("neondreams"), SAMPLE_AUDIO_3, 214_000, AudioFormat.MP3, AudioQuality.HIGH, "Electronic", "2025-03-15", 1_200_000, false, "[Verse 1]\nCity lights blur into neon streams\nEvery heartbeat echoes through the streets\n\n[Chorus]\nWe are the skyline, burning bright\nNeon dreams in the velvet night"),
        Track("t2", "Velvet Pulse", "a1", "Luna Vega", "al1", "Neon Dreams", art("neondreams"), SAMPLE_AUDIO_3, 198_000, AudioFormat.FLAC, AudioQuality.LOSSLESS_FLAC, "Electronic", "2025-03-15", 890_000),
        Track("t3", "Afterglow", "a1", "Luna Vega", "al1", "Neon Dreams", art("neondreams"), SAMPLE_AUDIO_3, 243_000, AudioFormat.MP3, AudioQuality.HIGH, "Electronic", "2025-03-15", 567_000),
        Track("t4", "Lucid", "a1", "Luna Vega", "al1", "Neon Dreams", art("neondreams"), SAMPLE_AUDIO_3, 187_000, AudioFormat.ALAC, AudioQuality.LOSSLESS_ALAC, "Electronic", "2025-03-15", 445_000),

        // The Midnight Collective — Midnight Sessions Vol. II
        Track("t5", "Blue Hour", "a2", "The Midnight Collective", "al2", "Midnight Sessions Vol. II", art("midnight2"), SAMPLE_AUDIO_3, 312_000, AudioFormat.FLAC, AudioQuality.LOSSLESS_FLAC, "Jazz", "2025-02-20", 780_000),
        Track("t6", "Brass & Shadows", "a2", "The Midnight Collective", "al2", "Midnight Sessions Vol. II", art("midnight2"), SAMPLE_AUDIO_3, 278_000, AudioFormat.MP3, AudioQuality.HIGH, "Jazz", "2025-02-20", 534_000),
        Track("t7", "Voodoo Sunrise", "a2", "The Midnight Collective", "al2", "Midnight Sessions Vol. II", art("midnight2"), SAMPLE_AUDIO_3, 356_000, AudioFormat.WAV, AudioQuality.LOSSLESS_WAV, "Jazz", "2025-02-20", 612_000),

        // Kai Rivers — Whispered Truths
        Track("t8", "Paper Boats", "a3", "Kai Rivers", "al3", "Whispered Truths", art("whispered"), SAMPLE_AUDIO_3, 224_000, AudioFormat.MP3, AudioQuality.HIGH, "Folk", "2024-11-10", 423_000),
        Track("t9", "Hollow Wood", "a3", "Kai Rivers", "al3", "Whispered Truths", art("whispered"), SAMPLE_AUDIO_3, 267_000, AudioFormat.MP3, AudioQuality.HIGH, "Folk", "2024-11-10", 298_000),
        Track("t10", "Gone Like Rain", "a3", "Kai Rivers", "al3", "Whispered Truths", art("whispered"), SAMPLE_AUDIO_3, 195_000, AudioFormat.FLAC, AudioQuality.LOSSLESS_FLAC, "Folk", "2024-11-10", 367_000),

        // Nova Sound — Tokyo Nights
        Track("t11", "Rainy Day in Shibuya", "a4", "Nova Sound", "al4", "Tokyo Nights", art("tokyonights"), SAMPLE_AUDIO_3, 174_000, AudioFormat.MP3, AudioQuality.HIGH, "Lo-Fi", "2025-04-01", 2_100_000),
        Track("t12", "2 AM Study Session", "a4", "Nova Sound", "al4", "Tokyo Nights", art("tokyonights"), SAMPLE_AUDIO_3, 203_000, AudioFormat.MP3, AudioQuality.HIGH, "Lo-Fi", "2025-04-01", 1_800_000),
        Track("t13", "Cherry Blossom Sway", "a4", "Nova Sound", "al4", "Tokyo Nights", art("tokyonights"), SAMPLE_AUDIO_3, 189_000, AudioFormat.FLAC, AudioQuality.LOSSLESS_FLAC, "Lo-Fi", "2025-04-01", 1_560_000),
        Track("t14", "Neon Alley", "a4", "Nova Sound", "al4", "Tokyo Nights", art("tokyonights"), SAMPLE_AUDIO_3, 216_000, AudioFormat.MP3, AudioQuality.HIGH, "Lo-Fi", "2025-04-01", 1_340_000),

        // Echo Park — Static Bloom
        Track("t15", "Fuzzed Out", "a5", "Echo Park", "al5", "Static Bloom", art("staticbloom"), SAMPLE_AUDIO_3, 234_000, AudioFormat.MP3, AudioQuality.HIGH, "Indie Rock", "2025-05-18", 189_000),
        Track("t16", "Drowning in Reverb", "a5", "Echo Park", "al5", "Static Bloom", art("staticbloom"), SAMPLE_AUDIO_3, 278_000, AudioFormat.MP3, AudioQuality.HIGH, "Indie Rock", "2025-05-18", 156_000),
        Track("t17", "Wash Out", "a5", "Echo Park", "al5", "Static Bloom", art("staticbloom"), SAMPLE_AUDIO_3, 201_000, AudioFormat.WAV, AudioQuality.LOSSLESS_WAV, "Indie Rock", "2025-05-18", 134_000),

        // Aria Stone — Silent Reverie
        Track("t18", "Nocturne in C Minor", "a6", "Aria Stone", "al6", "Silent Reverie", art("silentrev"), SAMPLE_AUDIO_3, 287_000, AudioFormat.FLAC, AudioQuality.LOSSLESS_FLAC, "Classical", "2024-09-05", 678_000),
        Track("t19", "Whispers of Dawn", "a6", "Aria Stone", "al6", "Silent Reverie", art("silentrev"), SAMPLE_AUDIO_3, 324_000, AudioFormat.FLAC, AudioQuality.LOSSLESS_FLAC, "Classical", "2024-09-05", 543_000),
        Track("t20", "Echoes", "a6", "Aria Stone", "al6", "Silent Reverie", art("silentrev"), SAMPLE_AUDIO_3, 256_000, AudioFormat.ALAC, AudioQuality.LOSSLESS_ALAC, "Classical", "2024-09-05", 421_000)
    )

    val playlists: List<Playlist> = listOf(
        Playlist("p1", "Chill Vibes", "Perfect for relaxing evenings and study sessions", art("chillvibes"), listOf("t11", "t12", "t13", "t14", "t18", "t19"), 6),
        Playlist("p2", "Late Night Drive", "Synth-driven tracks for midnight road trips", art("latedrive"), listOf("t1", "t2", "t4", "t11", "t14"), 5),
        Playlist("p3", "Acoustic Mornings", "Gentle folk to start your day right", art("acousticmorn"), listOf("t8", "t9", "t10"), 3),
        Playlist("p4", "Jazz Cafe", "Smooth jazz for your coffee break", art("jazzcafe"), listOf("t5", "t6", "t7"), 3),
        Playlist("p5", "Focus Flow", "Instrumental and lo-fi beats for deep work", art("focusflow"), listOf("t11", "t12", "t13", "t18", "t19", "t20"), 6),
        Playlist("p6", "Indie Discoveries", "Fresh sounds from emerging artists", art("indiedisc"), listOf("t15", "t16", "t17", "t8", "t9"), 5)
    )

    val trendingTrackIds: List<String> = listOf("t11", "t1", "t5", "t15", "t18", "t12", "t2", "t8")
    val newReleaseTrackIds: List<String> = listOf("t15", "t11", "t1", "t5", "t17")

    fun getTrackById(id: String): Track? = tracks.find { it.id == id }
    fun getTracksByIds(ids: List<String>): List<Track> = ids.mapNotNull { getTrackById(it) }
    fun getAlbumById(id: String): Album? = albums.find { it.id == id }
    fun getArtistById(id: String): Artist? = artists.find { it.id == id }
    fun getTracksByArtist(artistId: String): List<Track> = tracks.filter { it.artistId == artistId }
    fun getAlbumsByArtist(artistId: String): List<Album> = albums.filter { it.artistId == artistId }
    fun getTracksByAlbum(albumId: String): List<Track> = tracks.filter { it.albumId == albumId }
    fun getPlaylistById(id: String): Playlist? = playlists.find { it.id == id }

    fun getTrending(): List<Track> = getTracksByIds(trendingTrackIds)
    fun getNewReleases(): List<Track> = getTracksByIds(newReleaseTrackIds)
    fun getFeaturedAlbums(): List<Album> = albums.filter { it.isFeatured }

    fun search(query: String): List<Track> {
        if (query.isBlank()) return emptyList()
        val q = query.lowercase()
        return tracks.filter {
            it.title.lowercase().contains(q) ||
            it.artistName.lowercase().contains(q) ||
            it.albumTitle.lowercase().contains(q) ||
            it.genre.lowercase().contains(q)
        }
    }

    fun searchAll(query: String): SearchResult {
        if (query.isBlank()) return SearchResult(emptyList(), emptyList(), emptyList(), emptyList())
        val q = query.lowercase()
        val trackResults = tracks.filter {
            it.title.lowercase().contains(q) || it.genre.lowercase().contains(q)
        }
        val artistResults = artists.filter { it.name.lowercase().contains(q) }
        val albumResults = albums.filter { it.title.lowercase().contains(q) }
        val playlistResults = playlists.filter { it.title.lowercase().contains(q) }
        return SearchResult(trackResults, artistResults, albumResults, playlistResults)
    }
}

data class SearchResult(
    val tracks: List<Track>,
    val artists: List<Artist>,
    val albums: List<Album>,
    val playlists: List<Playlist>
)
