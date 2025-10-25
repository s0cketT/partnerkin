package com.example.testovoe.domain.usecase

import com.example.testovoe.data.common.Resource
import com.example.testovoe.data.extensions.mapToExceptionDomainModel
import com.example.testovoe.domain.model.ConferenceDomainModel
import com.example.testovoe.domain.model.ExceptionDomainModel
import com.example.testovoe.domain.repository.IConferenceRepository

class GetConferenceUseCase(private val conferenceRepository: IConferenceRepository) {
    suspend operator fun invoke(): Resource<ConferenceDomainModel, ExceptionDomainModel> {
        return when (val result = conferenceRepository.getConferences()) {
            is Resource.Success -> {
                Resource.Success(result.data)
            }
            is Resource.Error -> {
                val domainException = result.exception.mapToExceptionDomainModel()
                Resource.Error(domainException)
            }
        }
    }
}