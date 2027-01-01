package com.nivora.app.data.db.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "food_logs",
    foreignKeys = [ForeignKey(
        entity = UserEntity::class,
        parentColumns = ["id"],
        childColumns = ["userId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class FoodLogEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val foodItemId: String,
    val foodName: String,
    val mealType: String,
    val servings: Float,
    val servingSizeG: Float,
    val caloriesKcal: Float,
    val proteinG: Float,
    val carbsG: Float,
    val fatG: Float,
    val fibreG: Float,
    val loggedAt: Long
)
