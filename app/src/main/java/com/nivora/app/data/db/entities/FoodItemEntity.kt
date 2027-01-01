package com.nivora.app.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_items")
data class FoodItemEntity(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameHi: String?,
    val category: String,
    val region: String?,
    val caloriesPer100g: Float,
    val proteinPer100g: Float,
    val carbsPer100g: Float,
    val fatPer100g: Float,
    val fibrePer100g: Float,
    val servingSizeG: Float,
    val servingName: String,
    val isUserAdded: Boolean = false,
    val source: String = "IFCT_2017"
)
