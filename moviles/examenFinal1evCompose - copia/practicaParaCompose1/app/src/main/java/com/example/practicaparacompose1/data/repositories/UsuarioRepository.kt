package com.example.practicaparacompose1.data.repositories

import android.util.Log
import com.example.practicaparacompose1.data.commons.ErrorHandler
import com.example.practicaparacompose1.data.commons.NetworkResult
import com.example.practicaparacompose1.data.remote.api.BibliotecaApi
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import com.example.practicaparacompose1.domain.model.examenModels.toModel
import com.example.practicaparacompose1.data.commons.DataConstantes
import retrofit2.HttpException
import java.lang.String.format
import javax.inject.Inject

class UsuarioRepository @Inject constructor(
    private val bibliotecaApi: BibliotecaApi,
    private val juegoRepository: JuegoRepository,
) {
    suspend fun getAllUsuarios(): NetworkResult<List<Usuario>> {
        return try {
            val usuarios = bibliotecaApi.getAllUsuarios()
            NetworkResult.Success(usuarios.map { usuarioEntity ->
                usuarioEntity.toModel(
                    juegoRepository.getAllJuegosById(usuarioEntity.id)
                )
            }
            )
        } catch (e: HttpException) {
            Log.d(
                DataConstantes.TAG_DEVILFRUIT_REPOSITORY,
                String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message())
            )
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(
                DataConstantes.TAG_DEVILFRUIT_REPOSITORY,
                format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage)
            )
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun deleteUsuario(usuario: Usuario?): Boolean {
        var retorno = false
        usuario?.let {
            if (usuario.juegos.isEmpty()) {
                retorno = true
                bibliotecaApi.deleteUsuarioById(usuario.id)
            }
        }
        return retorno
    }
}