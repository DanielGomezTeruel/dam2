package com.example.testrest.domain.useCases.cosaUseCases

import com.example.testrest.data.repositories.CosaRepository
import javax.inject.Inject

class CargarCosasUseCase @Inject constructor(
    private val cosaRepository: CosaRepository
){
    suspend operator fun invoke() = cosaRepository.getAllCosas()
}