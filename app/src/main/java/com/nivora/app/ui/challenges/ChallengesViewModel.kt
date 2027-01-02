package com.nivora.app.ui.challenges

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.data.db.ChallengeDao
import com.nivora.app.data.db.entities.BadgeEntity
import com.nivora.app.data.db.entities.ChallengeEntity
import com.nivora.app.data.repository.FoodRepository
import com.nivora.app.domain.usecase.GetHealthProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChallengesViewModel @Inject constructor(
    private val dao: ChallengeDao,
    private val prefs: UserPreferences,
    private val foodRepository: FoodRepository,
    private val getHealthProfile: GetHealthProfileUseCase
) : ViewModel() {

    val activeChallenges = dao.activeChallenges()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedChallenges = dao.completedChallenges()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val badges = dao.allBadges()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Sugar detox avoided items (persisted as comma-separated string in DataStore)
    val sugarDetoxAvoided: StateFlow<Set<String>> = prefs.sugarDetoxAvoided
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    init {
        seedDefaultChallenges()
        observeAutoProgress()
    }

    private fun seedDefaultChallenges() {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val defaults = listOf(
                ChallengeEntity(
                    id = "ch_hydration_7", title = "7-Day Hydration",
                    description = "Drink 2.5 L of water daily for 7 consecutive days.",
                    type = "HYDRATION", targetValue = 2500.0, unit = "ml/day",
                    durationDays = 7, startedAtMs = now, completedAtMs = null,
                    currentProgress = 0.0, isActive = true, badgeId = "badge_hydro"
                ),
                ChallengeEntity(
                    id = "ch_steps_10k", title = "10K Steps Daily",
                    description = "Walk at least 10,000 steps every day for 5 days.",
                    type = "STEPS", targetValue = 10000.0, unit = "steps/day",
                    durationDays = 5, startedAtMs = now, completedAtMs = null,
                    currentProgress = 0.0, isActive = true, badgeId = "badge_steps"
                ),
                ChallengeEntity(
                    id = "ch_protein_week", title = "Protein Power Week",
                    description = "Hit your daily protein target for 7 days straight.",
                    type = "CALORIES", targetValue = 7.0, unit = "days",
                    durationDays = 7, startedAtMs = now, completedAtMs = null,
                    currentProgress = 0.0, isActive = true, badgeId = "badge_protein"
                ),
                ChallengeEntity(
                    id = "ch_no_sugar_3", title = "3-Day Sugar Detox",
                    description = "Avoid sugar, salt, maida, and packaged items for 3 days.",
                    type = "STREAK", targetValue = 3.0, unit = "days",
                    durationDays = 3, startedAtMs = now, completedAtMs = null,
                    currentProgress = 0.0, isActive = true, badgeId = null
                ),
                ChallengeEntity(
                    id = "ch_log_streak_14", title = "14-Day Logging Streak",
                    description = "Log at least one meal every day for 14 consecutive days.",
                    type = "STREAK", targetValue = 14.0, unit = "days",
                    durationDays = 14, startedAtMs = now, completedAtMs = null,
                    currentProgress = 0.0, isActive = true, badgeId = "badge_streak"
                )
            )
            dao.insertAll(defaults)
            // insertAll uses OnConflictStrategy.IGNORE so existing rows with real progress are kept
        }
    }

    // Auto-sync HYDRATION, STEPS, and CALORIES(protein) challenges with today's actual data
    private fun observeAutoProgress() {
        combine(prefs.waterMl, prefs.manualStepsToday) { water, steps ->
            water to steps
        }.onEach { (waterMl, steps) ->
            activeChallenges.value.forEach { c ->
                when (c.type) {
                    "HYDRATION" -> if (waterMl.toDouble() != c.currentProgress)
                        updateProgress(c, waterMl.toDouble())
                    "STEPS" -> if (steps.toDouble() != c.currentProgress)
                        updateProgress(c, steps.toDouble())
                }
            }
        }.launchIn(viewModelScope)

        // Protein Power: sync today's protein intake with the user's daily protein target
        combine(prefs.currentUserId, getHealthProfile()) { uid, profile -> uid to profile }
            .flatMapLatest { (uid, profile) ->
                if (uid == null || profile == null)
                    return@flatMapLatest flowOf(Triple<String?, Float, Int>(null, 0f, 0))
                foodRepository.todayProtein(uid).map { protein ->
                    Triple<String?, Float, Int>(uid, protein, profile.macros.proteinG)
                }
            }
            .onEach { (uid, todayProtein, proteinTarget) ->
                if (uid == null || proteinTarget <= 0) return@onEach
                activeChallenges.value
                    .filter { it.type == "CALORIES" && it.isActive }
                    .forEach { c ->
                        // Keep targetValue = proteinTarget (grams) so progress bar reflects daily gram target
                        val withTarget = if (c.targetValue != proteinTarget.toDouble() || c.unit != "g")
                            c.copy(targetValue = proteinTarget.toDouble(), unit = "g").also { dao.update(it) }
                        else c
                        if (todayProtein.toDouble() != withTarget.currentProgress)
                            updateProgress(withTarget, todayProtein.toDouble())
                    }
            }.launchIn(viewModelScope)
    }

    fun completeChallenge(challenge: ChallengeEntity) {
        viewModelScope.launch {
            dao.update(challenge.copy(
                isActive      = false,
                completedAtMs = System.currentTimeMillis(),
                currentProgress = challenge.targetValue
            ))
            challenge.badgeId?.let { badgeId ->
                val (emoji, name, desc, cat) = when (badgeId) {
                    "badge_hydro"    -> listOf("💧", "Hydration Hero",   "Drank 2.5 L daily for 7 days", "HYDRATION")
                    "badge_steps"    -> listOf("👟", "Step Master",      "Walked 10K steps for 5 days",  "FITNESS")
                    "badge_protein"  -> listOf("💪", "Protein Champion", "Hit protein target for a week","NUTRITION")
                    "badge_streak"   -> listOf("🔥", "Streak Warrior",   "Logged meals for 14 days",     "STREAK")
                    else             -> listOf("⭐", "Achiever",          "Completed a challenge",        "HEALTH")
                }
                dao.insertBadge(BadgeEntity(
                    id          = badgeId,
                    name        = name,
                    description = desc,
                    iconEmoji   = emoji,
                    earnedAtMs  = System.currentTimeMillis(),
                    category    = cat
                ))
            }
        }
    }

    fun updateProgress(challenge: ChallengeEntity, progress: Double) {
        viewModelScope.launch {
            dao.update(challenge.copy(currentProgress = progress))
            if (progress >= challenge.targetValue) completeChallenge(challenge)
        }
    }

    fun toggleSugarDetoxItem(item: String) {
        viewModelScope.launch {
            val current = prefs.sugarDetoxAvoided.stateIn(viewModelScope, SharingStarted.Eagerly, emptySet()).value
            val updated = if (item in current) current - item else current + item
            prefs.setSugarDetoxAvoided(updated)
        }
    }
}
