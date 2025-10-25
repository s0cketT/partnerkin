package com.example.testovoe.data.mapper

import com.example.testovoe.data.model.ConferenceDetailsApiModel
import com.example.testovoe.domain.model.ConferenceDetailsDomainModel

class MapConferenceDetailsToDomain {

    fun toDomainModel(apiModel: ConferenceDetailsApiModel): ConferenceDetailsDomainModel? = runCatching {
        val conf = apiModel.data

        ConferenceDetailsDomainModel(
            id = conf.id,
            name = conf.name,
            img = conf.image.url,
            startDate = conf.startDate,
            endDate = conf.endDate,
            country = conf.country,
            city = conf.city,
            about = conf.about,
            registerUrl = conf.registerUrl,
            categories = conf.categories.map {
                ConferenceDetailsDomainModel.Category(
                    id = it.id,
                    name = it.name,
                    url = it.url
                )
            }
        )
    }.getOrElse {
        null
    }
}