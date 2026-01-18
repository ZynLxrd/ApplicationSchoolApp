package com.example.applicationschoolapp.domain.usecases.get

import com.example.applicationschoolapp.data.RetrofitRepository
import javax.inject.Inject

class GetAllEmployeesUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke() = retrofitRepository.getAllEmployees()
}