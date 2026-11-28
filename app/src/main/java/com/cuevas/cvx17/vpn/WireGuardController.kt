package com.cuevas.cvx17.vpn

import android.content.Context
import com.wireguard.android.backend.GoBackend
import com.wireguard.android.backend.Tunnel
import com.wireguard.config.Config
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * Owns the embedded WireGuard backend. The configuration is kept in memory and is never logged.
 * Call connect() only after Android's VpnService consent flow has completed.
 */
class WireGuardController(context: Context) {
    enum class Status { DISCONNECTED, CONNECTING, CONNECTED, DISCONNECTING, ERROR }

    private val appContext = context.applicationContext
    private val backend = GoBackend(appContext)
    private val executor: ExecutorService = Executors.newSingleThreadExecutor()
    private val tunnel = object : Tunnel {
        override fun getName(): String = "CVX17"

        override fun onStateChange(newState: Tunnel.State) {
            onStatusChanged?.invoke(
                if (newState == Tunnel.State.UP) Status.CONNECTED else Status.DISCONNECTED,
                null
            )
        }
    }

    @Volatile
    var onStatusChanged: ((Status, String?) -> Unit)? = null

    @Volatile
    private var loadedConfig: Config? = null

    fun loadConfig(input: InputStream, onComplete: (Boolean, String?) -> Unit) {
        executor.execute {
            try {
                input.use {
                    loadedConfig = Config.parse(BufferedReader(InputStreamReader(it, Charsets.UTF_8)))
                }
                onComplete(true, null)
            } catch (error: Exception) {
                loadedConfig = null
                onComplete(false, "No se pudo leer la configuración WireGuard. Revisa el archivo .conf.")
            }
        }
    }

    fun connect() {
        val config = loadedConfig
        if (config == null) {
            onStatusChanged?.invoke(Status.ERROR, "Primero importa un archivo de configuración .conf.")
            return
        }

        onStatusChanged?.invoke(Status.CONNECTING, null)
        executor.execute {
            try {
                backend.setState(tunnel, Tunnel.State.UP, config)
                onStatusChanged?.invoke(Status.CONNECTED, null)
            } catch (error: Exception) {
                onStatusChanged?.invoke(
                    Status.ERROR,
                    "No se pudo iniciar el túnel. Verifica el servidor y la configuración."
                )
            }
        }
    }

    fun disconnect() {
        onStatusChanged?.invoke(Status.DISCONNECTING, null)
        executor.execute {
            try {
                backend.setState(tunnel, Tunnel.State.DOWN, null)
                onStatusChanged?.invoke(Status.DISCONNECTED, null)
            } catch (error: Exception) {
                onStatusChanged?.invoke(Status.ERROR, "No se pudo cerrar el túnel correctamente.")
            }
        }
    }

    fun close() {
        executor.shutdown()
    }
}
