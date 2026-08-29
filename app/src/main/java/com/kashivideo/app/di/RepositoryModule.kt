package com.kashivideo.app.di

import com.kashivideo.app.repository.TimeZoneRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideTimeZoneRepository(): TimeZoneRepository {
        return TimeZoneRepository()
    }
}
