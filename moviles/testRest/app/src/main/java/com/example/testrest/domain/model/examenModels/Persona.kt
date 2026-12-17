package com.example.testrest.domain.model.examenModels

data class Persona(
    val id : Int,
    val nombre: String,
    var libros: List<Libro>,
)