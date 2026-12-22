package com.example.practicaparacompose1.ui.main

import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.domain.model.examenModels.Login
import com.example.practicaparacompose1.domain.model.examenModels.Usuario


data class MainState(

    val usuarios : List<Usuario> = listOf(),

    val usuarioSeleccionado: Usuario? = null,

    val juegoSeleccionado : Juego? = null,

    val login : Login = Login("username", "password"),

    val error: String? = null,

    val logged : Boolean = false,

    )