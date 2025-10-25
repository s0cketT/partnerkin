package com.example.testovoe.data.repository

import com.example.testovoe.data.common.Resource
import com.example.testovoe.data.extensions.mapToExceptionDomainModel
import com.example.testovoe.data.mapper.MapConferenceDetailsToDomain
import com.example.testovoe.data.mapper.MapConferenceToDomain
import com.example.testovoe.data.remote.ConferenceApi
import com.example.testovoe.domain.model.ConferenceDetailsDomainModel
import com.example.testovoe.domain.model.ConferenceDomainModel
import com.example.testovoe.domain.model.ExceptionDomainModel
import com.example.testovoe.domain.repository.IConferenceRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ConferenceRepositoryImpl(
    private val conferenceApi: ConferenceApi,
    private val conferenceMapper: MapConferenceToDomain,
    private val conferenceDetailsMapper: MapConferenceDetailsToDomain
) : IConferenceRepository {

    override suspend fun getConferences(
        page: Int,
        pageSize: Int
    ): Resource<ConferenceDomainModel, ExceptionDomainModel> {
        return withContext(Dispatchers.IO) {
            runCatching {
                val response = conferenceApi.getConferences()
                val domainModel = conferenceMapper.toDomainModel(response)
                Resource.Success<ConferenceDomainModel, ExceptionDomainModel>(domainModel!!)
            }.getOrElse {
                Resource.Error(it.mapToExceptionDomainModel())
            }
        }
    }

    override suspend fun getConferenceDetails(
        id: Int
    ): Resource<ConferenceDetailsDomainModel, ExceptionDomainModel> {
        return withContext(Dispatchers.IO) {
            runCatching {
                val response = conferenceApi.getConferenceDetails(id)
                val domainModel = conferenceDetailsMapper.toDomainModel(response)
                Resource.Success<ConferenceDetailsDomainModel, ExceptionDomainModel>(domainModel!!)
            }.getOrElse {
                Resource.Error(it.mapToExceptionDomainModel())
            }
        }
    }
}
