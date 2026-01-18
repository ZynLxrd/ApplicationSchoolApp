package com.example.applicationschoolapp.domain.usecases.post

import com.example.applicationschoolapp.data.RetrofitRepository
import com.example.applicationschoolapp.data.api.model.ApplicationHistory
import javax.inject.Inject

class PostApplicationHistoryUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(body: ApplicationHistory) = retrofitRepository.postApplicationHistory(body)
}