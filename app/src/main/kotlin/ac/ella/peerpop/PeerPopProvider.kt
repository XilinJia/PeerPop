package ac.ella.peerpop

import ac.mdiq.podcini.shared.HTTPAttribs
import ac.mdiq.podcini.shared.USER_AGENT
import ac.roma.npeconnector.BaseProvider
import android.util.Log
import io.ktor.http.Url

class PeerPopProvider : BaseProvider(3) {
    override fun httpAtribsFor(url: String): HTTPAttribs {
        return HTTPAttribs(USER_AGENT, "", "")
    }

    override fun canHandleUrl(url_: String): Int {
        return 0
    }

    override fun isChannel(url: String): Boolean {
        try { return Url(url).encodedPath.startsWith("/video-channels")
        } catch (e: Exception) {
            Log.e(TAG, "isPTChannel urlInit is not valid $url")
            return false
        }
    }

    override fun isPlaylist(url: String): Boolean {
        try { return Url(url).encodedPath.startsWith("/video-playlists")
        } catch (e: Exception) {
            Log.e(TAG, "isPTPlaylist urlInit is not valid $url")
            return false
        }
    }

    companion object {
        private const val TAG = "PeerPopProvider"
    }
}
