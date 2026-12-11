package com.example.ut4agenda.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactoDao {

    // ---------- Lecturas que se actualizan solas: devuelven Flow ----------
    @Query("SELECT * FROM contactos ORDER BY nombre COLLATE NOCASE")
    fun obtenerTodos(): Flow<List<Contacto>>

    @Query("SELECT * FROM contactos WHERE id = :id")
    fun obtenerPorId(id: Int): Flow<Contacto?>

    @Query("SELECT * FROM contactos WHERE nombre LIKE '%' || :texto || '%' ORDER BY nombre")
    fun buscar(texto: String): Flow<List<Contacto>>

    // ---------- Operaciones puntuales: funciones suspend ----------
    @Query("SELECT COUNT(*) FROM contactos")
    suspend fun contar(): Int

    @Insert
    suspend fun insertar(contacto: Contacto): Long

    @Insert
    suspend fun insertarTodos(contactos: List<Contacto>)

    @Update
    suspend fun actualizar(contacto: Contacto)

    @Upsert
    suspend fun guardar(contacto: Contacto)

    @Delete
    suspend fun borrar(contacto: Contacto)

    @Query("DELETE FROM contactos")
    suspend fun borrarTodos()
}