package com.example.practicaparacompose1.data.remote.api

import com.example.practicaparacompose1.domain.model.onePieceModels.DevilFruit
import com.example.practicaparacompose1.domain.model.onePieceModels.OnePieceCharacter
import retrofit2.http.GET

interface OnePieceApi {

    @GET("characters")
    suspend fun getAllCharacters(): List<OnePieceCharacter>

    @GET("devil-fruits")
    suspend fun getAllDevilFruits(): List<DevilFruit>

}