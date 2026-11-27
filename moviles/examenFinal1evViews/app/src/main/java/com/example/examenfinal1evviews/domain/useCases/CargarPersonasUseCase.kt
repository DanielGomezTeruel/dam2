package com.example.examenfinal1evviews.domain.useCases

import com.example.examenfinal1evviews.data.Personas
import com.example.examenfinal1evviews.domain.model.Persona


class CargarPersonasUseCase {

    fun dameLista() : List<Persona> = Personas.dameLista()
}