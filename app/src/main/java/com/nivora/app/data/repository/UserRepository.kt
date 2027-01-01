package com.nivora.app.data.repository

import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.db.UserDao
import com.nivora.app.data.db.entities.UserEntity
import com.nivora.app.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao,
    private val prefs: UserPreferences
) {
    val currentUser: Flow<User?> = prefs.currentUserId.flatMapLatest { id ->
        if (id != null) userDao.observeById(id).map { it?.toDomain() }
        else userDao.observeFirst().map { it?.toDomain() }
    }

    suspend fun save(user: User, isNew: Boolean) {
        val now = System.currentTimeMillis()
        val existing = if (!isNew) userDao.getFirst() else null
        val entity = user.toEntity(createdAt = existing?.createdAt ?: now, updatedAt = now)
        if (isNew) userDao.insert(entity) else userDao.update(entity)
        prefs.setCurrentUserId(user.id)
    }

    fun observeFirst(): Flow<User?> = userDao.observeFirst().map { it?.toDomain() }

    suspend fun getFirst(): User? = userDao.getFirst()?.toDomain()
}

private fun UserEntity.toDomain(): User {
    val allergiesList = runCatching {
        val arr = JSONArray(allergies)
        List(arr.length()) { arr.getString(it) }
    }.getOrDefault(emptyList())

    return User(
        id = id, name = name, email = email, phone = phone,
        dateOfBirthEpochMs = dateOfBirth, sex = sex, genderIdentity = genderIdentity,
        heightCm = heightCm, country = country, state = state, city = city,
        foodPreference = foodPreference, allergies = allergiesList,
        activityLevel = activityLevel, fitnessGoal = fitnessGoal,
        avatarUri = avatarUri, whatsapp = whatsapp, instagram = instagram,
        facebook = facebook, youtube = youtube
    )
}

private fun User.toEntity(createdAt: Long = System.currentTimeMillis(), updatedAt: Long = createdAt): UserEntity {
    val allergiesJson = JSONArray(allergies).toString()
    return UserEntity(
        id = id, name = name, email = email, phone = phone,
        dateOfBirth = dateOfBirthEpochMs, sex = sex, genderIdentity = genderIdentity,
        heightCm = heightCm, country = country, state = state, city = city,
        foodPreference = foodPreference, allergies = allergiesJson,
        activityLevel = activityLevel, fitnessGoal = fitnessGoal,
        createdAt = createdAt, updatedAt = updatedAt,
        avatarUri = avatarUri, whatsapp = whatsapp, instagram = instagram,
        facebook = facebook, youtube = youtube
    )
}
