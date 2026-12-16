package com.example.practicaparacompose1.domain.useCases.devilFruitUseCases

import com.example.practicaparacompose1.data.commons.NetworkResult
import com.example.practicaparacompose1.data.repositories.DevilFruitRepository
import com.example.practicaparacompose1.domain.model.onePieceModels.DevilFruit
import javax.inject.Inject

class CargarFrutasUseCase @Inject constructor(
    private val devilFruitRepository: DevilFruitRepository
){
    suspend operator fun invoke() = devilFruitRepository.getAllDevilFruits()
}