package com.example.practicaparacompose1.domain.useCases.personaUseCases

import com.example.practicaparacompose1.data.repositories.Personas
import com.example.practicaparacompose1.domain.model.examenModels.Persona
import javax.inject.Inject

class DeletePersonaUseCase @Inject constructor(){

    fun deletePersona(persona: Persona?) :Boolean{
        return Personas.deletePersona(persona)
    }
}