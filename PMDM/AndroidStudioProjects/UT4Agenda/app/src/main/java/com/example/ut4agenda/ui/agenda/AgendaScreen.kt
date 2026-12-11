package com.example.ut4agenda.ui.agenda

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ut4agenda.data.Contacto
import com.example.ut4agenda.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

//Con estado
@Composable
fun AgendaScreen(
    onAbrirAjustes: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AgendaViewModel = viewModel(factory = AgendaViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val busqueda by viewModel.textoBusqueda.collectAsStateWithLifecycle()

    // null: diálogo cerrado · 0: contacto nuevo · otro número: id del contacto que se edita
    var idEnDialogo by rememberSaveable { mutableStateOf<Int?>(null) }

    AgendaContenido(
        uiState = uiState,
        busqueda = busqueda,
        onBusquedaChange = viewModel::cambiarBusqueda,
        onSoloFavoritosChange = viewModel::mostrarSoloFavoritos,
        onContactoClick = { contacto -> idEnDialogo = contacto.id },
        onFavoritoClick = viewModel::cambiarFavorito,
        onBorrarClick = viewModel::borrar,
        onNuevoClick = { idEnDialogo = 0 },
        onAbrirAjustes = onAbrirAjustes,
        modifier = modifier
    )

    idEnDialogo?.let { id ->
        DialogoContacto(
            contacto = uiState.contactos.find { it.id == id },   // null si es nuevo
            onGuardar = { contacto ->
                viewModel.guardar(contacto)
                idEnDialogo = null
            },
            onCancelar = { idEnDialogo = null }
        )
    }
}

//Sin estado
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgendaContenido(
    uiState: AgendaUiState,
    busqueda: String,
    onBusquedaChange: (String) -> Unit,
    onSoloFavoritosChange: (Boolean) -> Unit,
    onContactoClick: (Contacto) -> Unit,
    onFavoritoClick: (Contacto) -> Unit,
    onBorrarClick: (Contacto) -> Unit,
    onNuevoClick: () -> Unit,
    onAbrirAjustes: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Agenda") },
                actions = {
                    IconButton(onClick = onAbrirAjustes) {
                        Icon(
                            painterResource(R.drawable.ic_ajustes),
                            contentDescription = "Ajustes"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevoClick) {
                Icon(
                    painterResource(R.drawable.ic_anadir),
                    contentDescription = "Nuevo contacto"
                )
            }
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding).padding(horizontal = 16.dp)) {
            OutlinedTextField(
                value = busqueda,
                onValueChange = onBusquedaChange,
                label = { Text("Buscar por nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = !uiState.soloFavoritos,
                    onClick = { onSoloFavoritosChange(false) },
                    label = { Text("Todos") }
                )
                FilterChip(
                    selected = uiState.soloFavoritos,
                    onClick = { onSoloFavoritosChange(true) },
                    label = { Text("Favoritos") }
                )
            }
            when {
                uiState.cargando ->
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                uiState.contactos.isEmpty() ->
                    Text(
                        "No hay contactos",
                        Modifier.padding(top = 32.dp).align(Alignment.CenterHorizontally)
                    )
                else ->
                    LazyColumn(
                        contentPadding = PaddingValues(vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.contactos, key = { it.id }) { contacto ->
                            FilaContacto(
                                contacto = contacto,
                                onClick = { onContactoClick(contacto) },
                                onFavoritoClick = { onFavoritoClick(contacto) },
                                onBorrarClick = { onBorrarClick(contacto) }
                            )
                        }
                    }
            }
        }
    }
}