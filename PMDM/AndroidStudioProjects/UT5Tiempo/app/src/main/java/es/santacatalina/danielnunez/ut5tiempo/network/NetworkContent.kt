package es.santacatalina.danielnunez.ut5tiempo.network

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext

@Composable
fun ContenidoRed() {
    val context = LocalContext.current
    var estado by remember { mutableStateOf(leerRed(context)) }

    Column {
        Text("Tipo: ${estado.tipo}")
        Text(if (estado.hayInternet) "Hay internet" else "No hay internet")
        Button(onClick = { estado = leerRed(context) }) { Text("Actualizar") }
    }
}