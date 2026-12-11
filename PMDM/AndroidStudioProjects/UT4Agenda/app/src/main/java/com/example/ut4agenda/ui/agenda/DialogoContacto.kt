package com.example.ut4agenda.ui.agenda

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ut4agenda.data.Categoria
import com.example.ut4agenda.data.Contacto
import androidx.compose.runtime.setValue

@Composable
fun DialogoContacto(
    contacto: Contacto?,                  // null: contacto nuevo
    onGuardar: (Contacto) -> Unit,
    onCancelar: () -> Unit
) {
    var nombre by rememberSaveable { mutableStateOf(contacto?.nombre ?: "") }
    var telefono by rememberSaveable { mutableStateOf(contacto?.telefono ?: "") }
    var cargo by rememberSaveable { mutableStateOf(contacto?.cargo ?: "") }
    var categoria by rememberSaveable { mutableStateOf(contacto?.categoria ?: Categoria.OTROS) }
    val esValido = nombre.isNotBlank() && telefono.isNotBlank()

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(if (contacto == null) "Nuevo contacto" else "Editar contacto") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = nombre, onValueChange = { nombre = it },
                    label = { Text("Nombre") }, singleLine = true)
                OutlinedTextField(value = telefono, onValueChange = { telefono = it },
                    label = { Text("Teléfono") }, singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )
                OutlinedTextField(value = cargo, onValueChange = { cargo = it },
                    label = { Text("Cargo") }, singleLine = true)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Categoria.entries.forEach { c ->
                        FilterChip(selected = categoria == c, onClick = { categoria = c },
                            label = { Text(c.etiqueta) })
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = esValido,
                onClick = {
                    val base = contacto ?: Contacto(nombre = "", telefono = "")
                    onGuardar(
                        base.copy(
                            nombre = nombre.trim(),
                            telefono = telefono.trim(),
                            cargo = cargo.trim(),
                            categoria = categoria
                        )
                    )
                }
            ) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    )
}