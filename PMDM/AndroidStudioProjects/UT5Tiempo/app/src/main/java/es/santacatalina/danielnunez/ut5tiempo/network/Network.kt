package es.santacatalina.danielnunez.ut5tiempo.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

data class EstadoRed(val tipo: String, val hayInternet: Boolean)

fun leerRed(context: Context): EstadoRed {
    // 1. El servicio del sistema y las características de la red actual
    val gestor = context.getSystemService(ConnectivityManager::class.java)
    val datos = gestor.getNetworkCapabilities(gestor.activeNetwork)
        ?: return EstadoRed(tipo = "Sin conexión", hayInternet = false)
    // 2. Qué tipo de red es
    val tipo = when {
        datos.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi-Fi"
        datos.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "Datos móviles"
        else -> "Otra red"
    }

    // 3. Si tiene salida a internet
    val hayInternet = datos.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    return EstadoRed(tipo, hayInternet)
}