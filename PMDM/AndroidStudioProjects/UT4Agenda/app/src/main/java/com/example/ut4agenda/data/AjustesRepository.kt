package com.example.ut4agenda.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

// [A]
class AjustesRepository(private val dataStore: DataStore<Preferences>) {

    private object Claves {
        val TEMA_OSCURO = booleanPreferencesKey("tema_oscuro")
        val NOMBRE_USUARIO = stringPreferencesKey("nombre_usuario")
        val ORDEN = stringPreferencesKey("orden")
    }

    val ajustes: Flow<Ajustes> = dataStore.data
        .catch { error ->
            if (error is IOException) emit(emptyPreferences()) else throw error
        }
        .map { p ->
            Ajustes(
                temaOscuro = p[Claves.TEMA_OSCURO] ?: false,
                nombreUsuario = p[Claves.NOMBRE_USUARIO] ?: "",
                orden = p[Claves.ORDEN]?.let { OrdenContactos.valueOf(it) }
                    ?: OrdenContactos.NOMBRE
            )
        }

    suspend fun guardarTemaOscuro(activo: Boolean) {
        dataStore.edit { it[Claves.TEMA_OSCURO] = activo }
    }

    suspend fun guardarNombreUsuario(nombre: String) {
        dataStore.edit { it[Claves.NOMBRE_USUARIO] = nombre.trim() }
    }

    suspend fun guardarOrden(orden: OrdenContactos) {
        dataStore.edit { it[Claves.ORDEN] = orden.name }
    }

    // [E] Borra todas las preferencias del fichero
    suspend fun restablecer() {
        dataStore.edit { it.clear() }
    }
}
