package com.example.testovoe.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConferenceResponse(
    val error: String? = null,
    val data: ConferenceData
)

@Serializable
data class ConferenceData(
    val counts: Int,
    val pagination: PaginationDto,
    val result: List<ConferenceItemDto>
)

@Serializable
data class PaginationDto(
    @SerialName("page_size")
    val pageSize: Int,
    @SerialName("current_page")
    val currentPage: Int
)

@Serializable
data class ConferenceItemDto(
    @SerialName("view_type")
    val viewType: Int,
    val conference: ConferenceDto
)

@Serializable
data class ConferenceDto(
    val id: Int,
    val name: String,
    val format: String,
    val status: String,
    @SerialName("status_title")
    val statusTitle: String,
    val url: String,
    val image: ConferenceImageDto,
    val rating: Int? = null,
    @SerialName("start_date")
    val startDate: String,
    @SerialName("end_date")
    val endDate: String,
    val oneday: Int,
    @SerialName("custom_date")
    val customDate: String? = null,
    @SerialName("country_id")
    val countryId: Int,
    val country: String,
    @SerialName("city_id")
    val cityId: Int,
    val city: String,
    val categories: List<CategoryDto>,
    @SerialName("type_id")
    val typeId: Int,
    val type: ConferenceTypeDto
)

@Serializable
data class ConferenceImageDto(
    val id: String,
    val url: String,
    val preview: String,
    @SerialName("placeholder_color")
    val placeholderColor: String? = null,
    val width: Int,
    val height: Int
)

@Serializable
data class CategoryDto(
    val id: Int,
    val name: String,
    val url: String
)

@Serializable
data class ConferenceTypeDto(
    val id: Int,
    val name: String
)