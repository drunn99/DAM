package com.example.ut4agenda

import android.app.Application
import com.example.ut4agenda.data.ContenedorApp

class AgendaApplication : Application() {

    lateinit var contenedor: ContenedorApp

    override fun onCreate() {
        super.onCreate()
        contenedor = ContenedorApp(this)
    }
}
