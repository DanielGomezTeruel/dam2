package com.example.practicaparacompose1.ui.main

import com.example.practicaparacompose1.domain.model.examenModels.Libro
import com.example.practicaparacompose1.domain.model.examenModels.Persona


data class MainState(

    val personas : List<Persona>,

    val libro : Libro = Libro(
        titulo = "Titulo",
        autor = "Autor",
        leido = true,
        genero = "Fantasía",
    ),

    val personaSeleccionada: Persona?,

    val libroSeleccionado : Libro?,

    val error: String? = null,


    )