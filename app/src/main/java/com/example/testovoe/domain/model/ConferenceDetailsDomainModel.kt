package com.example.testovoe.domain.model

data class ConferenceDetailsDomainModel(
    val id: Int,
    val name: String,
    val img: String,
    val startDate: String,
    val endDate: String,
    val country: String,
    val city: String,
    val about: String,
    val registerUrl: String,
    val categories: List<Category>
) {
    data class Category(
        val id: Int,
        val name: String,
        val url: String
    )
}