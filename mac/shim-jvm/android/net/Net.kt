package android.net

import android.content.Intent
import android.content.Context
import java.net.NetworkInterface
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit

class Network

class ConnectivityManager {
    open class NetworkCallback {
        open fun onAvailable(network: Network) {}
        open fun onLost(network: Network) {}
    }

    private val callbacks = java.util.concurrent.ConcurrentHashMap<NetworkCallback, ScheduledFuture<*>>()

    val activeNetwork: Network? get() = if (isOnline()) NET else null

    fun registerDefaultNetworkCallback(cb: NetworkCallback) {
        var was = isOnline()
        callbacks[cb] = POLL.scheduleWithFixedDelay({
            val now = isOnline()
            if (now && !was) cb.onAvailable(NET)
            if (!now && was) cb.onLost(NET)
            was = now
        }, 3, 3, TimeUnit.SECONDS)
    }

    fun unregisterNetworkCallback(cb: NetworkCallback) { callbacks.remove(cb)?.cancel(false) }

    private fun isOnline(): Boolean = try {
        NetworkInterface.getNetworkInterfaces().asSequence().any { ni ->
            ni.isUp && !ni.isLoopback && !ni.isVirtual && ni.inetAddresses.asSequence().any { !it.isLoopbackAddress && !it.isLinkLocalAddress }
        }
    } catch (e: Exception) { true }

    companion object {
        private val NET = Network()
        private val POLL = Executors.newSingleThreadScheduledExecutor { r -> Thread(r, "net-poll").apply { isDaemon = true } }
    }
}

object VpnService {
    /** No system VPN consent on the desktop. */
    @JvmStatic fun prepare(@Suppress("UNUSED_PARAMETER") c: Context): Intent? = null
}
