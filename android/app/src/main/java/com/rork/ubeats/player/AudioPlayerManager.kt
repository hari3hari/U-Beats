package com.rork.ubeats.player

import android.content.ComponentName
import android.content.Context
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import com.rork.ubeats.data.model.Track

/**
 * Wraps ExoPlayer / MediaController for music playback with queue management,
 * shuffle, repeat support, and background playback via PlaybackService.
 */
class AudioPlayerManager(private val context: Context) {

    private var controller: Player? = null
    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var pendingAction: ((Player) -> Unit)? = null

    private fun ensureController(onReady: (Player) -> Unit) {
        val existing = controller
        if (existing != null) {
            onReady(existing)
            return
        }
        pendingAction = onReady
        if (controllerFuture == null) {
            val sessionToken = SessionToken(
                context,
                ComponentName(context, PlaybackService::class.java)
            )
            controllerFuture = MediaController.Builder(context, sessionToken).buildAsync()
            controllerFuture?.addListener({
                val ctrl = controllerFuture?.get()
                if (ctrl != null) {
                    controller = ctrl
                    pendingAction?.invoke(ctrl)
                    pendingAction = null
                }
            }, ContextCompat.getMainExecutor(context))
        }
    }

    fun playTrack(track: Track, queue: List<Track> = listOf(track), index: Int = 0) {
        ensureController { player ->
            val mediaItems = queue.map { t ->
                MediaItem.Builder()
                    .setMediaId(t.id)
                    .setUri(t.audioUrl)
                    .setMediaMetadata(
                        androidx.media3.common.MediaMetadata.Builder()
                            .setTitle(t.title)
                            .setArtist(t.artistName)
                            .setAlbumTitle(t.albumTitle)
                            .setArtworkUri(android.net.Uri.parse(t.albumArtUrl))
                            .build()
                    )
                    .build()
            }
            player.setMediaItems(mediaItems, if (index >= 0 && index < mediaItems.size) index else 0, 0L)
            player.prepare()
            player.playWhenReady = true
        }
    }

    fun playFromIndex(index: Int) {
        ensureController { player ->
            if (index in 0 until player.mediaItemCount) {
                player.seekToDefaultPosition(index)
                player.playWhenReady = true
            }
        }
    }

    fun togglePlayPause() {
        ensureController { player ->
            player.playWhenReady = !player.playWhenReady
        }
    }

    fun seekTo(positionMs: Long) {
        ensureController { player -> player.seekTo(positionMs) }
    }

    fun seekToNext() {
        ensureController { player -> player.seekToNext() }
    }

    fun seekToPrevious() {
        ensureController { player -> player.seekToPrevious() }
    }

    fun setShuffle(enabled: Boolean) {
        ensureController { player -> player.shuffleModeEnabled = enabled }
    }

    fun setRepeatMode(repeatMode: Int) {
        ensureController { player -> player.repeatMode = repeatMode }
    }

    fun getCurrentPosition(): Long = controller?.currentPosition ?: 0L
    fun getDuration(): Long = controller?.duration ?: 0L
    fun isPlaying(): Boolean = controller?.isPlaying == true
    fun getCurrentMediaIndex(): Int = controller?.currentMediaItemIndex ?: 0
    fun getMediaItemCount(): Int = controller?.mediaItemCount ?: 0

    fun release() {
        controllerFuture?.let { future ->
            future.addListener({
                future.get().release()
            }, ContextCompat.getMainExecutor(context))
        }
        controllerFuture = null
        controller = null
    }

    companion object {
        const val REPEAT_OFF = Player.REPEAT_MODE_OFF
        const val REPEAT_ONE = Player.REPEAT_MODE_ONE
        const val REPEAT_ALL = Player.REPEAT_MODE_ALL
    }
}
