package com.nivora.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nivora.app.ui.auth.AuthViewModel
import com.nivora.app.ui.auth.screens.LoginScreen
import com.nivora.app.ui.auth.screens.OtpVerificationScreen
import com.nivora.app.ui.fitness.FitnessScreen
import com.nivora.app.ui.fitness.FitnessViewModel
import com.nivora.app.ui.food.CameraScreen
import com.nivora.app.ui.food.FoodScanResultScreen
import com.nivora.app.ui.food.FoodScanViewModel
import com.nivora.app.ui.food.FoodScreen
import com.nivora.app.ui.food.FoodViewModel
import com.nivora.app.ui.health.LabDetailScreen
import com.nivora.app.ui.health.LabReportScreen
import com.nivora.app.ui.health.LabReportViewModel
import com.nivora.app.ui.home.HomeScreen
import com.nivora.app.ui.home.HomeViewModel
import com.nivora.app.ui.hydration.HydrationScreen
import com.nivora.app.ui.hydration.HydrationViewModel
import com.nivora.app.ui.onboarding.OnboardingViewModel
import com.nivora.app.ui.onboarding.screens.GoalsScreen
import com.nivora.app.ui.onboarding.screens.MeasurementsScreen
import com.nivora.app.ui.onboarding.screens.OnboardingCompleteScreen
import com.nivora.app.ui.onboarding.screens.ProfileSetupScreen
import com.nivora.app.ui.onboarding.screens.RegistrationScreen
import com.nivora.app.ui.onboarding.screens.WelcomeScreen
import com.nivora.app.ui.challenges.ChallengesScreen
import com.nivora.app.ui.challenges.ChallengesViewModel
import com.nivora.app.ui.doctors.DoctorDirectoryScreen
import com.nivora.app.ui.doctors.DoctorViewModel
import com.nivora.app.ui.placeholder.PlaceholderScreen
import com.nivora.app.ui.premium.PremiumScreen
import com.nivora.app.ui.profile.ProfileScreen
import com.nivora.app.ui.profile.ProfileViewModel
import com.nivora.app.ui.settings.SettingsScreen
import com.nivora.app.ui.settings.SettingsViewModel
import com.nivora.app.ui.feedback.FeedbackScreen
import com.nivora.app.ui.feedback.FeedbackViewModel
import com.nivora.app.ui.regionalfoods.RegionalFoodsScreen
import com.nivora.app.ui.summary.WeeklySummaryScreen
import com.nivora.app.ui.summary.WeeklySummaryViewModel
import java.net.URLDecoder

