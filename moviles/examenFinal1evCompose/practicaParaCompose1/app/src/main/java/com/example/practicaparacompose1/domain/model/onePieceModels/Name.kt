package com.example.practicaparacompose1.domain.model.onePieceModels

import com.google.gson.annotations.SerializedName

data class Name(
    @SerializedName("en"     ) var en     : String? = null,
    @SerializedName("jp"     ) var jp     : String? = null,
    @SerializedName("romaji" ) var romaji : String? = null

)
