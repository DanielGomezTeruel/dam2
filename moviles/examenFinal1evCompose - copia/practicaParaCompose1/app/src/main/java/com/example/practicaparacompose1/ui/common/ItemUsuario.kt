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
import androidx.compose.material.icons.filled.Games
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
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import com.example.practicaparacompose1.ui.theme.Dimens
import com.example.practicaparacompose1.ui.theme.primaryDark
import com.example.practicaparacompose1.ui.theme.primaryLight

@Composable
fun ItemUsuario(
    usuario: Usuario,
    usuarioIsSeleccionado: Boolean,
    onSelectUsuario: (Usuario) -> Unit,
    onDeleteUsuario: (Usuario) -> Unit,
) {

    Card(
        border = if (usuarioIsSeleccionado) {
            BorderStroke(2.dp, primaryLight)
        } else {
            BorderStroke(2.dp, primaryDark)
        },
        onClick = { onSelectUsuario(usuario) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
        ) {
            AsyncImage(
                model = usuario.foto,
                contentDescription = "profilePicture",
                modifier = Modifier
                    .size(Dimens.minButtonWidth)
                    .weight(0.20F)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Fit
            )
            Text(
                text = usuario.username,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.4F)
            )

            Row(Modifier.weight(0.20F)) {
                Icons.Default.Games
                Text(
                    text = "${usuario.juegos.size}",
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                )
            }

            if (usuario.juegos.isNotEmpty()) {
                Column(Modifier.weight(0.20F)) {
                    Icons.AutoMirrored.Filled.ArrowForwardIos
                }
            } else {
                Button(
                    onClick = { onDeleteUsuario(usuario) },
                    modifier = Modifier.weight(0.20F)
                ) {
                    Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = Color.Red)
                }
            }
        }
    }
}