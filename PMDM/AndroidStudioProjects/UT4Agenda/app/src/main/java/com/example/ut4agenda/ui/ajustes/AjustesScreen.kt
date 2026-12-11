package com.example.ut4agenda.ui.ajustes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ut4agenda.data.Ajustes
import com.example.ut4agenda.data.OrdenContactos
import com.example.ut4agenda.ui.theme.UT4AgendaTheme

// [C] Con estado
@Composable
fun AjustesScreen(
    modifier: Modifier = Modifier,
    viewModel: AjustesViewModel = viewModel(factory = AjustesViewModel.Factory)
) {
    val ajustes by viewModel.uiState.collectAsStateWithLifecycle()

    AjustesContenido(
        ajustes = ajustes,
        onTemaOscuroChange = viewModel::cambiarTemaOscuro,
        onGuardarNombre = viewModel::guardarNombre,
        onOrdenChange = viewModel::cambiarOrden,
        onRestablecer = viewModel::restablecer,          // [E]
        modifier = modifier
    )
}

// [C] Sin estado
@Composable
fun AjustesContenido(
    ajustes: Ajustes,
    onTemaOscuroChange: (Boolean) -> Unit,
    onGuardarNombre: (String) -> Unit,
    onOrdenChange: (OrdenContactos) -> Unit,
    onRestablecer: () -> Unit,                            // [E]
    modifier: Modifier = Modifier
) {
    var nombre by rememberSaveable(ajustes.nombreUsuario) {
        mutableStateOf(ajustes.nombreUsuario)
    }
    var pedirConfirmacion by rememberSaveable { mutableStateOf(false) }   // [E]

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Tema oscuro", modifier = Modifier.weight(1f))
            Switch(checked = ajustes.temaOscuro, onCheckedChange = onTemaOscuroChange)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Tu nombre") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = { onGuardarNombre(nombre) },
                enabled = nombre.isNotBlank() && nombre.trim() != ajustes.nombreUsuario
            ) { Text("Guardar") }
        }
        Text("Ordenar contactos por", style = MaterialTheme.typography.titleSmall)
        OrdenContactos.entries.forEach { orden ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = ajustes.orden == orden,
                    onClick = { onOrdenChange(orden) }
                )
                Text(if (orden == OrdenContactos.NOMBRE) "Nombre" else "Favoritos primero")
            }
        }
        // ---------- [E] ----------
        OutlinedButton(onClick = { pedirConfirmacion = true }) { Text("Restablecer ajustes") }
    }

    if (pedirConfirmacion) {                               // [E]
        AlertDialog(
            onDismissRequest = { pedirConfirmacion = false },
            title = { Text("¿Restablecer los ajustes?") },
            text = { Text("Se borrarán todas las preferencias guardadas.") },
            confirmButton = {
                TextButton(onClick = {
                    onRestablecer()
                    pedirConfirmacion = false
                }) { Text("Restablecer") }
            },
            dismissButton = {
                TextButton(onClick = { pedirConfirmacion = false }) { Text("Cancelar") }
            }
        )
    }
}

// [C] Preview de la composable sin estado
@Preview(showBackground = true)
@Composable
fun AjustesContenidoPreview() {
    UT4AgendaTheme(darkTheme = true) {
        Surface {
            AjustesContenido(
                ajustes = Ajustes(
                    temaOscuro = true,
                    nombreUsuario = "Ana",
                    orden = OrdenContactos.FAVORITOS_PRIMERO
                ),
                onTemaOscuroChange = {},
                onGuardarNombre = {},
                onOrdenChange = {},
                onRestablecer = {}
            )
        }
    }
}
