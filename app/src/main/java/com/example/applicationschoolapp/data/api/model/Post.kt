package com.example.applicationschoolapp.data.api.model
import com.google.gson.annotations.SerializedName


data class Post(
    @SerializedName("idPost")
    val idPost: Int? = null,
    @SerializedName("userId")
    val userId: Int?,
    @SerializedName("roleId")
    val roleId: Int?
)