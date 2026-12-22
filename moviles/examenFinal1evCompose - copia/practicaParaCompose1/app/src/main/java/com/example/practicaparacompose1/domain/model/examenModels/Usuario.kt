package com.example.practicaparacompose1.domain.model.examenModels

data class Usuario(
    val id : Int,
    val username: String,
    val email: String,
    val nombre: String,
    val foto: String,
    val activado: Boolean,
    val twoFactorEnabled: Boolean,
    val juegos: List<Juego>,
)
