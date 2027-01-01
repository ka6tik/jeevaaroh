package com.nivora.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.google.android.play.core.review.ReviewManagerFactory
import com.nivora.app.data.datastore.UserPreferences
import com.nivora.app.navigation.NivoraNavGraph
import com.nivora.app.ui.theme.NivoraTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Record first install timestamp once
        lifecycleScope.launch { userPreferences.recordFirstInstall() }

        // Check if we should show in-app rating (90-day cadence)
        lifecycleScope.launch { maybeRequestReview() }

        setContent {
            NivoraTheme {
                NivoraNavGraph()
            }
        }
    }

    private suspend fun maybeRequestReview() {
        val now          = System.currentTimeMillis()
        val ninetyDaysMs = 90L * 24 * 60 * 60 * 1000
        val installMs    = userPreferences.firstInstallMs.first()
        val lastRatingMs = userPreferences.lastRatingMs.first()

        val installAge  = if (installMs == 0L) 0L else now - installMs
        val ratingAge   = if (lastRatingMs == 0L) Long.MAX_VALUE else now - lastRatingMs

        if (installAge > ninetyDaysMs && ratingAge > ninetyDaysMs) {
            val manager = ReviewManagerFactory.create(this)
            manager.requestReviewFlow().addOnCompleteListener { req ->
                if (req.isSuccessful) {
                    manager.launchReviewFlow(this, req.result).addOnCompleteListener {
                        lifecycleScope.launch { userPreferences.recordRatingShown() }
                    }
                }
            }
        }
    }
}
