package com.example.applicationschoolapp.data.api.model
import com.google.gson.annotations.SerializedName


data class Photo(
    @SerializedName("idPhoto")
    val idPhoto: Int? = null,
    @SerializedName("typePhoto")
    val typePhoto: String,
    @SerializedName("messageId")
    val messageId: Int? = null,
    @SerializedName("photoLink")
    val photoLink: String? = null
)