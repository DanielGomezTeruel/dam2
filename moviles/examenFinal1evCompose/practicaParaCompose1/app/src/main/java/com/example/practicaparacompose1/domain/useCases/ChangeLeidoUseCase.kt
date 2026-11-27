package com.example.practicaparacompose1.domain.useCases

import com.example.practicaparacompose1.data.Personas
import com.example.practicaparacompose1.domain.model.Libro
import com.example.practicaparacompose1.domain.model.Persona

class ChangeLeidoUseCase {

    fun changeLeido(libro: Libro?, leido: Boolean, persona: Persona?){
        Personas.changeLeido(libro, leido, persona)
    }
}