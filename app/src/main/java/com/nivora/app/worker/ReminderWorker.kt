package com.nivora.app.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.nivora.app.data.datastore.UserPreferences
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.firstOrNull
import java.util.Calendar
import java.util.concurrent.TimeUnit

@HiltWorker
class ReminderWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted params: WorkerParameters,
    private val prefs: UserPreferences
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val quietStart = prefs.quietHourStart.firstOrNull() ?: 22
        val quietEnd   = prefs.quietHourEnd.firstOrNull()   ?: 7

        // Respect quiet hours
        val inQuiet = if (quietStart > quietEnd) hour >= quietStart || hour < quietEnd
                      else hour in quietStart until quietEnd
        if (inQuiet) return Result.success()

        val mgr = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        ensureChannels(mgr)

        val notifWater = prefs.notifWater.firstOrNull() ?: true
        val notifMeal  = prefs.notifMeal.firstOrNull()  ?: true
        val notifWalk  = prefs.notifWalk.firstOrNull()  ?: true
        val notifFruit = prefs.notifFruit.firstOrNull() ?: true

        // Water reminder: every hour during waking hours (7-21)
        if (notifWater && hour in 7..21) {
            val waterMessages = listOf(
                "yo bestie 💧 hydration check — have u sipped today?",
                "stay hydrated fr fr 🫗 your body will thank u",
                "water o'clock bestie 💦 don't forget ur h2o",
                "girlie pop reminder: DRINK WATER 💧 it's giving healthy",
                "main character energy = staying hydrated 💧 go sip sip"
            )
            mgr.notify(ID_WATER, NotificationCompat.Builder(applicationContext, CH_WELLNESS)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Stay Hydrated 💧")
                .setContentText(waterMessages[hour % waterMessages.size])
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setAutoCancel(true)
                .build())
        }

        // Meal reminder: 8am, 1pm, 7pm
        if (notifMeal && hour in listOf(8, 13, 19)) {
            val meal = when (hour) { 8 -> "breakfast"; 13 -> "lunch"; else -> "dinner" }
            mgr.notify(ID_MEAL, NotificationCompat.Builder(applicationContext, CH_WELLNESS)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Meal Time 🍽️")
                .setContentText("$meal time bestie — log it in JEEVAAROH and stay on track 💪")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .build())
        }

        // Walk reminder: 9am, 5pm
        if (notifWalk && hour in listOf(9, 17)) {
            val walkMessages = listOf(
                "bestie it's walk o'clock 🚶 let's get those steps in",
                "stay fit walk a bit 👟 ur body is literally asking for it",
                "10k steps won't hit themselves bestie 🚶 u got this",
                "slay the day with a walk 👟 ur giving main character energy"
            )
            mgr.notify(ID_WALK, NotificationCompat.Builder(applicationContext, CH_WELLNESS)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Walk Time 🚶")
                .setContentText(walkMessages[hour % walkMessages.size])
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .build())
        }

        // Daily fruit reminder: 10am
        if (notifFruit && hour == 10) {
            mgr.notify(ID_FRUIT, NotificationCompat.Builder(applicationContext, CH_WELLNESS)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Fruit of the Day 🍎")
                .setContentText("Have you eaten your fruit today? Check JEEVAAROH for today's recommendation.")
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setAutoCancel(true)
                .build())
        }

        return Result.success()
    }

    private fun ensureChannels(mgr: NotificationManager) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            mgr.createNotificationChannel(
                NotificationChannel(CH_WELLNESS, "Wellness Reminders",
                    NotificationManager.IMPORTANCE_LOW).apply {
                    description = "Water, meal, walk and fruit reminders"
                }
            )
        }
    }

    companion object {
        private const val CH_WELLNESS = "nivora_wellness"
        private const val ID_WATER = 1001
        private const val ID_MEAL  = 1002
        private const val ID_WALK  = 1003
        private const val ID_FRUIT = 1004
        private const val WORK_TAG = "nivora_reminders"

        fun schedule(context: Context) {
            val req = PeriodicWorkRequestBuilder<ReminderWorker>(1, TimeUnit.HOURS)
                .addTag(WORK_TAG)
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_TAG,
                ExistingPeriodicWorkPolicy.UPDATE,
                req
            )
        }

        fun cancel(context: Context) {
            WorkManager.getInstance(context).cancelAllWorkByTag(WORK_TAG)
        }
    }
}
