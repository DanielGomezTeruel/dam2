package com.example.examenfinal1evviews.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.examenfinal1evviews.domain.model.Libro
import com.example.examenfinal1evviews.domain.model.Persona
import com.example.examenfinal1evviews.domain.useCases.AddLibroUseCase
import com.example.examenfinal1evviews.domain.useCases.CargarPersonasUseCase
import com.example.examenfinal1evviews.domain.useCases.DeleteLibroUseCase
import com.example.examenfinal1evviews.domain.useCases.DeletePersonaUseCase
import com.example.examenfinal1evviews.domain.useCases.SelectLibroUseCase
import com.example.examenfinal1evviews.domain.useCases.SelectPersonaUseCase


class MainViewModel(
    private val addLibroUseCase: AddLibroUseCase,
    private val cargarPersonasUseCase: CargarPersonasUseCase,
    private val deleteLibroUseCase: DeleteLibroUseCase,
    private val deletePersonaUseCase: DeletePersonaUseCase,
    private val selectLibroUseCase: SelectLibroUseCase,
    private val selectPersonaUseCase: SelectPersonaUseCase,
) : ViewModel() {

    private val _state = MutableLiveData(
        MainState(
            personas = listOf(),
            libros =  listOf(),
            selectedPersona = null,
        )
    )

    val state: LiveData<MainState> = _state

    init {
        handleCargarPersonas()
    }

    fun handleCargarPersonas() {
        _state.value = _state.value?.copy(
            personas = cargarPersonasUseCase.dameLista(),
        )
    }


    fun handleDeletePersona() {
        deletePersonaUseCase.deletePersona()
        handleCargarPersonas()
    }

    fun handleDeleteLibro() {
        deleteLibroUseCase.deleteLibro()
        handleCargarPersonas()
    }

    fun handleAddLibro() {
        if(_state.value?.libro !=null) {
            state.value?.libro?.titulo?.isBlank()?.let {
                if (!it) {
                    addLibroUseCase.addLibro(_state.value?.libro ?: Libro(titulo = "", autor = "", genero = "", leido = false, selected = false))
                    handleCargarPersonas()
                } else {
                    _state.value = _state.value?.copy(
                        error = "No debes dejar el titulo en blanco"
                    )
                }
            }
        }else {
            _state.value = _state.value?.copy(
                error = "Libro no encontrado"
            )
        }
    }

    fun handleSelectPersona(persona: Persona) {
        selectPersonaUseCase.selectPersona(persona)
        _state.value=_state.value?.copy(
                personas = cargarPersonasUseCase.dameLista(),
                selectedPersona = persona,
                libros = persona.libros)

    }

    fun handleSelectLibro(libro: Libro) {
        val selectedPersona: Persona? = selectLibroUseCase.selectLibro(libro)
        _state.value= _state.value?.copy(
                personas = cargarPersonasUseCase.dameLista(),
                selectedPersona = selectedPersona,
            )

    }

    fun handleChangeLibro(libro: Libro) {
        _state.value=_state.value?.copy(
                libro = libro
            )
    }

    fun limpiarError() {
        _state.value=_state.value?.copy(
                error = null
            )

    }

}

class MainViewModelFactory(
    private val addLibroUseCase: AddLibroUseCase,
    private val cargarPersonasUseCase: CargarPersonasUseCase,
    private val deleteLibroUseCase: DeleteLibroUseCase,
    private val deletePersonaUseCase: DeletePersonaUseCase,
    private val selectLibroUseCase: SelectLibroUseCase,
    private val selectPersonaUseCase: SelectPersonaUseCase,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(
                addLibroUseCase,
                cargarPersonasUseCase,
                deleteLibroUseCase,
                deletePersonaUseCase,
                selectLibroUseCase,
                selectPersonaUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}