package androidx.media3.common

/** The part of Media3's Player that LiteStream uses. */
interface Player {
    interface Listener {
        fun onPlaybackStateChanged(playbackState: Int) {}
        fun onIsPlayingChanged(isPlaying: Boolean) {}
        fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {}
        fun onPlayerError(error: PlaybackException) {}
        fun onTracksChanged(tracks: Tracks) {}
        fun onVideoSizeChanged(videoSize: VideoSize) {}
        fun onPositionDiscontinuity(oldPosition: PositionInfo, newPosition: PositionInfo, reason: Int) {}
    }

    class PositionInfo(@JvmField val positionMs: Long)

    val playbackState: Int
    var playWhenReady: Boolean
    val isPlaying: Boolean
    val playerError: PlaybackException?
    val currentMediaItem: MediaItem?
    val currentPosition: Long
    val duration: Long
    val bufferedPosition: Long
    val totalBufferedDuration: Long
    val currentLiveOffset: Long
    val isCurrentMediaItemLive: Boolean
    val isCurrentMediaItemSeekable: Boolean
    val currentTracks: Tracks
    var trackSelectionParameters: TrackSelectionParameters
    var volume: Float
    val videoSize: VideoSize

    fun setMediaItem(item: MediaItem, startPositionMs: Long)
    fun setMediaItem(item: MediaItem)
    fun prepare()
    fun play()
    fun pause()
    fun stop()
    fun release()
    fun seekTo(positionMs: Long)
    fun seekToDefaultPosition()
    fun setPlaybackSpeed(speed: Float)
    fun addListener(listener: Listener)
    fun removeListener(listener: Listener)

    companion object {
        const val STATE_IDLE = 1
        const val STATE_BUFFERING = 2
        const val STATE_READY = 3
        const val STATE_ENDED = 4
        const val DISCONTINUITY_REASON_SEEK = 1
        const val DISCONTINUITY_REASON_SEEK_ADJUSTMENT = 2
        const val DISCONTINUITY_REASON_INTERNAL = 5
        const val PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST = 1
    }
}
