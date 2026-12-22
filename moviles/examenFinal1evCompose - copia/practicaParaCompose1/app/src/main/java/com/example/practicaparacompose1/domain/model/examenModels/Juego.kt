package com.example.practicaparacompose1.domain.model.examenModels

data class Juego (
    val id: Int,
    val nombre: String,
    val foto: String,
    val horasJuego: Int,
    val usuarioId: Int,
    val usuario: String,
)

fun Juego.toData() =
    JuegoData(
        this.nombre,
        this.foto,
        this.horasJuego,
        this.usuarioId
    )
