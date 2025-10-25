package com.example.testovoe.presentation.components

import com.example.testovoe.domain.model.ConferenceDetailsDomainModel
import com.example.testovoe.domain.model.ConferenceDomainModel


val mockConference = ConferenceDomainModel.Conference(
    id = 1,
    title = "Affiliate World Europe 2025",
    img = "",
    start_date = "2025-06-05",
    end_date = "2025-06-06",
    country = "Испания",
    city = "Барселона",
    status = "Активна",
    format = "Офлайн",
    categories = emptyList(),
    oneDay = 0
)

val mockConferenceDetails = ConferenceDetailsDomainModel(
    id = 1,
    name = "SiGMA Africa 2025",
    img = "https://partnerkin.com/uploads/webp/conferences/81e62a7f948c48175e7d5eaa.webp",
    startDate = "2025-03-10",
    endDate = "2025-03-12",
    country = "ЮАР",
    city = "Кейптаун",
    about = "SiGMA Africa 2025 пройдет с 10 по 12 марта в Кейптауне на территории Sun Exhibits. " +
            "Организаторы планируют собрать 2500 представителей гемблинг и беттинг ниш, включая " +
            "аффилиатов, операторов и поставщиков услуг.",
    registerUrl = "https://partnerkin.com/events/sigma-africa-2025",
    categories = listOf(
        ConferenceDetailsDomainModel.Category(
            id = 4,
            name = "Affiliate",
            url = "affiliate"
        ),
    )
)
