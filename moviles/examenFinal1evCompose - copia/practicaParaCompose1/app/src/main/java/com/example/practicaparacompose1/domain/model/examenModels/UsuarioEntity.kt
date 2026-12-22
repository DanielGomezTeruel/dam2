package com.example.practicaparacompose1.domain.model.examenModels

data class UsuarioEntity(
    val id : Int,
    val username: String,
    val email: String,
    val nombre: String,
    val foto: String,
    val activado: Boolean,
    val twoFactorEnabled: Boolean,
)
    fun UsuarioEntity.toModel(juegos: List<Juego>): Usuario =
        Usuario(
            this.id,
            this.username,
            this.email,
            this.nombre,
            this.foto,
            this.activado,
            this.twoFactorEnabled,
            juegos,
        )
