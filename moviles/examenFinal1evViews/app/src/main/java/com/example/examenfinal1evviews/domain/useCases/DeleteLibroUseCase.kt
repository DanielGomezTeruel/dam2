package com.example.examenfinal1evviews.domain.useCases

import com.example.examenfinal1evviews.data.Personas
import com.example.examenfinal1evviews.domain.model.Libro

class DeleteLibroUseCase {

    fun deleteLibro() {
        Personas.deleteLibro()
    }
}