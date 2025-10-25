package com.example.testovoe.domain.model

data class ConferenceDomainModel(
    val currentPage: Int,
    val conferences: List<Conference>
) {
    data class Conference(
        val id: Int,
        val title: String,
        val img: String,
        val start_date: String,
        val end_date: String,
        val country: String,
        val city: String,
        val status: String,
        val format: String,
        val categories: List<Category>,
        val oneDay: Int,
    )

    data class Category(
        val id: Int,
        val name: String,
        val url: String
    )
}



