package com.example.applicationschoolapp.domain.usecases.get

import com.example.applicationschoolapp.data.RetrofitRepository
import javax.inject.Inject

class GetAllApplicationsUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke() = retrofitRepository.getAllApplications()
}