package com.example.applicationschoolapp.data.api.model
import com.google.gson.annotations.SerializedName


data class User(
    @SerializedName("idUser")
    val idUser: Int? = null,
    @SerializedName("userLogin")
    val userLogin: String,
    @SerializedName("userPassword")
    val userPassword: String,
    @SerializedName("userName")
    val userName: String? = null,
    @SerializedName("userSurname")
    val userSurname: String? = null,
    @SerializedName("userLastname")
    val userLastname: String? = null,
    @SerializedName("userPhoneNumber")
    val userPhoneNumber: String? = null,
    @SerializedName("userPhoto")
    val userPhoto: String? = null
)