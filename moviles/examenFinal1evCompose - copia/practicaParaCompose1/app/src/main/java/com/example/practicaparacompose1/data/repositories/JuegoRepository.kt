package com.example.practicaparacompose1.data.repositories

import com.example.practicaparacompose1.data.remote.api.BibliotecaApi
import com.example.practicaparacompose1.domain.model.examenModels.Juego
import com.example.practicaparacompose1.domain.model.examenModels.toData
import javax.inject.Inject

class JuegoRepository @Inject constructor(
    private val bibliotecaApi: BibliotecaApi
) {
    suspend fun getAllJuegosById(id: Int): List<Juego> = bibliotecaApi.getAllJuegosById(id)


    suspend fun deleteJuego(juego: Juego) {
        bibliotecaApi.deleteJuegoById(juego.id)
    }

    suspend fun updateJuego(juego: Juego) {
        bibliotecaApi.updateJuego(juego.id, juego.toData())
    }


}