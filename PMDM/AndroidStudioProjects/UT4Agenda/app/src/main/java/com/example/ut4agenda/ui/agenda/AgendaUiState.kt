package com.example.ut4agenda.ui.agenda

import com.example.ut4agenda.data.Contacto

data class AgendaUiState(
    val contactos: List<Contacto> = emptyList(),   // ya filtrados y ordenados
    val soloFavoritos: Boolean = false,
    val cargando: Boolean = true
)