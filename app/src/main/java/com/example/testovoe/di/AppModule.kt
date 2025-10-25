package com.example.testovoe.di

import com.example.testovoe.data.mapper.MapConferenceDetailsToDomain
import com.example.testovoe.data.mapper.MapConferenceToDomain
import com.example.testovoe.data.remote.ConferenceApi
import com.example.testovoe.data.repository.ConferenceRepositoryImpl
import com.example.testovoe.domain.repository.IConferenceRepository
import com.example.testovoe.domain.usecase.GetConferenceDetailsUseCase
import com.example.testovoe.domain.usecase.GetConferenceUseCase
import com.example.testovoe.presentation.conference_details.ConferenceDetailsViewModel
import com.example.testovoe.presentation.conference_screen.ConferenceViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single<MapConferenceToDomain> { MapConferenceToDomain() }
    single<MapConferenceDetailsToDomain> { MapConferenceDetailsToDomain() }

    single<IConferenceRepository> { ConferenceRepositoryImpl(
        conferenceApi = get<ConferenceApi>(),
        conferenceMapper = get<MapConferenceToDomain>(),
        conferenceDetailsMapper = get<MapConferenceDetailsToDomain>()
        ) }

    factory<GetConferenceUseCase> { GetConferenceUseCase(conferenceRepository = get<IConferenceRepository>()) }
    factory<GetConferenceDetailsUseCase> { GetConferenceDetailsUseCase(conferenceDetailsRepository = get<IConferenceRepository>()) }

    viewModel<ConferenceDetailsViewModel> { (id: Int) ->
        ConferenceDetailsViewModel(
            id = id,
            getConferenceDetailsUseCase = get<GetConferenceDetailsUseCase>()
            )

    }

    viewModel<ConferenceViewModel> {
        ConferenceViewModel(getConferenceUseCase = get<GetConferenceUseCase>())
    }
}