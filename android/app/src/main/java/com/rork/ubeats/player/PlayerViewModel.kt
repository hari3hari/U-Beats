package com.rork.ubeats.player

import android.content.Context
import androidx.media3.common.Player
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rork.ubeats.data.MusicRepository
import com.rork.ubeats.data.model.AudioQuality
import com.rork.ubeats.data.model.Track
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class PlayerUiState(
    val currentTrack: Track? = null,
    val queue: List<Track> = emptyList(),
    val currentIndex: Int = 0,
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val shuffleEnabled: Boolean = false,
    val repeatMode: Int = Player.REPEAT_MODE_OFF,
    val isFullPlayerVisible: Boolean = false,
    val favorites: Set<String> = emptySet(),
    val downloads: Set<String> = emptySet(),
    val audioQuality: AudioQuality = AudioQuality.HIGH,
    val sleepTimerMinutes: Int = 0,
    val sleepTimerActive: Boolean = false
)

class PlayerViewModel(
    context: Context
) : ViewModel() {

    private val audioPlayerManager = AudioPlayerManager(context.applicationContext)

    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    private var progressJob: Job? = null
    private var sleepTimerJob: Job? = null

    init {
        // Seed favorites and downloads from repository
        _uiState.update {
            it.copy(
                favorites = setOf("t11", "t1", "t18"),
                downloads = setOf("t11", "t12")
            )
        }
    }

    fun playTrack(track: Track, queue: List<Track> = listOf(track), index: Int = 0) {
        val actualQueue = if (queue.isEmpty()) listOf(track) else queue
        val actualIndex = if (queue.isEmpty()) 0 else index

        audioPlayerManager.playTrack(track, actualQueue, actualIndex)
        _uiState.update {
            it.copy(
                currentTrack = track,
                queue = actualQueue,
                currentIndex = actualIndex,
                isPlaying = true,
                durationMs = track.durationMs
            )
        }
        startProgressUpdates()
    }

    fun playQueue(queue: List<Track>, startIndex: Int = 0) {
        if (queue.isEmpty()) return
        playTrack(queue[startIndex], queue, startIndex)
    }

    fun togglePlayPause() {
        audioPlayerManager.togglePlayPause()
        _uiState.update { it.copy(isPlaying = audioPlayerManager.isPlaying()) }
    }

    fun seekTo(positionMs: Long) {
        audioPlayerManager.seekTo(positionMs)
        _uiState.update { it.copy(positionMs = positionMs) }
    }

    fun next() {
        val state = _uiState.value
        val nextIndex = state.currentIndex + 1
        if (nextIndex < state.queue.size) {
            audioPlayerManager.seekToNext()
            _uiState.update {
                it.copy(
                    currentIndex = nextIndex,
                    currentTrack = state.queue[nextIndex],
                    positionMs = 0L,
                    durationMs = state.queue[nextIndex].durationMs,
                    isPlaying = true
                )
            }
        } else if (state.repeatMode == Player.REPEAT_MODE_ALL && state.queue.isNotEmpty()) {
            audioPlayerManager.seekToNext()
            _uiState.update {
                it.copy(
                    currentIndex = 0,
                    currentTrack = state.queue[0],
                    positionMs = 0L,
                    durationMs = state.queue[0].durationMs,
                    isPlaying = true
                )
            }
        }
    }

    fun previous() {
        val state = _uiState.value
        if (state.positionMs > 3000) {
            seekTo(0L)
            return
        }
        val prevIndex = state.currentIndex - 1
        if (prevIndex >= 0) {
            audioPlayerManager.seekToPrevious()
            _uiState.update {
                it.copy(
                    currentIndex = prevIndex,
                    currentTrack = state.queue[prevIndex],
                    positionMs = 0L,
                    durationMs = state.queue[prevIndex].durationMs,
                    isPlaying = true
                )
            }
        }
    }

    fun playAtIndex(index: Int) {
        val state = _uiState.value
        if (index in state.queue.indices) {
            audioPlayerManager.playFromIndex(index)
            _uiState.update {
                it.copy(
                    currentIndex = index,
                    currentTrack = state.queue[index],
                    positionMs = 0L,
                    durationMs = state.queue[index].durationMs,
                    isPlaying = true
                )
            }
        }
    }

    fun toggleShuffle() {
        val newShuffle = !_uiState.value.shuffleEnabled
        audioPlayerManager.setShuffle(newShuffle)
        _uiState.update { it.copy(shuffleEnabled = newShuffle) }
    }

    fun cycleRepeatMode() {
        val next = when (_uiState.value.repeatMode) {
            Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
            Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
            else -> Player.REPEAT_MODE_OFF
        }
        audioPlayerManager.setRepeatMode(next)
        _uiState.update { it.copy(repeatMode = next) }
    }

    fun toggleFavorite(trackId: String) {
        _uiState.update { state ->
            val newFavorites = if (trackId in state.favorites) {
                state.favorites - trackId
            } else {
                state.favorites + trackId
            }
            state.copy(favorites = newFavorites)
        }
    }

    fun isFavorite(trackId: String): Boolean = trackId in _uiState.value.favorites

    fun toggleDownload(trackId: String) {
        _uiState.update { state ->
            val newDownloads = if (trackId in state.downloads) {
                state.downloads - trackId
            } else {
                state.downloads + trackId
            }
            state.copy(downloads = newDownloads)
        }
    }

    fun isDownloaded(trackId: String): Boolean = trackId in _uiState.value.downloads

    fun setAudioQuality(quality: AudioQuality) {
        _uiState.update { it.copy(audioQuality = quality) }
    }

    fun setFullPlayerVisible(visible: Boolean) {
        _uiState.update { it.copy(isFullPlayerVisible = visible) }
    }

    fun setSleepTimer(minutes: Int) {
        sleepTimerJob?.cancel()
        if (minutes > 0) {
            _uiState.update { it.copy(sleepTimerMinutes = minutes, sleepTimerActive = true) }
            sleepTimerJob = viewModelScope.launch {
                delay(minutes * 60_000L)
                togglePlayPause()
                _uiState.update { it.copy(sleepTimerActive = false, sleepTimerMinutes = 0) }
            }
        } else {
            _uiState.update { it.copy(sleepTimerActive = false, sleepTimerMinutes = 0) }
        }
    }

    fun getFavoriteTracks(): List<Track> {
        return _uiState.value.favorites.mapNotNull { MusicRepository.getTrackById(it) }
    }

    fun getDownloadedTracks(): List<Track> {
        return _uiState.value.downloads.mapNotNull { MusicRepository.getTrackById(it) }
    }

    private fun startProgressUpdates() {
        progressJob?.cancel()
        progressJob = viewModelScope.launch {
            while (isActive) {
                val pos = audioPlayerManager.getCurrentPosition()
                val dur = audioPlayerManager.getDuration()
                val playing = audioPlayerManager.isPlaying()
                _uiState.update {
                    it.copy(
                        positionMs = pos,
                        durationMs = if (dur > 0) dur else it.durationMs,
                        isPlaying = playing
                    )
                }

                // Check if track ended
                val state = _uiState.value
                if (dur > 0 && pos >= dur && !playing) {
                    next()
                }

                delay(300)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        progressJob?.cancel()
        sleepTimerJob?.cancel()
        audioPlayerManager.release()
    }
}
