package com.example.applicationschoolapp.domain.usecases.post

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.Message
import javax.inject.Inject

class PostMessageUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(body: Message) = retrofitRepository.postMessage(body)
}