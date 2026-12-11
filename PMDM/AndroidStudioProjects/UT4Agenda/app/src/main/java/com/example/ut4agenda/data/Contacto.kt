package com.example.ut4agenda.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contactos")
data class Contacto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val cargo: String = "",
    val categoria: Categoria = Categoria.OTROS,
    val favorito: Boolean = false,
    @ColumnInfo(name = "fecha_alta")
    val fechaAlta: Long = System.currentTimeMillis()
)