package com.example.applicationschoolapp.domain.usecases.post

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.Post
import javax.inject.Inject

class PostPostUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(body: Post) = retrofitRepository.postPost(body)
}