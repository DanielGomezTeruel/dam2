package com.example.examenfinal1evviews.di

import com.example.examenfinal1evviews.domain.useCases.AddLibroUseCase
import com.example.examenfinal1evviews.domain.useCases.CargarPersonasUseCase
import com.example.examenfinal1evviews.domain.useCases.DeleteLibroUseCase
import com.example.examenfinal1evviews.domain.useCases.DeletePersonaUseCase
import com.example.examenfinal1evviews.domain.useCases.SelectLibroUseCase
import com.example.examenfinal1evviews.domain.useCases.SelectPersonaUseCase


object AppModule {

    val addLibroUseCase : AddLibroUseCase = AddLibroUseCase()

    val cargarPersonasUseCase : CargarPersonasUseCase = CargarPersonasUseCase()

    val deleteLibroUseCase : DeleteLibroUseCase = DeleteLibroUseCase()

    val deletePersonaUseCase : DeletePersonaUseCase = DeletePersonaUseCase()

    val selectLibroUseCase : SelectLibroUseCase = SelectLibroUseCase()

    val selectPersonaUseCase : SelectPersonaUseCase = SelectPersonaUseCase()

}