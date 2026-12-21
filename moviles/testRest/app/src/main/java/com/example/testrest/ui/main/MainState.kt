package com.example.testrest.ui.main

import com.example.testrest.domain.model.Cosa
import com.example.testrest.domain.model.examenModels.Libro
import com.example.testrest.domain.model.examenModels.Persona


data class MainState(

    val cosas : List<Cosa> = listOf(),

    val cosaSeleccionada : Cosa? = null,

    val username: String? = null,

    val password: String? = null,

    val error: String? = null,

    )