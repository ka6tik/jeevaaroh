package com.nivora.app.data

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nivora.app.data.db.NivoraDatabase
import com.nivora.app.data.db.UserDao
import com.nivora.app.data.db.entities.UserEntity
import com.nivora.app.health.ActivityLevel
import com.nivora.app.health.FitnessGoal
import com.nivora.app.health.FoodPreference
import com.nivora.app.health.Sex
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import com.google.common.truth.Truth.assertThat

@RunWith(AndroidJUnit4::class)
class UserDaoTest {

    private lateinit var db: NivoraDatabase
    private lateinit var dao: UserDao

    @Before
    fun setup() {
        // In-memory, unencrypted DB for testing (no SQLCipher needed in tests)
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, NivoraDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = db.userDao()
    }

    @After
    fun teardown() { db.close() }

    private fun makeUser(id: String = "user-1") = UserEntity(
        id = id, name = "Test User", email = "test@example.com", phone = null,
        dateOfBirth = System.currentTimeMillis(), sex = Sex.MALE, genderIdentity = null,
        heightCm = 175.0, country = "India", state = "Karnataka", city = "Bengaluru",
        foodPreference = FoodPreference.VEGETARIAN, allergies = "[]",
        activityLevel = ActivityLevel.MODERATELY_ACTIVE, fitnessGoal = FitnessGoal.MAINTAIN,
        createdAt = System.currentTimeMillis(), updatedAt = System.currentTimeMillis()
    )

    @Test
    fun insertAndObserveUser() = runTest {
        val user = makeUser()
        dao.insert(user)
        val observed = dao.observeById("user-1").first()
        assertThat(observed).isNotNull()
        assertThat(observed?.name).isEqualTo("Test User")
    }

    @Test
    fun updateUser() = runTest {
        dao.insert(makeUser())
        val updated = makeUser().copy(name = "Updated Name")
        dao.update(updated)
        val result = dao.getFirst()
        assertThat(result?.name).isEqualTo("Updated Name")
    }

    @Test
    fun getFirstReturnsNullOnEmptyDb() = runTest {
        assertThat(dao.getFirst()).isNull()
    }

    @Test
    fun deleteUser() = runTest {
        dao.insert(makeUser())
        dao.deleteById("user-1")
        assertThat(dao.getFirst()).isNull()
    }
}
