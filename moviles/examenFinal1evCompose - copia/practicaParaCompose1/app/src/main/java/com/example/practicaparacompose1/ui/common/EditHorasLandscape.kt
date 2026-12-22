package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.ui.theme.Dimens

@Composable
fun EditHorasLandscape(
    juego: Juego?,
    onChangeJuego: (Juego?) -> Unit,
    updateJuego: () -> Unit,
) {
    Row(Modifier.fillMaxHeight()) {
        Column(Modifier.weight(0.2F)) {
            Icons.Default.Lock
        }
        TextField(
            modifier = Modifier.weight(0.4F),
            textStyle = TextStyle(fontSize = Dimens.textSizeSmall),
            value = if(juego?.horasJuego!=null) juego.horasJuego.toString() else "No seleccionado",
            onValueChange = { horasJuego: String ->
                if (horasJuego.toIntOrNull() != null) {
                    onChangeJuego(
                        juego?.copy(horasJuego = horasJuego.toInt()) ?: juego
                    )
                }
            }
        )

        Button(
            modifier = Modifier.weight(0.4F),
            onClick = { updateJuego() }
        ) {
            Text(
                text = "Actualizar horas de juego",
                fontSize = Dimens.textSizeSmall
            )
        }
    }
}