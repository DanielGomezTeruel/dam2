package com.example.practicaparacompose1.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Path

interface OnePieceApi {

    @GET("characters")
    suspend fun getAllCharacters(): List<>

    @GET("devil-fruits")
    suspend fun getAllDevilFruits(): List<HPCharacter>

}