package com.example.applicationschoolapp.domain.usecases.post

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.Photo
import javax.inject.Inject

class PostPhotoUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
){
    suspend fun invoke(body: Photo) = retrofitRepository.postPhoto(body)
}