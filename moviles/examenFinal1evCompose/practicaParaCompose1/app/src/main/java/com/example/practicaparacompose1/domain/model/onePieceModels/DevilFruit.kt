package com.example.practicaparacompose1.domain.model.onePieceModels

import com.google.gson.annotations.SerializedName

data class DevilFruit (
    @SerializedName("id"         ) var id        : String?          = null,
    @SerializedName("created_at" ) var createdAt : String?          = null,
    @SerializedName("type"       ) var type      : String?          = null,
    @SerializedName("name"       ) var name      : Name?            = Name(),
    @SerializedName("model"      ) var model     : String?          = null,
    @SerializedName("sub_type"   ) var subType   : String?          = null,
    @SerializedName("image_url"  ) var imageUrl  : String?          = null,
    @SerializedName("users"      ) var users     : ArrayList<User> = arrayListOf()
    )
