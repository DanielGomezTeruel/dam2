package com.example.examenfinal1evviews.domain.useCases

import com.example.examenfinal1evviews.data.Personas

class DeletePersonaUseCase {

    fun deletePersona() {
        Personas.deletePersona()
    }
}