package com.example.testovoe.data.mapper

import android.util.Log
import com.example.testovoe.data.model.ConferenceResponse
import com.example.testovoe.domain.model.ConferenceDomainModel

class MapConferenceToDomain {
    fun toDomainModel(apiModel: ConferenceResponse): ConferenceDomainModel? = runCatching {
        val pagination = apiModel.data.pagination

        val conferences = apiModel.data.result.mapNotNull { item ->
            runCatching {
                val conf = item.conference
                ConferenceDomainModel.Conference(
                    id = conf.id,
                    title = conf.name,
                    img = conf.image.url,
                    start_date = conf.startDate,
                    end_date = conf.endDate,
                    country = conf.country,
                    city = conf.city,
                    status = conf.status,
                    format = conf.format,
                    categories = conf.categories.map { cat ->
                        ConferenceDomainModel.Category(
                            id = cat.id,
                            name = cat.name,
                            url = cat.url
                        )
                    },
                    oneDay = conf.oneday
                )
            }.getOrElse {
                Log.e("MapConferenceToDomain", "Conference mapping failed: ${it.message}")
                null
            }
        }

        ConferenceDomainModel(
            currentPage = pagination.currentPage,
            conferences = conferences
        )

    }.getOrElse {
        Log.e("MapConferenceToDomain", "ConferenceDomainModel mapping failed: ${it.message}")
        null
    }
}
