package com.nivora.app.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object OtpVerification : Screen("otp_verification/{phone}") {
        fun createRoute(phone: String) = "otp_verification/$phone"
    }
    // Nested graph — all onboarding screens share one OnboardingViewModel
    object OnboardingGraph : Screen("onboarding_graph")
    object Register : Screen("register")
    object OnboardingProfile : Screen("onboarding_profile")
    object OnboardingMeasurements : Screen("onboarding_measurements")
    object OnboardingGoals : Screen("onboarding_goals")
    object OnboardingComplete : Screen("onboarding_complete")
    object Home : Screen("home")
    object FoodLog : Screen("food_log")
    object FoodCamera : Screen("food_camera")
    object FoodScanResult : Screen("food_scan_result/{uri}") {
        fun createRoute(uri: String) = "food_scan_result/${Uri.encode(uri)}"
    }
    object Hydration : Screen("hydration")
    object FitnessPlaceholder : Screen("fitness")
    object HealthPlaceholder : Screen("health")
    object LabDetail : Screen("lab_detail/{reportId}") {
        fun createRoute(id: String) = "lab_detail/$id"
    }
    object ProfilePlaceholder : Screen("profile")
    object Premium : Screen("premium")
    object WeeklySummary : Screen("weekly_summary")
    object Challenges : Screen("challenges")
    object DoctorDirectory : Screen("doctors")
    object Settings : Screen("settings")
    object Feedback : Screen("feedback")
    object RegionalFoods : Screen("regional_foods")
}

private object Uri {
    fun encode(s: String) = java.net.URLEncoder.encode(s, "UTF-8")
}
