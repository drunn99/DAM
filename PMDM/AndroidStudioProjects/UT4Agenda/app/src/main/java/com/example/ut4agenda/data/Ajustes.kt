package com.example.ut4agenda.data

// [A]
enum class OrdenContactos { NOMBRE, FAVORITOS_PRIMERO }

data class Ajustes(
    val temaOscuro: Boolean = false,
    val nombreUsuario: String = "",
    val orden: OrdenContactos = OrdenContactos.NOMBRE
)
