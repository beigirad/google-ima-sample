package ir.beigirad.imasample

import android.media.AudioManager
import android.widget.VideoView
import com.google.ads.interactivemedia.v3.api.AdPodInfo
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate

class VideoAdPlayerAdapter(
    videoPlayer: VideoView,
    audioManager: AudioManager
) : VideoAdPlayer {
    override fun loadAd(
        p0: AdMediaInfo,
        p1: AdPodInfo
    ) {
        TODO("Not yet implemented")
    }

    override fun playAd(p0: AdMediaInfo) {
        TODO("Not yet implemented")
    }

    override fun pauseAd(p0: AdMediaInfo) {
        TODO("Not yet implemented")
    }

    override fun stopAd(p0: AdMediaInfo) {
        TODO("Not yet implemented")
    }

    override fun release() {
        TODO("Not yet implemented")
    }

    override fun addCallback(p0: VideoAdPlayer.VideoAdPlayerCallback) {
        TODO("Not yet implemented")
    }

    override fun removeCallback(p0: VideoAdPlayer.VideoAdPlayerCallback) {
        TODO("Not yet implemented")
    }

    override fun getAdProgress(): VideoProgressUpdate {
        TODO("Not yet implemented")
    }

    override fun getVolume(): Int {
        TODO("Not yet implemented")
    }
}