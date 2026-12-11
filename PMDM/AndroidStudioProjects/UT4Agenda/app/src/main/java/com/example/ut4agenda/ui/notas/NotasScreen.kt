package com.example.ut4agenda.ui.notas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ut4agenda.ui.ajustes.AjustesContenido
import com.example.ut4agenda.ui.ajustes.AjustesViewModel

@Composable
fun NotasScreen(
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