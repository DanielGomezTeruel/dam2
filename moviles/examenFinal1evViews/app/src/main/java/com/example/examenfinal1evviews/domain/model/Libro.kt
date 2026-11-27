package com.example.examenfinal1evviews.domain.model

data class Libro (
    val titulo: String,
    val autor: String,
    val genero: String,
    var leido: Boolean,
    var selected: Boolean,
)