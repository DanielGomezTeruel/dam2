package com.example.practicaparacompose1.domain.useCases.auth

import com.example.practicaparacompose1.data.repositories.AuthRepository
import com.example.practicaparacompose1.domain.model.examenModels.Login
import jakarta.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository : AuthRepository
){
    suspend operator fun invoke(login : Login) = authRepository.login(login)
}