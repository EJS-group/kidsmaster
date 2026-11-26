package com.kids.kidap

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import android.app.Activity

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current
    
    val startDestination = if (Prefs.isOnboardingCompleted(context)) "home" else "onboarding_how_to_play"

    NavHost(navController = navController, startDestination = startDestination) {
        composable("onboarding_how_to_play") {
            HowToPlayScreen(
                onGotIt = { navController.navigate("onboarding_preview") }
            )
        }
        composable("onboarding_preview") {
            OnboardingPreviewScreen(
                onFinish = {
                    Prefs.setOnboardingCompleted(context, true)
                    navController.navigate("home") {
                        popUpTo("onboarding_how_to_play") { inclusive = true }
                    }
                }
            )
        }
        composable("home") {
            HomeScreen(
                onCategoryClick = { category ->
                    val activity = context.findActivity()
                    AdManager.showInterstitialAd(activity) {
                        navController.navigate("detail/${android.net.Uri.encode(category.title)}")
                    }
                }
            )
        }
        composable(
            route = "detail/{categoryTitle}",
            arguments = listOf(navArgument("categoryTitle") { type = NavType.StringType })
        ) { backStackEntry ->
            val rawTitle = backStackEntry.arguments?.getString("categoryTitle")
            val title = rawTitle?.let { android.net.Uri.decode(it) }
            val category = GameData.categories.find { it.title == title }
            if (category != null) {
                GameDetailScreen(
                    category = category,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}