package com.example.ut4agenda.ui.agenda

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ut4agenda.R
import com.example.ut4agenda.data.Contacto

@Composable
fun FilaContacto(
    contacto: Contacto,
    onClick: () -> Unit,
    onFavoritoClick: () -> Unit,
    onBorrarClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(contacto.nombre, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${contacto.telefono} · ${contacto.categoria.etiqueta}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onFavoritoClick) {
                val icono = if (contacto.favorito) R.drawable.ic_estrella else R.drawable.ic_estrella_vacia
                Icon(
                    painterResource(icono),
                    contentDescription =
                        if (contacto.favorito) "Quitar de favoritos" else "Marcar como favorito"
                )
            }
            IconButton(onClick = onBorrarClick) {
                Icon(
                    painterResource(R.drawable.ic_borrar),
                    contentDescription = "Borrar ${contacto.nombre}"
                )
            }
        }
    }
}