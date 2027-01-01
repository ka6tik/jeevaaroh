package com.nivora.app.data.db

import com.nivora.app.data.db.FoodSeedData
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FoodDatabaseSeeder @Inject constructor(private val foodItemDao: FoodItemDao) {
    suspend fun seedIfEmpty() {
        // Always insert — IGNORE conflict strategy means existing items are untouched,
        // new items (added in later app versions) are inserted automatically.
        foodItemDao.insertAll(FoodSeedData.seedFoods())
    }
}
