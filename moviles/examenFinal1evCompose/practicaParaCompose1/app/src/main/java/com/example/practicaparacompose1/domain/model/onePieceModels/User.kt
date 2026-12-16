package com.example.practicaparacompose1.domain.model.onePieceModels

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id"   ) var id   : String? = null,
    @SerializedName("name" ) var name : Name?   = Name()

)
