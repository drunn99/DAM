package com.example.ut4agenda.ui.notas

import com.example.ut4agenda.AgendaApplication
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ut4agenda.data.NotasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotasUiState(
    val texto: String = "",
    val cargando: Boolean = true,
    val hayCambios: Boolean = false,
    val mensaje: String? = null
)

class NotasViewModel(private val repositorio: NotasRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(NotasUiState())
    val uiState: StateFlow<NotasUiState> = _uiState.asStateFlow()

    init {
        // Se lee el fichero una vez, al crearse el ViewModel
        viewModelScope.launch {
            val texto = repositorio.leer()
            _uiState.update { it.copy(texto = texto, cargando = false) }
        }
    }

    fun cambiarTexto(texto: String) {
        _uiState.update { it.copy(texto = texto, hayCambios = true, mensaje = null) }
    }

    fun guardar() {
        viewModelScope.launch {
            repositorio.guardar(_uiState.value.texto)
            _uiState.update { it.copy(hayCambios = false, mensaje = "Nota guardada") }
        }
    }

    fun exportar() {
        viewModelScope.launch {
            val ruta = repositorio.exportar(_uiState.value.texto, "notas_exportadas.txt")
            val mensaje = if (ruta != null) "Exportada en $ruta" else "No se ha podido exportar"
            _uiState.update { it.copy(mensaje = mensaje) }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as AgendaApplication
                NotasViewModel(app.contenedor.notasRepository)
            }
        }
    }
}