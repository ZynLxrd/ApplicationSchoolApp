package com.example.applicationschoolapp.domain.usecases.put

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.Application
import javax.inject.Inject

class PutApplicationUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(id: String, body: Application) = retrofitRepository.putApplication(id, body)
}