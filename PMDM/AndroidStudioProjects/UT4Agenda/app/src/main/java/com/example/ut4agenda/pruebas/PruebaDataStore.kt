package com.example.ut4agenda.pruebas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ut4agenda.data.ClavesAjustes
import com.example.ut4agenda.data.dataStore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@Composable
fun PruebaDataStore(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Se crea el flujo una sola vez: sin remember, se crearía uno nuevo en cada recomposición
    val flujoTema = remember {
        context.dataStore.data.map { it[ClavesAjustes.TEMA_OSCURO] ?: false }
    }
    val temaOscuro by flujoTema.collectAsStateWithLifecycle(initialValue = false)

    var textoNombre by rememberSaveable { mutableStateOf("") }

    val flujoNombre = remember {
        context.dataStore.data.map { it[ClavesAjustes.NOMBRE_USUARIO] ?: "" }
    }
    val nombreGuardado by flujoNombre.collectAsStateWithLifecycle(initialValue = "")

    val flujoApertura = remember {
        context.dataStore.data.map { it[ClavesAjustes.CONTADOR_APERTURAS] ?: 0 }
    }
    val vecesAbierto by flujoApertura.collectAsStateWithLifecycle(initialValue = 0)

    Column(modifier = modifier.padding(16.dp)) {
        Row(
            modifier = modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Tema oscuro", modifier = Modifier.weight(1f))
            Switch(
                checked = temaOscuro,
                onCheckedChange = { activo ->
                    scope.launch {
                        context.dataStore.edit { it[ClavesAjustes.TEMA_OSCURO] = activo }
                    }
                }
            )
        }
        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = textoNombre,
                onValueChange = { textoNombre = it },
                label = { Text("Nombre") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = {
                    scope.launch {
                        context.dataStore.edit { it[ClavesAjustes.NOMBRE_USUARIO] = textoNombre.trim() }
                    }
                }
            ) {
                Text("Guardar")
            }
        }

        Spacer(Modifier.height(16.dp))

        val saludo = if (nombreGuardado.isNullOrBlank()) "desconocido" else nombreGuardado
        Text("Hola, $saludo")

        Spacer(Modifier.height(16.dp))

        Text("Se ha abierto la app $vecesAbierto veces")
    }
}