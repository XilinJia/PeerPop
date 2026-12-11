package ac.ella.peerpop

import ac.mdiq.podcini.shared.PROVIDER_API_VERSION
import ac.mdiq.podcini.shared.ProviderAttrs
import ac.mdiq.podcini.sources.IFeedSearchProvider
import ac.mdiq.podcini.sources.IMediaSearchProvider
import ac.mdiq.podcini.sources.IPodciniGateway
import ac.mdiq.podcini.sources.Provider
import ac.roma.npeconnector.DownloaderImpl
import ac.roma.npeconnector.DownloaderImpl.Companion.RECAPTCHA_COOKIES_KEY
import ac.roma.npeconnector.DownloaderImpl.Companion.YOUTUBE_RESTRICTED_MODE_COOKIE_KEY
import ac.roma.npeconnector.FeedSearcher
import ac.roma.npeconnector.FeedType
import ac.roma.npeconnector.InfoCache
import ac.roma.npeconnector.Localization.Companion.getPreferredContentCountry
import ac.roma.npeconnector.Localization.Companion.getPreferredLocalization
import ac.roma.npeconnector.MediaSearcher
import ac.roma.npeconnector.gatewayInit
import android.app.Service
import android.content.Intent
import android.os.IBinder
import org.schabi.newpipe.extractor.NewPipe
import org.schabi.newpipe.extractor.ServiceList

class GatewayService : Service() {
    private val providerBinder = PeerPopProvider()
    private val searchProviderBinder = FeedSearcher("PeerPop", 3)
    private val mediaSearcherBinder = MediaSearcher("PeerPop", 3)
    private val gatewayBinder = object : IPodciniGateway.Stub() {
        override fun getAttributes(): ProviderAttrs {
            return ProviderAttrs(
                name = "PeerPop",
                apiVersion = PROVIDER_API_VERSION,
                feedType = FeedType.PeerTube.name,
                hasVideo = true,
                hasMultiQualities = true,
                hasSeparateAVs = false,
                hasViewCount = true,
                hasLikeCount = true,
                hasTranscripts = false
            )
        }
        override fun getSearchProvider(): IFeedSearchProvider {
            return searchProviderBinder
        }
        override fun getMediaSearcher(): IMediaSearchProvider {
            return mediaSearcherBinder
        }
        override fun getProvider(): Provider {
            return providerBinder
        }
    }

    override fun onCreate() {
        gatewayInit()
    }

    override fun onBind(intent: Intent): IBinder? {
        return gatewayBinder
    }
}
