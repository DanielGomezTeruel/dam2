package com.example.practicaparacompose1.domain.useCases

import com.example.practicaparacompose1.data.Personas
import com.example.practicaparacompose1.domain.model.Persona


class CargarPersonasUseCase {

    fun dameLista() : List<Persona> = Personas.dameLista()
}