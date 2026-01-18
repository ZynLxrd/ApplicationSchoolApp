package com.example.applicationschoolapp.data.api.model
import com.google.gson.annotations.SerializedName


data class ApplicationHistory(
    @SerializedName("idApplicationHistory")
    val idApplicationHistory: Int? = null,
    @SerializedName("applicationChangeDate")
    val applicationChangeDate: String,
    @SerializedName("userId")
    val userId: Int? = null,
    @SerializedName("statusId")
    val statusId: Int,
    @SerializedName("applicationId")
    val applicationId: Int? = null,
    @SerializedName("applicationChangeType")
    val applicationChangeType: String
)