package es.santacatalina.danielnunez.ut5tiempo.ui

import android.Manifest
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.santacatalina.danielnunez.ut5tiempo.network.ContenidoRed
import es.santacatalina.danielnunez.ut5tiempo.permissions.PermisoNecesario


@Composable
fun PanelConexiones(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Tarjeta("Tu zona") {
            PermisoNecesario(
                permiso = Manifest.permission.ACCESS_COARSE_LOCATION,
                explicacion = "Con tu ubicación aproximada verás el tiempo de tu zona."
            ) {
                Text("Permiso concedido")
            }
        }
        // Aquí irán las otras dos tarjetas
        Tarjeta("Conexión") { ContenidoRed() }          // línea nueva
    }
}

@Composable
fun Tarjeta(titulo: String, contenido: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            contenido()
        }
    }
}