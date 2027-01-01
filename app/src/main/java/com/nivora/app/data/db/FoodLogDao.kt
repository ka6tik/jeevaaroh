package com.nivora.app.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.nivora.app.data.db.entities.FoodLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodLogDao {
    @Insert
    suspend fun insert(log: FoodLogEntity)

    @Delete
    suspend fun delete(log: FoodLogEntity)

    @Query("SELECT * FROM food_logs WHERE userId = :uid AND loggedAt >= :startMs AND loggedAt < :endMs ORDER BY loggedAt DESC")
    fun logsForDay(uid: String, startMs: Long, endMs: Long): Flow<List<FoodLogEntity>>

    @Query("SELECT SUM(caloriesKcal) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    fun totalCalories(uid: String, s: Long, e: Long): Flow<Float?>

    @Query("SELECT SUM(proteinG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    fun totalProtein(uid: String, s: Long, e: Long): Flow<Float?>

    @Query("SELECT SUM(carbsG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    fun totalCarbs(uid: String, s: Long, e: Long): Flow<Float?>

    @Query("SELECT SUM(fatG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    fun totalFat(uid: String, s: Long, e: Long): Flow<Float?>

    @Query("SELECT SUM(fibreG) FROM food_logs WHERE userId = :uid AND loggedAt >= :s AND loggedAt < :e")
    fun totalFibre(uid: String, s: Long, e: Long): Flow<Float?>

    @Query("SELECT * FROM food_logs WHERE userId = :uid ORDER BY loggedAt DESC")
    suspend fun getAllForUser(uid: String): List<FoodLogEntity>
}
