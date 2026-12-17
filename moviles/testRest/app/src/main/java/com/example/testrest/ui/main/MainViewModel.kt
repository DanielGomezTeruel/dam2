package com.example.testrest.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testrest.data.commons.NetworkResult
import com.example.testrest.domain.model.Cosa
import com.example.testrest.domain.useCases.cosaUseCases.CargarCosasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val cargarCosasUseCase : CargarCosasUseCase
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
//
//    private fun limpiarLibro() {
//        _state.update {
//            it.copy(
//                libroSeleccionado = null,
//            )
//        }
//    }
//
//    fun handleDeletePersona(){
//        if(_state.value.personaSeleccionada != null) {
//            if (deletePersonaUseCase.deletePersona(_state.value.personaSeleccionada)) {
//                refrescar()
//                limpiarLibro()
//            } else {
//                _state.update {
//                    it.copy(error = "No puedes borrar una persona si tiene libros")
//                }
//            }
//        }else{
//            _state.update {
//                it.copy(error = "No hay persona seleccionada")
//            }
//        }
//    }
//
//    fun handleDeleteLibro(libro: Libro) {
//        if(_state.value.personaSeleccionada!=null) {
//            deleteLibroUseCase.deleteLibro(libro, _state.value.personaSeleccionada)
//            refrescar()
//            limpiarLibro()
//        }else{
//            _state.update {
//                it.copy(error = "Selecciona la persona que quiere añadir el libro")
//            }
//        }
//    }
//
//    fun handleAddLibro() {
//        if(!state.value.libro.titulo.isBlank()) {
//            addLibroUseCase.addLibro(_state.value.libro, _state.value.personaSeleccionada)
//            refrescar()
//        }else{
//            _state.update {
//                it.copy(error = "No debes dejar el titulo en blanco")
//            }
//        }
//    }
//
//    fun handleSelectPersona(persona: Persona) {
//        if(state.value.personaSeleccionada != persona){
//        _state.update {
//            it.copy(
//                personaSeleccionada = persona,
//                libroSeleccionado = null,
//            )
//        }
//        }else{
//            _state.update {
//                it.copy(
//                    personaSeleccionada = null,
//                    libroSeleccionado = null,
//                )
//            }
//        }
//    }
//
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
//
//    fun handleChangeLibro(libro: Libro) {
//        _state.update {
//            it.copy(
//                libro = libro
//            )
//        }
//    }
//
//    fun handleChangeLeido(libro: Libro, leido: Boolean){
//        changeLeidoUseCase.changeLeido(libro,leido, _state.value.personaSeleccionada)
//        refrescar()
//    }
//
    fun limpiarError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }


}
