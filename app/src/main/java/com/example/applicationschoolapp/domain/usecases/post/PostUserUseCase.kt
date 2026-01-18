package com.example.applicationschoolapp.domain.usecases.post

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.User
import javax.inject.Inject

class PostUserUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(body: User) = retrofitRepository.postUser(body)
}