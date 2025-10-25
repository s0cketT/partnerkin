package com.example.testovoe.domain.usecase

import com.example.testovoe.data.common.Resource
import com.example.testovoe.domain.model.ConferenceDetailsDomainModel
import com.example.testovoe.domain.model.ExceptionDomainModel
import com.example.testovoe.domain.repository.IConferenceRepository

class GetConferenceDetailsUseCase(
    private val conferenceDetailsRepository: IConferenceRepository
){
    suspend operator fun invoke(id: Int): Resource<ConferenceDetailsDomainModel, ExceptionDomainModel> {
        return conferenceDetailsRepository.getConferenceDetails(id)
    }
}
