package com.nivora.app.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

data class WaterEntry(val timeMs: Long, val ml: Int)

@Singleton
class UserPreferences @Inject constructor(@ApplicationContext private val context: Context) {

    private object Keys {
        val CURRENT_USER_ID = stringPreferencesKey("current_user_id")
        val IS_ONBOARDED = booleanPreferencesKey("is_onboarded")
        val THEME_IS_DARK = booleanPreferencesKey("theme_is_dark")
        val WATER_ML = intPreferencesKey("water_ml")
        val WATER_DATE = stringPreferencesKey("water_date")
        val WATER_LOG_JSON = stringPreferencesKey("water_log_json")
        // Notification preferences
        val NOTIF_WATER  = booleanPreferencesKey("notif_water")
        val NOTIF_MEAL   = booleanPreferencesKey("notif_meal")
        val NOTIF_WALK   = booleanPreferencesKey("notif_walk")
        val NOTIF_FRUIT  = booleanPreferencesKey("notif_fruit")
        val QUIET_HOUR_START = intPreferencesKey("quiet_hour_start") // 0-23
        val QUIET_HOUR_END   = intPreferencesKey("quiet_hour_end")   // 0-23
        val FEEDBACK_LOG     = stringPreferencesKey("feedback_log")
        // Manual fitness entries
        val MANUAL_STEPS_DATE  = stringPreferencesKey("manual_steps_date")
        val MANUAL_STEPS       = intPreferencesKey("manual_steps")
        val MANUAL_MINUTES     = intPreferencesKey("manual_minutes")
        // App lifecycle tracking for prompts
        val FIRST_INSTALL_MS   = longPreferencesKey("first_install_ms")
        val LAST_PASSWORD_MS   = longPreferencesKey("last_password_ms")
        val LAST_RATING_MS     = longPreferencesKey("last_rating_ms")
        val SUGAR_DETOX_AVOIDED = stringPreferencesKey("sugar_detox_avoided")
    }

    val notifWater: Flow<Boolean> = context.dataStore.data.map { it[Keys.NOTIF_WATER] ?: true }
    val notifMeal:  Flow<Boolean> = context.dataStore.data.map { it[Keys.NOTIF_MEAL]  ?: true }
    val notifWalk:  Flow<Boolean> = context.dataStore.data.map { it[Keys.NOTIF_WALK]  ?: true }
    val notifFruit: Flow<Boolean> = context.dataStore.data.map { it[Keys.NOTIF_FRUIT] ?: true }
    val quietHourStart: Flow<Int> = context.dataStore.data.map { it[Keys.QUIET_HOUR_START] ?: 22 }
    val quietHourEnd:   Flow<Int> = context.dataStore.data.map { it[Keys.QUIET_HOUR_END]   ?: 7  }

    suspend fun setNotifWater(v: Boolean)  { context.dataStore.edit { it[Keys.NOTIF_WATER] = v } }
    suspend fun setNotifMeal(v: Boolean)   { context.dataStore.edit { it[Keys.NOTIF_MEAL]  = v } }
    suspend fun setNotifWalk(v: Boolean)   { context.dataStore.edit { it[Keys.NOTIF_WALK]  = v } }
    suspend fun setNotifFruit(v: Boolean)  { context.dataStore.edit { it[Keys.NOTIF_FRUIT] = v } }
    suspend fun setQuietHours(start: Int, end: Int) {
        context.dataStore.edit { it[Keys.QUIET_HOUR_START] = start; it[Keys.QUIET_HOUR_END] = end }
    }

    val currentUserId: Flow<String?> = context.dataStore.data.map { it[Keys.CURRENT_USER_ID] }
    val isOnboarded: Flow<Boolean> = context.dataStore.data.map { it[Keys.IS_ONBOARDED] ?: false }

    private fun today() = java.time.LocalDate.now().toString()

    val waterMl: Flow<Int> = context.dataStore.data.map { prefs ->
        if (prefs[Keys.WATER_DATE] == today()) prefs[Keys.WATER_ML] ?: 0 else 0
    }

