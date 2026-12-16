package com.example.practicaparacompose1.domain.useCases.libroUseCases

import com.example.practicaparacompose1.data.repositories.Personas
import com.example.practicaparacompose1.domain.model.examenModels.Libro
import com.example.practicaparacompose1.domain.model.examenModels.Persona
import javax.inject.Inject

class AddLibroUseCase @Inject constructor() {

    fun addLibro(libro: Libro, persona: Persona?){
        Personas.addLibro(libro, persona)
    }

}
