package com.nivora.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.nivora.app.data.db.entities.BadgeEntity
import com.nivora.app.data.db.entities.ChallengeEntity
import com.nivora.app.data.db.entities.DoctorEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChallengeDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(items: List<ChallengeEntity>)

    @Update
    suspend fun update(item: ChallengeEntity)

    @Query("SELECT * FROM challenges WHERE isActive = 1 ORDER BY startedAtMs DESC")
    fun activeChallenges(): Flow<List<ChallengeEntity>>

    @Query("SELECT * FROM challenges WHERE completedAtMs IS NOT NULL ORDER BY completedAtMs DESC")
    fun completedChallenges(): Flow<List<ChallengeEntity>>

    @Query("SELECT * FROM badges ORDER BY earnedAtMs DESC")
    fun allBadges(): Flow<List<BadgeEntity>>

    @Query("UPDATE challenges SET currentProgress = 0.0 WHERE id IN (:ids) AND isActive = 1")
    suspend fun resetProgress(ids: List<String>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBadge(badge: BadgeEntity)
}

@Dao
interface DoctorDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(doctors: List<DoctorEntity>)

    @Query("SELECT * FROM doctors WHERE city LIKE '%' || :city || '%' OR :city = '' ORDER BY rating DESC")
    fun searchByCity(city: String): Flow<List<DoctorEntity>>

    @Query("SELECT * FROM doctors WHERE specialty LIKE '%' || :spec || '%' ORDER BY rating DESC")
    fun searchBySpecialty(spec: String): Flow<List<DoctorEntity>>

    @Query("SELECT * FROM doctors WHERE isFavorite = 1")
    fun favorites(): Flow<List<DoctorEntity>>

    @Query("UPDATE doctors SET isFavorite = :fav WHERE id = :id")
    suspend fun setFavorite(id: String, fav: Boolean)
}
