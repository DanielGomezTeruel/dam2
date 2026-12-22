package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.ui.theme.Dimens
import com.example.practicaparacompose1.ui.theme.primaryDark
import com.example.practicaparacompose1.ui.theme.primaryLight


@Composable
fun ItemJuego(
    juego: Juego,
    isSelected: Boolean,
    onSelectJuego: (Juego) -> Unit,
    onDeleteJuego: (Juego) -> Unit,
    ) {
    Card(
        border = if (isSelected) {
            BorderStroke(2.dp, primaryLight)
        } else {
            BorderStroke(2.dp, primaryDark)
        },
        onClick = { onSelectJuego(juego) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
        ) {
            AsyncImage(
                model = juego.foto,
                contentDescription = "gamePicture",
                modifier = Modifier
                    .size(Dimens.minButtonWidth)
                    .weight(0.20F)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Fit
            )
            Text(
                text = juego.nombre,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.4F)
            )

            Row(Modifier.weight(0.20F)) {
                Icon(Icons.Filled.VideogameAsset, contentDescription = "Game", tint = primaryLight)
                Text(
                    text = "${juego.horasJuego}h",
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                )
            }

            Column(Modifier.weight(0.20F)) {
                Button(
                    onClick = {onDeleteJuego(juego)}
                ) {
                    Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = Color.Red)
                }
            }
        }
    }
}