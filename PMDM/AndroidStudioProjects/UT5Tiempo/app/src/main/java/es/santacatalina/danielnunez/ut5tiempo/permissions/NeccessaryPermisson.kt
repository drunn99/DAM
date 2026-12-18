package es.santacatalina.danielnunez.ut5tiempo.permissions

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
fun PermisoNecesario(
    permiso: String,
    explicacion: String,
    contenido: @Composable () -> Unit
) {
    val context = LocalContext.current

    // 1. ¿Lo tengo ya?
    var concedido by remember { mutableStateOf(tienePermiso(context, permiso)) }

    // 2. Preparar la petición y decir qué hacer con la respuesta
    val lanzador = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { respuesta ->
        concedido = respuesta
    }

    // 3. Dibujar según el resultado
    if (concedido) {
        contenido()
    } else {
        Column {
            Text(explicacion)
            Button(onClick = { lanzador.launch(permiso) }) { Text("Dar permiso") }
            Text("Si no aparece la pregunta, actívalo en los ajustes del móvil.")
        }
    }
}