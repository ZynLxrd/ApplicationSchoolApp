package com.example.applicationschoolapp.data.api.model
import com.google.gson.annotations.SerializedName


data class Message(
    @SerializedName("idMessage")
    val idMessage: Int? = null,
    @SerializedName("messageText")
    val messageText: String,
    @SerializedName("userId")
    val userId: Int? = null,
    @SerializedName("sendDate")
    val sendDate: String
)