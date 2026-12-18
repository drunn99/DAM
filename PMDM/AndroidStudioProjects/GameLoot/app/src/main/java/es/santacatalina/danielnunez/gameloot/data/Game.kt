package es.santacatalina.danielnunez.gameloot.data

import android.graphics.drawable.Drawable

enum class Categoria(val categoria: String) {
    ACCIÓN("Acción"),
    AVENTURA("Aventura"),
    DEPORTES("Deportes"),
    ROL("Rol"),
    SIMULACIÓN("Simulación")
}

data class Game (val id: Int,
                val gameName: String,
                val description: String,
                val gameCover: Drawable,
                val developer: String,
                val isFavorite: Boolean,
                val hoursPlayed: Double,
                val gameScore: Double,
                val gameReview: String,
                val gameCategory: Categoria
){


}