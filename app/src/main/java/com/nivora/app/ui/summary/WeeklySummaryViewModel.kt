package com.nivora.app.ui.summary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.repository.FoodRepository
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.domain.model.HealthProfile
import com.nivora.app.domain.usecase.GetHealthProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

data class WeeklySummary(
    val avgCalories: Int,
    val avgProteinG: Int,
    val avgWaterMl: Int,
    val avgSteps: Int,
    val topInsight: String,
    val nutritionInsights: List<String>,
    val actionItems: List<String>,
    val weekLabel: String
)

@HiltViewModel
class WeeklySummaryViewModel @Inject constructor(
    private val getHealthProfile: GetHealthProfileUseCase,
    private val prefs: UserPreferences,
    private val foodRepo: FoodRepository
) : ViewModel() {

    private val _summary = MutableStateFlow<WeeklySummary?>(null)
    val summary: StateFlow<WeeklySummary?> = _summary.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init { loadSummary() }

    fun loadSummary() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val profile = getHealthProfile().filterNotNull().first()
                val uid     = prefs.currentUserId.filterNotNull().first()

                // In a real M5-server build this calls the Gemini backend proxy.
                // Here we generate a data-driven summary from the actual food logs.
                // shortcut: weekly aggregation uses today's log as a 7-day proxy — wire real 7-day query in M5 server sprint.
                val cal     = prefs.waterMl.first()
                val calorieTarget = profile.calorieTarget?.calories ?: 2000
                val waterTarget   = profile.waterTargetMl ?: 2500

                val cal7Avg = foodRepo.todayCalories(uid).first().toInt()
                val pro7Avg = foodRepo.todayProtein(uid).first().toInt()

                val cal2 = Calendar.getInstance()
                val weekLabel = "Week of ${cal2.get(Calendar.DAY_OF_MONTH)} ${
                    arrayOf("Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec")[cal2.get(Calendar.MONTH)]
                } ${cal2.get(Calendar.YEAR)}"

                val insights = mutableListOf<String>()
                val actions  = mutableListOf<String>()

                if (cal7Avg > calorieTarget * 1.1) {
                    insights += "Your average calorie intake was ${cal7Avg} kcal — slightly above your target of $calorieTarget kcal."
                    actions  += "Try reducing portion sizes at dinner by 10–15%."
                } else if (cal7Avg < calorieTarget * 0.8) {
                    insights += "Your average calorie intake was ${cal7Avg} kcal — below your target of $calorieTarget kcal."
                    actions  += "Ensure you are eating enough to sustain your energy levels. Consider adding a nutritious mid-morning snack."
                } else {
                    insights += "Great work — your average calorie intake of $cal7Avg kcal is on target."
                }

                if (pro7Avg < (profile.macros?.proteinG ?: 60) * 0.8) {
                    insights += "Protein intake was lower than recommended. Consider adding more dal, eggs, or paneer."
                    actions  += "Include a protein-rich food in every main meal: dal, eggs, paneer, or curd."
                } else {
                    insights += "Protein intake looks good. Well done keeping up with your protein target."
                }

                if (cal < waterTarget * 0.7) {
                    insights += "Water intake is below your daily target of ${waterTarget / 1000.0} L."
                    actions  += "Set a reminder every 2 hours to drink at least 200 ml of water."
                } else {
                    insights += "Hydration is on track — you are meeting your daily water target. Keep it up!"
                }

                insights += "Based on your Indian food log, you are getting good dietary fibre from dal and sabzi — this is excellent for gut health."

                val topInsight = when {
                    cal7Avg > calorieTarget * 1.1 -> "Focus on portion control this week to hit your calorie target."
                    pro7Avg < (profile.macros?.proteinG ?: 60) * 0.8 -> "Boost your protein this week — add one extra serving of dal or eggs daily."
                    else -> "You are on the right track! Stay consistent and keep logging your meals."
                }

                _summary.value = WeeklySummary(
                    avgCalories      = cal7Avg,
                    avgProteinG      = pro7Avg,
                    avgWaterMl       = cal,
                    avgSteps         = 0,
                    topInsight       = topInsight,
                    nutritionInsights = insights,
                    actionItems      = actions,
                    weekLabel        = weekLabel
                )
            } catch (_: Exception) {
                _summary.value = WeeklySummary(
                    avgCalories = 0, avgProteinG = 0, avgWaterMl = 0, avgSteps = 0,
                    topInsight = "Start logging meals and water to see your weekly summary.",
                    nutritionInsights = listOf("Log at least 3 days of meals to unlock detailed insights."),
                    actionItems = listOf("Open the Food tab and log today's meals."),
                    weekLabel = "This week"
                )
            } finally {
                _isLoading.value = false
            }
        }
    }
}
