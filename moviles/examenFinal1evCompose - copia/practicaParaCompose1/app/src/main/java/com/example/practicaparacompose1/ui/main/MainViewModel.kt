package com.example.practicaparacompose1.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicaparacompose1.data.commons.NetworkResult
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.domain.model.examenModels.Login
import com.example.practicaparacompose1.domain.model.examenModels.Usuario
import com.example.practicaparacompose1.domain.useCases.auth.LoginUseCase
import com.example.practicaparacompose1.domain.useCases.juegoUseCases.DeleteJuegoUseCase
import com.example.practicaparacompose1.domain.useCases.juegoUseCases.UpdateJuegoUseCase
import com.example.practicaparacompose1.domain.useCases.usuarioUseCases.CargarUsuariosUseCase
import com.example.practicaparacompose1.domain.useCases.usuarioUseCases.DeleteUsuarioUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val updateJuegoUseCase: UpdateJuegoUseCase,
    private val cargarUsuariosUseCase: CargarUsuariosUseCase,
    private val deleteJuegoUseCase: DeleteJuegoUseCase,
    private val deleteUsuarioUseCase: DeleteUsuarioUseCase,
    private val loginUseCase: LoginUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(
        MainState()
    )

    val state: StateFlow<MainState> = _state.asStateFlow()

    fun handleRequestLogin() {
        viewModelScope.launch {
            try {
                val login = state.value.login
                val response = loginUseCase(login)

                if (response.isSuccessful) {
                    val usuario: Usuario? = response.body()
                    if (usuario == null) {
                        _state.update {
                            it.copy(
                                error = "Login error: ${response.errorBody()}"
                            )
                        }
                    } else {
                        _state.update {
                            it.copy(
                                logged = true
                            )
                        }
                    }
                } else {
                    _state.update {
                        it.copy(
                            error = "Login error: ${response.errorBody()}"
                        )
                    }

                }

                cargarUsuarios()

            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        error = "Fallo en el login"
                    )
                }
            }
        }
    }

    private fun cargarUsuarios() {
        if (state.value.logged) {
            viewModelScope.launch {
                val usuarios = cargarUsuariosUseCase.getAllUsuarios()

                when (usuarios) {
                    is NetworkResult.Success<*> ->
                        _state.update { estado ->
                            estado.copy(
                                usuarios = usuarios.data as List<Usuario>,
                                usuarioSeleccionado = usuarios.data.find { it.id == estado.usuarioSeleccionado?.id }
                            )
                        }

                    is NetworkResult.Error<*> ->
                        _state.update { estado ->
                            estado.copy(
                                error = usuarios.message
                            )
                        }

                    else -> {
                        _state.update { estado ->
                            estado.copy(
                                error = "Error desconocido"
                            )
                        }
                    }
                }
            }
        }
    }

    private fun limpiarJuego() {
        _state.update {
            it.copy(
                juegoSeleccionado = null,
            )
        }
    }

    fun handleDeleteUsuario(usuario: Usuario) {
        viewModelScope.launch {
            if (deleteUsuarioUseCase.deleteUsuario(usuario)) {
                cargarUsuarios()
                limpiarJuego()
            } else {
                _state.update {
                    it.copy(error = "No puedes borrar un usuario si tiene juegos")
                }
            }
        }
    }


    fun handleDeleteJuego(juego: Juego) {
        viewModelScope.launch {
            if (state.value.juegoSeleccionado == juego) {
                limpiarJuego()
            }
            deleteJuegoUseCase.deleteJuego(juego)
            cargarUsuarios()
        }
    }

    fun handleSelectUsuario(usuario: Usuario) {
        if (state.value.usuarioSeleccionado != usuario) {
            _state.update {
                it.copy(
                    usuarioSeleccionado = usuario,
                    juegoSeleccionado = null,
                )
            }
        } else {
            _state.update {
                it.copy(
                    usuarioSeleccionado = null,
                    juegoSeleccionado = null,
                )
            }
        }
    }

    fun handleSelectJuego(juego: Juego) {
        if (state.value.juegoSeleccionado != juego) {
            _state.update {
                it.copy(
                    juegoSeleccionado = juego,
                )
            }
        } else {
            _state.update {
                it.copy(
                    juegoSeleccionado = null,
                )
            }
        }
    }

    fun handleChangeLogin(login: Login) {
        _state.update {
            it.copy(
                login = login
            )
        }
    }


    fun handleChangeJuego(juego: Juego?) {
        _state.update {
            it.copy(
                juegoSeleccionado = juego
            )
        }
    }

    fun handleUpdateJuego() {
        val juego = state.value.juegoSeleccionado
        cargarUsuarios()
        if (juego != null) {
            viewModelScope.launch {
                updateJuegoUseCase.updateJuego(juego)
                cargarUsuarios()
            }
        } else {
            _state.update {
                it.copy(error = "No hay juego seleccionado")
            }
        }
    }

    fun limpiarError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }


}
