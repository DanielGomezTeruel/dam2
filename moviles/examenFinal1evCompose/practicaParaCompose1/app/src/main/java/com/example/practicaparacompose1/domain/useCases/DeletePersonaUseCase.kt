package com.example.practicaparacompose1.domain.useCases

import com.example.practicaparacompose1.data.Personas
import com.example.practicaparacompose1.domain.model.Persona
import javax.inject.Inject

class DeletePersonaUseCase @Inject constructor(){

    fun deletePersona(persona: Persona?) :Boolean{
        return Personas.deletePersona(persona)
    }
}