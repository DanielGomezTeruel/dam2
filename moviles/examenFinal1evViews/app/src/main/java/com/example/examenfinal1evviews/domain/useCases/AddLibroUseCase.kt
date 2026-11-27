package com.example.examenfinal1evviews.domain.useCases

import com.example.examenfinal1evviews.data.Personas
import com.example.examenfinal1evviews.domain.model.Libro

class AddLibroUseCase {

    fun addLibro(libro: Libro){
        Personas.addLibro(libro)
    }

}
