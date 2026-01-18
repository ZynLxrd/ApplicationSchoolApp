package com.example.applicationschoolapp.utils

import retrofit2.Response

abstract class BaseApiResponse {


    suspend fun <T> safeApiCall(api: suspend () -> Response<T>): NetworkResult<T> {
        try {
            val response = api()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    return NetworkResult.Success(body)
                } ?: return ErrorMessage("Body is Empty")
            } else {
                return ErrorMessage("${response.code()} ${response.message()}")
            }
        }
        catch (e: Exception) {
            return ErrorMessage(e.message.toString())
        }
    }

    private fun <T> ErrorMessage(e: String): NetworkResult.Error<T> =
        NetworkResult.Error(data = null, message ="Api call failed with: ${e}")
}