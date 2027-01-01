package com.nivora.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nivora.app.data.db.entities.FoodItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodItemDao {
    @Query("SELECT * FROM food_items WHERE nameEn LIKE '%' || :q || '%' OR nameHi LIKE '%' || :q || '%' ORDER BY nameEn LIMIT 50")
    fun search(q: String): Flow<List<FoodItemEntity>>

    @Query("SELECT * FROM food_items WHERE category = :cat ORDER BY nameEn")
    fun byCategory(cat: String): Flow<List<FoodItemEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(items: List<FoodItemEntity>)

    @Query("SELECT COUNT(*) FROM food_items WHERE isUserAdded = 0")
    suspend fun seedCount(): Int
}
