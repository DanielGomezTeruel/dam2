package com.example.practicaparacompose1.domain.model

data class Persona(
    val id : Int,
    val nombre: String,
    var libros: List<Libro>,
)
