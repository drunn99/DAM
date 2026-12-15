package com.example.ut4agenda.ui.ajustes

import com.example.ut4agenda.AgendaApplication
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ut4agenda.data.Ajustes
import com.example.ut4agenda.data.AjustesRepository
import com.example.ut4agenda.data.OrdenContactos
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// [C]
class AjustesViewModel(private val repositorio: AjustesRepository) : ViewModel() {

    val uiState: StateFlow<Ajustes> = repositorio.ajustes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = Ajustes()
        )

    fun cambiarTemaOscuro(activo: Boolean) {
        viewModelScope.launch { repositorio.guardarTemaOscuro(activo) }
    }

    fun guardarNombre(nombre: String) {
        viewModelScope.launch { repositorio.guardarNombreUsuario(nombre) }
    }

    fun cambiarOrden(orden: OrdenContactos) {
        viewModelScope.launch { repositorio.guardarOrden(orden) }
    }

    // [E]
    fun restablecer() {
        viewModelScope.launch { repositorio.restablecer() }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as AgendaApplication
                AjustesViewModel(app.contenedor.ajustesRepository)
            }
        }
    }
}
