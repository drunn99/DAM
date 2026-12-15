package com.example.ut4agenda.ui.agenda

import com.example.ut4agenda.AgendaApplication
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ut4agenda.data.AjustesRepository
import com.example.ut4agenda.data.Contacto
import com.example.ut4agenda.data.ContactosRepository
import com.example.ut4agenda.data.OrdenContactos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AgendaViewModel(
    private val contactosRepo: ContactosRepository,
    ajustesRepo: AjustesRepository
) : ViewModel() {

    // Estado propio del ViewModel: lo que el usuario elige en esta pantalla
    private val _textoBusqueda = MutableStateFlow("")
    val textoBusqueda: StateFlow<String> = _textoBusqueda.asStateFlow()
    private val soloFavoritos = MutableStateFlow(false)

    val uiState: StateFlow<AgendaUiState> = combine(
        contactosRepo.contactos,
        ajustesRepo.ajustes,
        _textoBusqueda,
        soloFavoritos
    ) { contactos, ajustes, texto, solo ->
        val filtrados = contactos
            .filter { it.nombre.contains(texto.trim(), ignoreCase = true) }
            .filter { !solo || it.favorito }
        val ordenados = when (ajustes.orden) {
            OrdenContactos.NOMBRE ->
                filtrados.sortedBy { it.nombre.lowercase() }

            OrdenContactos.FAVORITOS_PRIMERO ->
                filtrados.sortedWith(compareByDescending<Contacto> { it.favorito }
                    .thenBy { it.nombre.lowercase() })
        }
        AgendaUiState(contactos = ordenados, soloFavoritos = solo, cargando = false)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AgendaUiState()
    )

    init {
        viewModelScope.launch { contactosRepo.cargarEjemplosSiVacia() }
    }

    fun cambiarBusqueda(texto: String) {
        _textoBusqueda.value = texto
    }

    fun mostrarSoloFavoritos(activo: Boolean) {
        soloFavoritos.value = activo
    }

    fun cambiarFavorito(contacto: Contacto) {
        viewModelScope.launch { contactosRepo.cambiarFavorito(contacto) }
    }

    fun guardar(contacto: Contacto) {
        viewModelScope.launch { contactosRepo.guardar(contacto) }
    }

    fun borrar(contacto: Contacto) {
        viewModelScope.launch { contactosRepo.borrar(contacto) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as AgendaApplication
                AgendaViewModel(
                    app.contenedor.contactosRepository,
                    app.contenedor.ajustesRepository
                )
            }
        }
    }
}