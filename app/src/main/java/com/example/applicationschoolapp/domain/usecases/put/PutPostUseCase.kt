package com.example.applicationschoolapp.domain.usecases.put

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.Post
import javax.inject.Inject

class PutPostUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(id: String, body: Post) = retrofitRepository.putPost(id, body)
}