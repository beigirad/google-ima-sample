package ir.beigirad.imasample

import android.content.Context
import android.media.AudioManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.ads.interactivemedia.v3.api.AdsRequest
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate
import kotlin.compareTo


class MainActivity : ComponentActivity() {

    private val SAMPLE_VIDEO_URL: String =
        "https://storage.googleapis.com/gvabox/media/samples/stock.mp4"


    private val SAMPLE_VAST_TAG_URL: String =
        "https://pubads.g.doubleclick.net/gampad/ads?iu=/21775744923/external/single_preroll_skippable&sz=640x480&ciu_szs=300x250%2C728x90&gdfp_req=1&output=vast&unviewed_position_start=1&env=vp&correlator="

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val sdkFactory = ImaSdkFactory.getInstance()
        val settings = ImaSdkFactory.getInstance().createImaSdkSettings()
        sdkFactory.initialize(this, settings)

        val videoPlayer = findViewById<VideoView>(R.id.videoView)

        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoPlayer)
        videoPlayer.setMediaController(mediaController)


        // Create an ad display container that uses a ViewGroup to listen to taps.
        val audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        val videoAdPlayerAdapter = VideoAdPlayerAdapter(videoPlayer, audioManager)

        val adDisplayContainer = ImaSdkFactory.createAdDisplayContainer(
            findViewById(R.id.videoPlayerContainer), videoAdPlayerAdapter
        );

        // Create an AdsLoader.
        val adsLoader = sdkFactory.createAdsLoader(this, settings, adDisplayContainer)


        fun requestAds(adTagUrl: String) {
            // Create the ads request.
            val request: AdsRequest = sdkFactory.createAdsRequest()
            request.setAdTagUrl(adTagUrl)
            request.setContentProgressProvider {
                if (videoPlayer.duration <= 0) {
                    return@setContentProgressProvider VideoProgressUpdate.VIDEO_TIME_NOT_READY
                }

                VideoProgressUpdate(
                    videoPlayer.currentPosition.toLong(),
                    videoPlayer.duration.toLong()
                )
            }

            // Request the ad. After the ad is loaded, onAdsManagerLoaded() will be called.
            adsLoader.requestAds(request)
        }


        findViewById<Button>(R.id.playButton).setOnClickListener {
            videoPlayer.setVideoPath(SAMPLE_VIDEO_URL);
            requestAds(SAMPLE_VAST_TAG_URL);
            it.visibility = View.GONE;
        }
    }

}
