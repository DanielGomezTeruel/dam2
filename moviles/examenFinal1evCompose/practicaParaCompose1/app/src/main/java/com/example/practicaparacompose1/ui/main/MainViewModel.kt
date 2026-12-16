package com.example.practicaparacompose1.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.practicaparacompose1.domain.model.examenModels.Libro
import com.example.practicaparacompose1.domain.model.examenModels.Persona
import com.example.practicaparacompose1.domain.useCases.libroUseCases.AddLibroUseCase
import com.example.practicaparacompose1.domain.useCases.personaUseCases.CargarPersonasUseCase
import com.example.practicaparacompose1.domain.useCases.libroUseCases.ChangeLeidoUseCase
import com.example.practicaparacompose1.domain.useCases.libroUseCases.DeleteLibroUseCase
import com.example.practicaparacompose1.domain.useCases.personaUseCases.DeletePersonaUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.collections.listOf

@HiltViewModel
class MainViewModel @Inject constructor(
    private val addLibroUseCase: AddLibroUseCase,
    private val cargarPersonasUseCase: CargarPersonasUseCase,
    private val deleteLibroUseCase: DeleteLibroUseCase,
    private val deletePersonaUseCase: DeletePersonaUseCase,
    private val changeLeidoUseCase : ChangeLeidoUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(
        MainState(
            personas = listOf(),
            personaSeleccionada = null,
            libroSeleccionado = null,
        )
    )

    val state: StateFlow<MainState> = _state.asStateFlow()

    init {
        refrescar()
    }

    private fun refrescar() {
        val personas = cargarPersonasUseCase.dameLista()
        _state.update { estado ->
            estado.copy(
                personas = personas,
                personaSeleccionada = personas.find { it.id == estado.personaSeleccionada?.id },
            )
        }
    }

    private fun limpiarLibro() {
        _state.update {
            it.copy(
                libroSeleccionado = null,
            )
        }
    }

    fun handleDeletePersona(){
        if(_state.value.personaSeleccionada != null) {
            if (deletePersonaUseCase.deletePersona(_state.value.personaSeleccionada)) {
                refrescar()
                limpiarLibro()
            } else {
                _state.update {
                    it.copy(error = "No puedes borrar una persona si tiene libros")
                }
            }
        }else{
            _state.update {
                it.copy(error = "No hay persona seleccionada")
            }
        }
    }

    fun handleDeleteLibro(libro: Libro) {
        if(_state.value.personaSeleccionada!=null) {
            deleteLibroUseCase.deleteLibro(libro, _state.value.personaSeleccionada)
            refrescar()
            limpiarLibro()
        }else{
            _state.update {
                it.copy(error = "Selecciona la persona que quiere añadir el libro")
            }
        }
    }

    fun handleAddLibro() {
        if(!state.value.libro.titulo.isBlank()) {
            addLibroUseCase.addLibro(_state.value.libro, _state.value.personaSeleccionada)
            refrescar()
        }else{
            _state.update {
                it.copy(error = "No debes dejar el titulo en blanco")
            }
        }
    }

    fun handleSelectPersona(persona: Persona) {
        if(state.value.personaSeleccionada != persona){
        _state.update {
            it.copy(
                personaSeleccionada = persona,
                libroSeleccionado = null,
            )
        }
        }else{
            _state.update {
                it.copy(
                    personaSeleccionada = null,
                    libroSeleccionado = null,
                )
            }
        }
    }

    fun handleSelectLibro(libro: Libro) {
        if(state.value.libroSeleccionado != libro) {
            _state.update {
                it.copy(
                    libroSeleccionado = libro,
                )
            }
        }else{
            _state.update {
                it.copy(
                    libroSeleccionado = null,
                )
            }
        }
    }

    fun handleChangeLibro(libro: Libro) {
        _state.update {
            it.copy(
                libro = libro
            )
        }
    }

    fun handleChangeLeido(libro: Libro, leido: Boolean){
        changeLeidoUseCase.changeLeido(libro,leido, _state.value.personaSeleccionada)
        refrescar()
    }

    fun limpiarError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }


}

class MainViewModelFactory(
    private val addLibroUseCase: AddLibroUseCase,
    private val cargarPersonasUseCase: CargarPersonasUseCase,
    private val deleteLibroUseCase: DeleteLibroUseCase,
    private val deletePersonaUseCase: DeletePersonaUseCase,
    private val changeLeidoUseCase : ChangeLeidoUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(
                addLibroUseCase,
                cargarPersonasUseCase,
                deleteLibroUseCase,
                deletePersonaUseCase,
                changeLeidoUseCase,
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}