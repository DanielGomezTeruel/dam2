package com.example.practicaparacompose1.data.repositories


import com.example.practicaparacompose1.data.remote.api.BibliotecaApi
import com.example.practicaparacompose1.domain.model.examenModels.Login
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import retrofit2.Response
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val bibliotecaApi: BibliotecaApi
) {
    suspend fun login(login: Login): Response<Usuario> = bibliotecaApi.login(login)

}