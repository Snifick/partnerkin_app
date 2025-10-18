package com.test.partnerkinapp.di

import com.test.partnerkinapp.data.remote.ConferenceApi
import com.test.partnerkinapp.data.remote.HttpClientFactory
import com.test.partnerkinapp.data.repository.ConferenceRepositoryImpl
import com.test.partnerkinapp.domain.repository.ConferenceRepository
import com.test.partnerkinapp.domain.usecase.GetConferenceDetailUseCase
import com.test.partnerkinapp.domain.usecase.GetConferencesUseCase
import com.test.partnerkinapp.presentation.screens.conferences.ConferencesViewModel
import com.test.partnerkinapp.presentation.screens.detail.ConferenceDetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { HttpClientFactory.create() }
    single { ConferenceApi(get()) }
    
    single<ConferenceRepository> { ConferenceRepositoryImpl(get()) }
    
    factory { GetConferencesUseCase(get()) }
    factory { GetConferenceDetailUseCase(get()) }
    
    viewModel { ConferencesViewModel(get(), get()) }
    viewModel { ConferenceDetailViewModel(get(), get()) }
}

