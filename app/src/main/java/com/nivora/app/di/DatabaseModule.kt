package com.nivora.app.di

import android.content.Context
import com.nivora.app.data.db.ChallengeDao
import com.nivora.app.data.db.DoctorDao
import com.nivora.app.data.db.FoodItemDao
import com.nivora.app.data.db.FoodLogDao
import com.nivora.app.data.db.LabReportDao
import com.nivora.app.data.db.MeasurementDao
import com.nivora.app.data.db.NivoraDatabase
import com.nivora.app.data.db.UserDao
import com.nivora.app.security.KeystoreKeyManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NivoraDatabase {
        val passphrase = KeystoreKeyManager.getOrCreateDatabaseKey(context)
        return NivoraDatabase.create(context, passphrase)
    }

    @Provides fun provideUserDao(db: NivoraDatabase): UserDao = db.userDao()
    @Provides fun provideMeasurementDao(db: NivoraDatabase): MeasurementDao = db.measurementDao()
    @Provides fun provideFoodItemDao(db: NivoraDatabase): FoodItemDao = db.foodItemDao()
    @Provides fun provideFoodLogDao(db: NivoraDatabase): FoodLogDao = db.foodLogDao()
    @Provides fun provideLabReportDao(db: NivoraDatabase): LabReportDao = db.labReportDao()
    @Provides fun provideChallengeDao(db: NivoraDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideDoctorDao(db: NivoraDatabase): DoctorDao = db.doctorDao()
}
