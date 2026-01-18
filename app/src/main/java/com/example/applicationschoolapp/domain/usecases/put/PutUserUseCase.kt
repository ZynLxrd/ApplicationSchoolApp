package com.example.applicationschoolapp.domain.usecases.put

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.User
import javax.inject.Inject

class PutUserUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(id: String, body: User) = retrofitRepository.putUser(id, body)
}