@Composable
fun NivoraNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val onboardingViewModel: OnboardingViewModel = hiltViewModel()
    val isOnboarded by onboardingViewModel.isOnboarded.collectAsState(initial = null)

    val startDestination = when (isOnboarded) {
        true -> Screen.Home.route
        else -> Screen.Welcome.route
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStarted = { navController.navigate(Screen.OnboardingGraph.route) },
                onAlreadyHaveAccount = { navController.navigate(Screen.Login.route) }
            )
        }
        composable(Screen.Login.route) {
            val vm: AuthViewModel = hiltViewModel()
            LoginScreen(
                viewModel = vm,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onSignInWithMobile = { navController.navigate(Screen.OtpVerification.createRoute("")) },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) }
            )
        }
        composable(
            route = Screen.OtpVerification.route,
            arguments = listOf(navArgument("phone") { type = NavType.StringType })
        ) { backStack ->
            val vm: AuthViewModel = hiltViewModel()
            OtpVerificationScreen(
                phone = backStack.arguments?.getString("phone") ?: "",
                viewModel = vm,
                onVerified = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        // Nested graph: all screens share the same OnboardingViewModel instance
        navigation(
            route = Screen.OnboardingGraph.route,
            startDestination = Screen.Register.route
        ) {
        composable(Screen.Register.route) {
            // Each screen below reaches back to the graph entry to get the shared VM
            val vm: OnboardingViewModel = hiltViewModel(
                navController.getBackStackEntry(Screen.OnboardingGraph.route)
            )
            RegistrationScreen(
                viewModel = vm,
                onNext = { navController.navigate(Screen.OnboardingProfile.route) },
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }
        composable(Screen.OnboardingProfile.route) {
            val vm: OnboardingViewModel = hiltViewModel(
                navController.getBackStackEntry(Screen.OnboardingGraph.route)
            )
            ProfileSetupScreen(
                viewModel = vm,
                onNext = { navController.navigate(Screen.OnboardingMeasurements.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.OnboardingMeasurements.route) {
            val vm: OnboardingViewModel = hiltViewModel(
                navController.getBackStackEntry(Screen.OnboardingGraph.route)
            )
            MeasurementsScreen(
                viewModel = vm,
                onNext = { navController.navigate(Screen.OnboardingGoals.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.OnboardingGoals.route) {
            val vm: OnboardingViewModel = hiltViewModel(
                navController.getBackStackEntry(Screen.OnboardingGraph.route)
            )
            GoalsScreen(
                viewModel = vm,
                onNext = { navController.navigate(Screen.OnboardingComplete.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.OnboardingComplete.route) {
            val vm: OnboardingViewModel = hiltViewModel(
                navController.getBackStackEntry(Screen.OnboardingGraph.route)
            )
            OnboardingCompleteScreen(
                viewModel = vm,
                onStartJourney = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        } // end navigation(OnboardingGraph)
        composable(Screen.Home.route) {
            val vm: HomeViewModel = hiltViewModel()
            HomeScreen(viewModel = vm, navController = navController)
        }
        composable(Screen.FoodLog.route) {
            val vm: FoodViewModel = hiltViewModel()
            FoodScreen(viewModel = vm, onOpenCamera = {
                navController.navigate(Screen.FoodCamera.route)
            })
        }
        composable(Screen.FoodCamera.route) {
            CameraScreen(
                onPhotoTaken = { uri ->
                    navController.navigate(Screen.FoodScanResult.createRoute(uri)) {
                        popUpTo(Screen.FoodCamera.route) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.FoodScanResult.route,
            arguments = listOf(navArgument("uri") { type = NavType.StringType })
        ) { backStack ->
            val rawUri = backStack.arguments?.getString("uri") ?: ""
            val decodedUri = URLDecoder.decode(rawUri, "UTF-8")
            val scanVm: FoodScanViewModel = hiltViewModel()
            val foodVm: FoodViewModel = hiltViewModel()
            FoodScanResultScreen(
                imageUriString = decodedUri,
                scanViewModel = scanVm,
                foodViewModel = foodVm,
                onRetake = {
                    navController.navigate(Screen.FoodCamera.route) {
                        popUpTo(Screen.FoodLog.route)
                    }
                },
                onDone = { navController.navigate(Screen.FoodLog.route) {
                    popUpTo(Screen.FoodLog.route) { inclusive = true }
                }}
            )
        }
        composable(Screen.Hydration.route) {
            val vm: HydrationViewModel = hiltViewModel()
            HydrationScreen(viewModel = vm)
        }
        composable(Screen.FitnessPlaceholder.route) {
            val vm: FitnessViewModel = hiltViewModel()
            FitnessScreen(viewModel = vm)
        }
        composable(Screen.HealthPlaceholder.route) {
            val vm: LabReportViewModel = hiltViewModel()
            LabReportScreen(viewModel = vm, navController = navController)
        }
        composable(
            route     = Screen.LabDetail.route,
            arguments = listOf(navArgument("reportId") { type = NavType.StringType })
        ) { backStack ->
            val reportId = backStack.arguments?.getString("reportId") ?: ""
            val vm: LabReportViewModel = hiltViewModel()
            LabDetailScreen(
                reportId  = reportId,
                viewModel = vm,
                onBack    = { navController.popBackStack() }
            )
        }
        composable(Screen.ProfilePlaceholder.route) {
            val vm: ProfileViewModel = hiltViewModel()
            ProfileScreen(viewModel = vm, navController = navController)
        }
        composable(Screen.Premium.route) {
            PremiumScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.WeeklySummary.route) {
            val vm: WeeklySummaryViewModel = hiltViewModel()
            WeeklySummaryScreen(
                viewModel = vm,
                onBack    = { navController.popBackStack() },
                onUpgrade = { navController.navigate(Screen.Premium.route) }
            )
        }
        composable(Screen.Challenges.route) {
            val vm: ChallengesViewModel = hiltViewModel()
            ChallengesScreen(viewModel = vm, onBack = { navController.popBackStack() })
        }
        composable(Screen.DoctorDirectory.route) {
            val vm: DoctorViewModel = hiltViewModel()
            DoctorDirectoryScreen(viewModel = vm, onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            val vm: SettingsViewModel = hiltViewModel()
            SettingsScreen(navController = navController, viewModel = vm)
        }
        composable(Screen.Feedback.route) {
            val vm: FeedbackViewModel = hiltViewModel()
            FeedbackScreen(navController = navController, viewModel = vm)
        }
        composable(Screen.RegionalFoods.route) {
            RegionalFoodsScreen(navController = navController)
        }
    }
}
