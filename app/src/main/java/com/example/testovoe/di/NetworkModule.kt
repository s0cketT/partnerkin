package com.example.testovoe.di

import com.example.testovoe.data.remote.ConferenceApi
import com.example.testovoe.data.remote.NetworkFactory
import org.koin.dsl.module

val networkModule = module {
    
    single { NetworkFactory.createHttpClient() }
    
    single<ConferenceApi> {
        ConferenceApi(get())
    }
}