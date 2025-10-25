package com.example.testovoe.data.remote

import com.example.testovoe.data.common.Constants
import com.example.testovoe.data.model.ConferenceDetailsApiModel
import com.example.testovoe.data.model.ConferenceResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ConferenceApi(private val client: HttpClient) {

    suspend fun getConferences(
        page: Int = 1,
        pageSize: Int = 5
    ): ConferenceResponse {
        return client.get("list") {
            parameter(Constants.API_KEY_HEADER, Constants.API_KEY)
            parameter("page", page)
            parameter("page_size", pageSize)
        }.body()
    }

    suspend fun getConferenceDetails(
        id: Int
    ): ConferenceDetailsApiModel {
        return client.get("view") {
            parameter(Constants.API_KEY_HEADER, Constants.API_KEY)
            parameter("id", id)
        }.body()
    }
}