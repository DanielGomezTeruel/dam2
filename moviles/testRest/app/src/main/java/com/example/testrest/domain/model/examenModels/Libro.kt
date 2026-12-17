package com.example.testrest.domain.model.examenModels

data class Libro (
    val titulo: String,
    val autor: String,
    val genero: String,
    var leido: Boolean,
)