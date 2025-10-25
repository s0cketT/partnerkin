package com.example.testovoe.data.remote

import com.example.testovoe.data.common.Constants
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object NetworkFactory {

    fun createHttpClient(): HttpClient {
        return HttpClient(Android) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                    }
                )
            }

            install(DefaultRequest) {
                url(Constants.BASE_URL)
            }

            install(Logging) {
                level = io.ktor.client.plugins.logging.LogLevel.INFO
            }
        }
    }
}

