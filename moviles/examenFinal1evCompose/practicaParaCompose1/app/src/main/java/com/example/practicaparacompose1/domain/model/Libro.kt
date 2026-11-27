package com.example.practicaparacompose1.domain.model

data class Libro (
    val titulo: String,
    val autor: String,
    val genero: String,
    var leido: Boolean,
)