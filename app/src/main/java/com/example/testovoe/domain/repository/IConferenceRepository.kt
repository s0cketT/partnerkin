package com.example.testovoe.domain.repository

import com.example.testovoe.data.common.Resource
import com.example.testovoe.domain.model.ConferenceDetailsDomainModel
import com.example.testovoe.domain.model.ConferenceDomainModel
import com.example.testovoe.domain.model.ExceptionDomainModel

interface IConferenceRepository {
    suspend fun getConferences(
        page: Int = 1,
        pageSize: Int = 5
    ): Resource<ConferenceDomainModel, ExceptionDomainModel>

    suspend fun getConferenceDetails(
        id: Int
    ): Resource<ConferenceDetailsDomainModel, ExceptionDomainModel>
}