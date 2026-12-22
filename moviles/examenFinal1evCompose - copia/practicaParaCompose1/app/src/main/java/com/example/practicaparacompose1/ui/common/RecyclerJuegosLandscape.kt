package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import com.example.practicaparacompose1.ui.theme.Dimens

@Composable
fun RecyclerJuegosLandscape(
    usuarioSeleccionado: Usuario?,
    juegoSeleccionado: Juego?,
    onSelectJuego: (Juego) -> Unit,
    onDeleteJuego: (Juego) -> Unit,
) {
    if (usuarioSeleccionado != null) {
        Column() {
            Card(
                Modifier.weight(0.2F)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp)
                ) {
                    AsyncImage(
                        model = usuarioSeleccionado.foto,
                        contentDescription = "profilePicture",
                        modifier = Modifier
                            .size(Dimens.minButtonWidth)
                            .weight(0.2F)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentScale = ContentScale.Fit
                    )
                    Column(Modifier.weight(0.3F)) {
                        Text(
                            text = usuarioSeleccionado.username,
                            textAlign = TextAlign.Center,
                            fontSize = Dimens.textSizeLarge
                        )
                        Text(
                            text = "${usuarioSeleccionado.juegos.size} juegos",
                            textAlign = TextAlign.Center,
                            fontSize = Dimens.textSizeSmall
                        )
                    }

                    Row(Modifier.weight(0.5F)) { }
                }
            }
            LazyColumn(
                verticalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.8F)
            ) {
                items(
                    items = usuarioSeleccionado.juegos,
                    key = { juego -> juego.id }
                ) { juego ->

                    ItemJuego(
                        juego = juego,
                        isSelected = juego.id == juegoSeleccionado?.id,
                        onSelectJuego = onSelectJuego,
                        onDeleteJuego = onDeleteJuego,
                    )
                }
            }
        }
    } else {
        Text("No hay usuario seleccionado")
    }
}