    val waterLog: Flow<List<WaterEntry>> = context.dataStore.data.map { prefs ->
        if (prefs[Keys.WATER_DATE] != today()) return@map emptyList()
        val json = prefs[Keys.WATER_LOG_JSON] ?: return@map emptyList()
        runCatching {
            val arr = JSONArray(json)
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                WaterEntry(o.getLong("time"), o.getInt("ml"))
            }
        }.getOrDefault(emptyList())
    }

    suspend fun addWater(ml: Int) {
        context.dataStore.edit { prefs ->
            val current = if (prefs[Keys.WATER_DATE] == today()) prefs[Keys.WATER_ML] ?: 0 else 0
            prefs[Keys.WATER_ML] = current + ml
            prefs[Keys.WATER_DATE] = today()
        }
    }

    suspend fun addWaterEntry(ml: Int) {
        context.dataStore.edit { prefs ->
            val isToday = prefs[Keys.WATER_DATE] == today()
            val current = if (isToday) prefs[Keys.WATER_ML] ?: 0 else 0
            prefs[Keys.WATER_ML] = current + ml
            prefs[Keys.WATER_DATE] = today()

            val existingJson = if (isToday) prefs[Keys.WATER_LOG_JSON] ?: "[]" else "[]"
            val arr = runCatching { JSONArray(existingJson) }.getOrDefault(JSONArray())
            arr.put(JSONObject().put("time", System.currentTimeMillis()).put("ml", ml))
            prefs[Keys.WATER_LOG_JSON] = arr.toString()
        }
    }

    suspend fun removeWaterEntry(timeMs: Long) {
        context.dataStore.edit { prefs ->
            val json = prefs[Keys.WATER_LOG_JSON] ?: return@edit
            val arr = runCatching { JSONArray(json) }.getOrDefault(JSONArray())
            val newArr = JSONArray()
            var removed = 0
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                if (o.getLong("time") == timeMs) { removed = o.getInt("ml") }
                else newArr.put(o)
            }
            prefs[Keys.WATER_LOG_JSON] = newArr.toString()
            val current = prefs[Keys.WATER_ML] ?: 0
            prefs[Keys.WATER_ML] = (current - removed).coerceAtLeast(0)
        }
    }

    suspend fun setCurrentUserId(id: String) {
        context.dataStore.edit { it[Keys.CURRENT_USER_ID] = id }
    }

    suspend fun setOnboarded(value: Boolean) {
        context.dataStore.edit { it[Keys.IS_ONBOARDED] = value }
    }

    suspend fun saveFeedback(category: String, message: String) {
        context.dataStore.edit { prefs ->
            val existing = prefs[Keys.FEEDBACK_LOG] ?: "[]"
            val arr = runCatching { JSONArray(existing) }.getOrDefault(JSONArray())
            arr.put(JSONObject()
                .put("ts", System.currentTimeMillis())
                .put("category", category)
                .put("message", message))
            prefs[Keys.FEEDBACK_LOG] = arr.toString()
        }
    }

    // Manual fitness steps/minutes (today only)
    val manualStepsToday: Flow<Int> = context.dataStore.data.map { prefs ->
        if (prefs[Keys.MANUAL_STEPS_DATE] == today()) prefs[Keys.MANUAL_STEPS] ?: 0 else 0
    }
    val manualMinutesToday: Flow<Int> = context.dataStore.data.map { prefs ->
        if (prefs[Keys.MANUAL_STEPS_DATE] == today()) prefs[Keys.MANUAL_MINUTES] ?: 0 else 0
    }
    suspend fun addManualSteps(steps: Int, minutes: Int) {
        context.dataStore.edit { prefs ->
            val isToday = prefs[Keys.MANUAL_STEPS_DATE] == today()
            prefs[Keys.MANUAL_STEPS]   = (if (isToday) prefs[Keys.MANUAL_STEPS] ?: 0 else 0) + steps
            prefs[Keys.MANUAL_MINUTES] = (if (isToday) prefs[Keys.MANUAL_MINUTES] ?: 0 else 0) + minutes
            prefs[Keys.MANUAL_STEPS_DATE] = today()
        }
    }

    // App lifecycle timestamps
    val firstInstallMs: Flow<Long> = context.dataStore.data.map { it[Keys.FIRST_INSTALL_MS] ?: 0L }
    val lastPasswordMs: Flow<Long> = context.dataStore.data.map { it[Keys.LAST_PASSWORD_MS] ?: 0L }
    val lastRatingMs:   Flow<Long> = context.dataStore.data.map { it[Keys.LAST_RATING_MS]   ?: 0L }

    suspend fun recordFirstInstall() {
        context.dataStore.edit { prefs ->
            if (prefs[Keys.FIRST_INSTALL_MS] == null || prefs[Keys.FIRST_INSTALL_MS] == 0L)
                prefs[Keys.FIRST_INSTALL_MS] = System.currentTimeMillis()
        }
    }
    suspend fun recordPasswordChanged() {
        context.dataStore.edit { it[Keys.LAST_PASSWORD_MS] = System.currentTimeMillis() }
    }
    suspend fun recordRatingShown() {
        context.dataStore.edit { it[Keys.LAST_RATING_MS] = System.currentTimeMillis() }
    }

    // Sugar detox challenge — set of avoided item names
    val sugarDetoxAvoided: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[Keys.SUGAR_DETOX_AVOIDED]?.split(",")?.filter { it.isNotBlank() }?.toSet() ?: emptySet()
    }
    suspend fun setSugarDetoxAvoided(items: Set<String>) {
        context.dataStore.edit { it[Keys.SUGAR_DETOX_AVOIDED] = items.joinToString(",") }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
