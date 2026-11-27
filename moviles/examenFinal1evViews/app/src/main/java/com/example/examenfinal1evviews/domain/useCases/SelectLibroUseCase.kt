package com.example.examenfinal1evviews.domain.useCases

import com.example.examenfinal1evviews.data.Personas
import com.example.examenfinal1evviews.domain.model.Libro
import com.example.examenfinal1evviews.domain.model.Persona

class SelectLibroUseCase {

    fun selectLibro(libro: Libro) : Persona?= Personas.selectLibro(libro)

}