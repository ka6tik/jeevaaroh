package com.nivora.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nivora.app.data.db.entities.MeasurementEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MeasurementDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(measurement: MeasurementEntity)

    @Query("SELECT * FROM measurements WHERE userId = :userId ORDER BY measuredAt DESC")
    fun observeForUser(userId: String): Flow<List<MeasurementEntity>>

    @Query("SELECT * FROM measurements WHERE userId = :userId ORDER BY measuredAt DESC LIMIT 1")
    suspend fun getLatestForUser(userId: String): MeasurementEntity?

    @Query("SELECT * FROM measurements WHERE userId = :userId ORDER BY measuredAt DESC")
    suspend fun getAllForUser(userId: String): List<MeasurementEntity>

    @Query("DELETE FROM measurements WHERE id = :id")
    suspend fun deleteById(id: String)
}
