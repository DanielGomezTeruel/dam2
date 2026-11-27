package com.example.practicaparacompose1.di

import com.example.practicaparacompose1.domain.useCases.AddLibroUseCase
import com.example.practicaparacompose1.domain.useCases.CargarPersonasUseCase
import com.example.practicaparacompose1.domain.useCases.ChangeLeidoUseCase
import com.example.practicaparacompose1.domain.useCases.DeleteLibroUseCase
import com.example.practicaparacompose1.domain.useCases.DeletePersonaUseCase


object AppModule {

    val addLibroUseCase : AddLibroUseCase = AddLibroUseCase()

    val cargarPersonasUseCase : CargarPersonasUseCase = CargarPersonasUseCase()

    val deleteLibroUseCase : DeleteLibroUseCase = DeleteLibroUseCase()

    val deletePersonaUseCase : DeletePersonaUseCase = DeletePersonaUseCase()

    val changeLeidoUseCase : ChangeLeidoUseCase = ChangeLeidoUseCase()




}