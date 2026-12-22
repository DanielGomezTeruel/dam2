package com.example.practicaparacompose1.domain.useCases.juegoUseCases

import com.example.practicaparacompose1.data.repositories.JuegoRepository
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import javax.inject.Inject

class UpdateJuegoUseCase @Inject constructor(
    private val juegoRepository: JuegoRepository,
) {
    suspend fun updateJuego(juego: Juego){
        juegoRepository.updateJuego(juego)
    }

}
