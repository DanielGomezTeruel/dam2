package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
fun EditHoras(
    juego: Juego?,
    onChangeJuego: (Juego?) -> Unit,
    updateJuego: () -> Unit,
) {
    Row() {
        Column(Modifier.weight(0.2F)) {
            Icons.Default.Lock
        }
        TextField(
            modifier = Modifier.weight(0.4F),
            value = if(juego?.horasJuego!=null) juego.horasJuego.toString() else "No seleccionado",
            textStyle = TextStyle(fontSize = Dimens.textSizeMedium),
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
            Text("Actualizar horas de juego")
        }
    }
}