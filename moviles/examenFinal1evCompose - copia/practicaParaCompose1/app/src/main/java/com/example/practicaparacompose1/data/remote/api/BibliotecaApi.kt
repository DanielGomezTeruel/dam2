package com.example.practicaparacompose1.data.remote.api


import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.domain.model.examenModels.JuegoData
import com.example.practicaparacompose1.domain.model.examenModels.Login
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import com.example.practicaparacompose1.domain.model.examenModels.UsuarioEntity
import com.example.practicaparacompose1.data.commons.DataConstantes
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface BibliotecaApi {


    //Auth
    @POST("api/auth/login")
    suspend fun login(
        @Body login: Login
    ): Response<Usuario>

    //Usuarios
    @GET("rest/usuarios")
    suspend fun getAllUsuarios(): List<UsuarioEntity>

    @DELETE("rest/usuarios/{id}")
    suspend fun deleteUsuarioById(
        @Path(DataConstantes.ID) id: Int
    )


    //Juegos
    @GET("rest/juegos/usuario/{id}")
    suspend fun getAllJuegosById(
        @Path(DataConstantes.ID) id: Int
    ): List<Juego>

    @PUT("rest/juegos/{id}")
    suspend fun updateJuego(
        @Path(DataConstantes.ID) id: Int,
        @Body juego: JuegoData
    ): Response<Juego>

    @DELETE("rest/juegos/{id}")
    suspend fun deleteJuegoById(
        @Path(DataConstantes.ID) id: Int
    )
}