package com.example.practicaparacompose1.domain.useCases.usuarioUseCases

import com.example.practicaparacompose1.data.commons.NetworkResult
import com.example.practicaparacompose1.data.repositories.UsuarioRepository
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import javax.inject.Inject

class CargarUsuariosUseCase @Inject constructor(
    private val usuarioRepository: UsuarioRepository
){
    suspend fun getAllUsuarios() : NetworkResult<List<Usuario>> = usuarioRepository.getAllUsuarios()
}