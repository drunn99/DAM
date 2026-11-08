package com.example.ut3compose

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import kotlin.random.Random
import kotlin.random.nextInt

data class Contacto (
    val id: Int,
    val nombre: String,
    val cargo: String,
    val favorito: Boolean
)

val ContactosEjemplo = listOf<Contacto>(
    Contacto(1, "Sofía Ruiz", "Desarrolladora Frontend", true),
    Contacto(2, "Carlos Mendoza", "Gerente de Proyectos", false),
    Contacto(3, "Lucia Fernández", "Diseñadora UX/UI", true),
    Contacto(4, "Mateo Gómez", "Ingeniero DevOps", false),
    Contacto(5, "Valentina Torres", "Especialista en Marketing", true),
    Contacto(6, "Alejandro Silva", "Administrador de Sistemas", false),
    Contacto(7, "Camila Morales", "Analista de Datos", true),
    Contacto(8, "Daniel Castro", "Arquitecto de Software", false),
    Contacto(9, "Mariana Ortiz", "Scrum Master", true),
    Contacto(10, "Diego Navarro", "Desarrollador Backend", false),
    Contacto(11, "Isabella Rojas", "Especialista en QA", true),
    Contacto(12, "Gabriel Vargas", "Soporte Técnico", false),
    Contacto(13, "Martina Jiménez", "Directora de Recursos Humanos", true),
    Contacto(14, "Lucas Herrera", "Consultor de Ciberseguridad", false),
    Contacto(15, "Victoria Medina", "Diseñadora Gráfica", true)
)

@Composable
fun Avatar (nombre: String, tamano: Dp) {
    val splitNombre = nombre.split(" ")
    val iniciales: String = (splitNombre[0].first().toString() + splitNombre[1].first().toString()).uppercase()
    val color = getRandomColor(nombre)

}

fun getRandomColor(nombre: String) : Color {
    val rnd = Random(nombre.length - nombre.count { x -> x == 'a' })

    return Color(
        red = rnd.nextInt(256) / 255f,
        green = rnd.nextInt(256) / 255f,
        blue = rnd.nextInt(256) / 255f,
    )
}
