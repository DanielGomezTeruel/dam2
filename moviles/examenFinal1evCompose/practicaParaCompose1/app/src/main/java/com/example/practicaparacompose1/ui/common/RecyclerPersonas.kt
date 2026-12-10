package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.practicaparacompose1.domain.model.examenModels.Persona

@Composable
fun RecyclerPersonas(
    personas: List<Persona>,
    personaSeleccionada: Persona?,
    onSelectPersona: (Persona) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxSize()
    ) {
        items(
            items = personas,
            key = { persona -> persona.id }
        ) { persona ->
            ItemPersona(
                persona = persona,
                personaIsSeleccionada = persona == personaSeleccionada,
                onSelectPersona = onSelectPersona
            )
        }
    }
}