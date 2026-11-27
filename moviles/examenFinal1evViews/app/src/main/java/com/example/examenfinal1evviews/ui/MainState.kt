package com.example.examenfinal1evviews.ui

import com.example.examenfinal1evviews.domain.model.Libro
import com.example.examenfinal1evviews.domain.model.Persona



data class MainState(

    val personas : List<Persona>,

    val libros : List<Libro>,


    val libro : Libro = Libro(
        titulo = "Titulo",
        autor = "Autor",
        leido = true,
        genero = "Fantasía",
        selected = false,
    ),

    val selectedPersona: Persona?,


    val error: String? = null,


    )