package com.example.ut4agenda.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class NotasRepository(private val context: Context) {

    private val fichero = File(context.filesDir, "notas.txt")

    suspend fun leer(): String = withContext(Dispatchers.IO) {
        if (fichero.exists()) fichero.readText() else ""
    }

    suspend fun guardar(texto: String) = withContext(Dispatchers.IO) {
        fichero.writeText(texto)
    }

    /** Copia el texto en un fichero externo y devuelve su ruta, o null si no se pudo. */
    suspend fun exportar(texto: String, nombreFichero: String): String? =
        withContext(Dispatchers.IO) {
            val carpeta = context.getExternalFilesDir(null) ?: return@withContext null
            val destino = File(carpeta, nombreFichero)
            destino.writeText(texto)
            destino.absolutePath
        }
}