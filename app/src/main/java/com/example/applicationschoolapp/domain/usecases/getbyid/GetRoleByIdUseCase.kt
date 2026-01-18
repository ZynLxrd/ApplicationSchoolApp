package com.example.applicationschoolapp.domain.usecases.getbyid

import com.example.applicationschoolapp.data.RetrofitRepository
import javax.inject.Inject

class GetRoleByIdUseCase @Inject constructor(
    private val retrofitRepository: RetrofitRepository
) {
    suspend fun invoke(id: String) = retrofitRepository.getRoleById(id)
}