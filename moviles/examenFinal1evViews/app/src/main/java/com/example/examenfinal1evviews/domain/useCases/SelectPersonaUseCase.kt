package com.example.examenfinal1evviews.domain.useCases

import com.example.examenfinal1evviews.data.Personas
import com.example.examenfinal1evviews.domain.model.Persona

class SelectPersonaUseCase {
    fun selectPersona(persona: Persona) = Personas.selectPersona(persona)

}