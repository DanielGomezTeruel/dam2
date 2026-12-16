package com.example.practicaparacompose1.domain.model.onePieceModels

import com.google.gson.annotations.SerializedName

data class OnePieceCharacter (

    @SerializedName("created_at"    ) var createdAt    : String?           = null,
    @SerializedName("id"            ) var id           : String?           = null,
    @SerializedName("name"          ) var name         : Name?             = null,
    @SerializedName("age"           ) var age          : String?           = null,
    @SerializedName("status"        ) var status       : String?           = null,
    @SerializedName("height"        ) var height       : String?           = null,
    @SerializedName("blood_type"    ) var bloodType    : String?           = null,
    @SerializedName("birthday"      ) var birthday     : String?           = null,
    @SerializedName("image_url"     ) var imageUrl     : String?           = null,
    @SerializedName("extra_data"    ) var extraData    : HashMap<String, String> = hashMapOf(),
    @SerializedName("first_episode" ) var firstEpisode : Int?              = null,
    @SerializedName("canon"         ) var canon        : Boolean?          = null,
    @SerializedName("first_chapter" ) var firstChapter : Int?              = null,
    @SerializedName("source"        ) var source       : String?           = null,
    @SerializedName("bounties"      ) var bounties     : ArrayList<String> = arrayListOf(),
    @SerializedName("devil_fruits"  ) var devilFruits  : ArrayList<String> = arrayListOf(),
    @SerializedName("affiliations"  ) var affiliations : ArrayList<String> = arrayListOf(),
    @SerializedName("weapons"       ) var weapons      : ArrayList<String> = arrayListOf(),
    @SerializedName("haki"          ) var haki         : ArrayList<String> = arrayListOf(),
    @SerializedName("races"         ) var races        : ArrayList<String> = arrayListOf()

)