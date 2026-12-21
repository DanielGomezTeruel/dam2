package com.example.testrest.domain.useCases


import com.example.testrest.data.repositories.AuthRepository
import com.example.testrest.domain.model.Login
import jakarta.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository : AuthRepository
){
    suspend operator fun invoke(username : String, password : String) = authRepository.login(Login(username, password))
}