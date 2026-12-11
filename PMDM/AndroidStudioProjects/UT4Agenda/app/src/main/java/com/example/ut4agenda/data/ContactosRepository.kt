package com.example.ut4agenda.data

import kotlinx.coroutines.flow.Flow

class ContactosRepository(private val dao: ContactoDao) {

    val contactos: Flow<List<Contacto>> = dao.obtenerTodos()

    fun contacto(id: Int): Flow<Contacto?> = dao.obtenerPorId(id)

    suspend fun guardar(contacto: Contacto) = dao.guardar(contacto)

    suspend fun borrar(contacto: Contacto) = dao.borrar(contacto)

    suspend fun cambiarFavorito(contacto: Contacto) =
        dao.actualizar(contacto.copy(favorito = !contacto.favorito))

    /** Si la tabla está vacía, inserta los contactos de ejemplo. */
    suspend fun cargarEjemplosSiVacia() {
        if (dao.contar() == 0) dao.insertarTodos(contactosEjemplo)
    }
}