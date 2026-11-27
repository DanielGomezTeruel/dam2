package com.example.examenfinal1evviews.domain.model

data class Persona(
    val id : Int,
    val nombre: String,
    var selected: Boolean,
    var libros: MutableList<Libro>,
)
