package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.practicaparacompose1.domain.model.examenModels.Usuario

@Composable
fun RecyclerUsuarios(
    usuarios: List<Usuario>,
    usuarioSeleccionado: Usuario?,
    onSelectUsuario: (Usuario) -> Unit,
    onDeleteUsuario: (Usuario) -> Unit,
) {
    LazyColumn(
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxSize()
    ) {
        items(
            items = usuarios,
            key = { usuario -> usuario.id }
        ) { usuario ->
            ItemUsuario(
                usuario = usuario,
                usuarioIsSeleccionado = usuario == usuarioSeleccionado,
                onSelectUsuario = onSelectUsuario,
                onDeleteUsuario = onDeleteUsuario,
            )
        }
    }
}