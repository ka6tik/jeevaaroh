package com.nivora.app.ui.settings

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.db.FoodLogDao
import com.nivora.app.data.db.MeasurementDao
import com.nivora.app.data.db.UserDao
import com.nivora.app.worker.ReminderWorker
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class NotifState(
    val water: Boolean  = true,
    val meal: Boolean   = true,
    val walk: Boolean   = true,
    val fruit: Boolean  = true,
    val quietStart: Int = 22,
    val quietEnd: Int   = 7
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefs: UserPreferences,
    private val userDao: UserDao,
    private val foodLogDao: FoodLogDao,
    private val measurementDao: MeasurementDao,
    @ApplicationContext private val context: Context
) : ViewModel() {

    val notifState: StateFlow<NotifState> = combine(
        combine(prefs.notifWater, prefs.notifMeal) { w, m -> w to m },
        combine(prefs.notifWalk, prefs.notifFruit) { w, f -> w to f },
        combine(prefs.quietHourStart, prefs.quietHourEnd) { s, e -> s to e }
    ) { (water, meal), (walk, fruit), (qStart, qEnd) ->
        NotifState(water, meal, walk, fruit, qStart, qEnd)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NotifState())

    fun setNotifWater(v: Boolean)  { viewModelScope.launch { prefs.setNotifWater(v); reschedule() } }
    fun setNotifMeal(v: Boolean)   { viewModelScope.launch { prefs.setNotifMeal(v);  reschedule() } }
    fun setNotifWalk(v: Boolean)   { viewModelScope.launch { prefs.setNotifWalk(v);  reschedule() } }
    fun setNotifFruit(v: Boolean)  { viewModelScope.launch { prefs.setNotifFruit(v); reschedule() } }

    fun setQuietHours(start: Int, end: Int) {
        viewModelScope.launch { prefs.setQuietHours(start, end) }
    }

    private fun reschedule() { ReminderWorker.schedule(context) }

    fun exportData() {
        viewModelScope.launch {
            val uid = prefs.currentUserId.firstOrNull() ?: return@launch
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())

            val foodLogs = foodLogDao.getAllForUser(uid)
            val measurements = measurementDao.getAllForUser(uid)

            val cacheDir = File(context.cacheDir, "export").also { it.mkdirs() }
            val foodFile = File(cacheDir, "food_logs.csv")
            foodFile.bufferedWriter().use { w ->
                w.write("Date,Meal,Food,Servings,Calories,Protein(g),Carbs(g),Fat(g),Fibre(g)\n")
                foodLogs.forEach {
                    w.write("${sdf.format(Date(it.loggedAt))},${it.mealType},${it.foodName}," +
                        "${it.servings},${it.caloriesKcal},${it.proteinG},${it.carbsG},${it.fatG},${it.fibreG}\n")
                }
            }

            val measureFile = File(cacheDir, "measurements.csv")
            measureFile.bufferedWriter().use { w ->
                w.write("Date,Weight(kg),Waist(cm),Hip(cm)\n")
                measurements.forEach {
                    w.write("${sdf.format(Date(it.measuredAt))},${it.weightKg},${it.waistCm ?: ""},${it.hipCm ?: ""}\n")
                }
            }

            // Share both files
            val uris = listOf(foodFile, measureFile).map { file ->
                FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
            }
            val intent = Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                type = "text/csv"
                putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(uris))
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(Intent.createChooser(intent, "Export JEEVAAROH Data")
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }

    fun changePassword(newPassword: String) {
        viewModelScope.launch { prefs.recordPasswordChanged() }
    }

    fun deleteAccount(onDone: () -> Unit) {
        viewModelScope.launch {
            val id = prefs.currentUserId.firstOrNull()
            if (id != null) userDao.deleteById(id)
            prefs.clear()
            ReminderWorker.cancel(context)
            onDone()
        }
    }
}
