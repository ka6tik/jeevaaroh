package com.nivora.app.data.repository

import com.nivora.app.data.db.FoodItemDao
import com.nivora.app.data.db.FoodLogDao
import com.nivora.app.data.db.entities.FoodItemEntity
import com.nivora.app.data.db.entities.FoodLogEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.ZoneId
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FoodRepository @Inject constructor(
    private val foodItemDao: FoodItemDao,
    private val foodLogDao: FoodLogDao
) {
    fun searchFoods(q: String): Flow<List<FoodItemEntity>> = foodItemDao.search(q)
    fun foodsByCategory(cat: String): Flow<List<FoodItemEntity>> = foodItemDao.byCategory(cat)

    suspend fun logFood(userId: String, item: FoodItemEntity, mealType: String, servings: Float) {
        val ratio = servings * item.servingSizeG / 100f
        foodLogDao.insert(FoodLogEntity(
            id = UUID.randomUUID().toString(),
            userId = userId,
            foodItemId = item.id,
            foodName = item.nameEn,
            mealType = mealType,
            servings = servings,
            servingSizeG = item.servingSizeG,
            caloriesKcal = item.caloriesPer100g * ratio,
            proteinG = item.proteinPer100g * ratio,
            carbsG = item.carbsPer100g * ratio,
            fatG = item.fatPer100g * ratio,
            fibreG = item.fibrePer100g * ratio,
            loggedAt = System.currentTimeMillis()
        ))
    }

    fun todayLogs(userId: String): Flow<List<FoodLogEntity>> {
        val (s, e) = todayRange()
        return foodLogDao.logsForDay(userId, s, e)
    }

    fun todayCalories(userId: String): Flow<Float> {
        val (s, e) = todayRange()
        return foodLogDao.totalCalories(userId, s, e).map { it ?: 0f }
    }

    fun todayProtein(userId: String): Flow<Float> {
        val (s, e) = todayRange()
        return foodLogDao.totalProtein(userId, s, e).map { it ?: 0f }
    }

    fun todayCarbs(userId: String): Flow<Float> {
        val (s, e) = todayRange()
        return foodLogDao.totalCarbs(userId, s, e).map { it ?: 0f }
    }

    fun todayFat(userId: String): Flow<Float> {
        val (s, e) = todayRange()
        return foodLogDao.totalFat(userId, s, e).map { it ?: 0f }
    }

    fun todayFibre(userId: String): Flow<Float> {
        val (s, e) = todayRange()
        return foodLogDao.totalFibre(userId, s, e).map { it ?: 0f }
    }

    suspend fun insertLog(log: FoodLogEntity) = foodLogDao.insert(log)

    suspend fun deleteLog(log: FoodLogEntity) = foodLogDao.delete(log)

    private fun todayRange(): Pair<Long, Long> {
        val zone = ZoneId.systemDefault()
        val today = LocalDate.now(zone)
        val start = today.atStartOfDay(zone).toInstant().toEpochMilli()
        val end = today.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        return start to end
    }
}
