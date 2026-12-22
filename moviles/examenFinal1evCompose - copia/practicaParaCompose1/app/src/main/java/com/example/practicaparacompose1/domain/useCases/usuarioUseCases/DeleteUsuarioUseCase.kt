package com.example.practicaparacompose1.domain.useCases.usuarioUseCases

import com.example.practicaparacompose1.data.repositories.UsuarioRepository
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import javax.inject.Inject

class DeleteUsuarioUseCase @Inject constructor(
    private val usuarioRepository: UsuarioRepository,
){

    suspend fun deleteUsuario(usuario: Usuario?) :Boolean{
        return usuarioRepository.deleteUsuario(usuario)
    }
}