package com.example.ut4agenda.data

import android.content.Context
import androidx.room.Room
import kotlin.getValue

// [B]
class ContenedorApp(private val context: Context) {

    val ajustesRepository: AjustesRepository by lazy {
        AjustesRepository(context.dataStore)
    }

    val notasRepository: NotasRepository by lazy {
        NotasRepository(context)
    }

    private val baseDatos: AgendaDatabase by lazy {
        Room.databaseBuilder(context, AgendaDatabase::class.java, "agenda.db").build()
    }

    val contactosRepository: ContactosRepository by lazy {
        ContactosRepository(baseDatos.contactoDao())
    }
}
