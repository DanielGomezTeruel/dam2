package com.example.testrest.ui.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testrest.data.commons.NetworkResult
import com.example.testrest.domain.model.Cosa
import com.example.testrest.domain.useCases.LoginUseCase
import com.example.testrest.domain.useCases.cosaUseCases.CargarCosasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.copy

@HiltViewModel
class MainViewModel @Inject constructor(
    private val cargarCosasUseCase : CargarCosasUseCase,
    private val loginUseCase : LoginUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(
        MainState()
    )

    val state: StateFlow<MainState> = _state.asStateFlow()

    init {
        refrescar()
    }

        private fun refrescar() {

            viewModelScope.launch {
                val cosas : NetworkResult<List<Cosa>> = cargarCosasUseCase()

                when(cosas) {
                    is NetworkResult.Success<*> ->
                        _state.update { estado ->
                        estado.copy(
                            cosas = cosas.data as List<Cosa>
                        )
                    }
                    is NetworkResult.Error<*> ->
                        _state.update { estado ->
                            estado.copy(
                                error = cosas.message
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

        fun login() {
            viewModelScope.launch {
                try {
                    val username = state.value.username
                    val password = state.value.password
                    if(username!=null && password!=null) {
                        val response = loginUseCase(username, password)
                        val cuerpo =
                            if (response.isSuccessful) response.body() else response.errorBody()
                        val texto = cuerpo?.use { it.string() }.orEmpty()

                        Log.d("Login", "Código: ${response.code()} - $texto")
                        _state.update {
                            it.copy(
                                error = "Mensaje Login: $texto"
                            )
                        }
                    }else{
                        _state.update {
                            it.copy(
                                error = "Debes rellenar usuario y contraseña"
                            )
                        }
                    }
                } catch (e: Exception) {
                    _state.update {
                        it.copy(
                            error = "Fallo en el login"
                        )
                    }
                }
            }
        }

    fun handleChangeUsername(username: String) {
        _state.update {
            it.copy(
                username = username
            )
        }
    }
    fun handleChangePassword(password: String) {
        _state.update {
            it.copy(
                password = password
            )
        }
    }
    fun onSelectCosa(cosa: Cosa) {
        if(state.value.cosaSeleccionada != cosa) {
            _state.update {
                it.copy(
                    cosaSeleccionada = cosa,
                )
            }
        }else{
            _state.update {
                it.copy(
                    cosaSeleccionada = null,
                )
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
