package com.nivora.app.di

import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.db.FoodItemDao
import com.nivora.app.data.db.FoodLogDao
import com.nivora.app.data.db.MeasurementDao
import com.nivora.app.data.db.UserDao
import com.nivora.app.data.repository.FoodRepository
import com.nivora.app.data.repository.MeasurementRepository
import com.nivora.app.data.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepository(dao: UserDao, prefs: UserPreferences) =
        UserRepository(dao, prefs)

    @Provides
    @Singleton
    fun provideMeasurementRepository(dao: MeasurementDao) =
        MeasurementRepository(dao)

    @Provides
    @Singleton
    fun provideFoodRepository(foodItemDao: FoodItemDao, foodLogDao: FoodLogDao) =
        FoodRepository(foodItemDao, foodLogDao)
}
