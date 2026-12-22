package com.example.practicaparacompose1.domain.model.examenModels

data class UsuarioLogin(
    val foto: String,
    val email: String,
    val username: String,
    val nombre: String,
    val id : Int,
)

fun UsuarioLogin.toUsuario() : Usuario =
    Usuario(
        id = this.id,
        username = this.username,
        email = this.email,
        nombre = this.nombre,
        foto = this.foto,
        activado = true,
        twoFactorEnabled = false,
        juegos = listOf(),
    )
