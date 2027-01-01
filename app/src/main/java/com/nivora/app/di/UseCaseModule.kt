package com.nivora.app.di

import com.nivora.app.data.repository.MeasurementRepository
import com.nivora.app.data.repository.UserRepository
import com.nivora.app.domain.usecase.CalculateHealthMetricsUseCase
import com.nivora.app.domain.usecase.GetHealthProfileUseCase
import com.nivora.app.domain.usecase.SaveUserProfileUseCase
import com.nivora.app.data.datastore.UserPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideCalculateMetrics() = CalculateHealthMetricsUseCase()

    @Provides
    fun provideGetHealthProfile(
        userRepo: UserRepository,
        measurementRepo: MeasurementRepository,
        calculate: CalculateHealthMetricsUseCase
    ) = GetHealthProfileUseCase(userRepo, measurementRepo, calculate)

    @Provides
    fun provideSaveUserProfile(
        userRepo: UserRepository,
        measurementRepo: MeasurementRepository,
        prefs: UserPreferences
    ) = SaveUserProfileUseCase(userRepo, measurementRepo, prefs)
}
