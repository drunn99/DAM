package com.example.ut3compose

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Contador(modifier: Modifier = Modifier) {
    var veces by remember { mutableIntStateOf(0) }
    Button(onClick = { veces++ }, modifier = modifier) {
        Text("Pulsado $veces veces")
    }
}

@Preview
@Composable
fun ContadorPreview(modifier: Modifier = Modifier) {
    var veces by remember { mutableIntStateOf(0) }
    Column() {
        Button(onClick = { veces++ }, modifier = modifier) {
            Text("Pulsado $veces veces")
        }
        Button(onClick = { veces = 0 }, modifier = modifier) {
            Text("Reiniciar")
        }
    }
}

@Composable
fun ListaTareas(modifier: Modifier = Modifier) {
    var texto by remember { mutableStateOf("") } //Mala
    val tareas = remember { mutableStateListOf<String>() } //Buena

    Column(modifier = modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Nueva tarea") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (texto.isNotBlank()) {
                    tareas.add(texto.trim())          // formas 1 y 2
                    // tareas = tareas + texto.trim() // forma 3
                    texto = ""
                }
            }) {
                Text("Añadir")
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tareas) { tarea ->
                Text(text = "• $tarea", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Preview
@Composable
fun ListaTareasPreview(modifier: Modifier = Modifier) {
    var texto by remember { mutableStateOf("") } //Mala
    val tareas = remember { mutableStateListOf<String>() } //Buena

    Column(modifier = modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Nueva tarea") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (texto.isNotBlank()) {
                    tareas.add(texto.trim())
                    texto = ""
                }
            }) {
                Text("Añadir")
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tareas) { tarea ->
                Text(text = "• $tarea", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}