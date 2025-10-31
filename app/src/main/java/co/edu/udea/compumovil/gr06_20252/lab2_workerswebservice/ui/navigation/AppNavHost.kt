package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.FeatureOneScreen
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.FeatureTwoScreen
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.HomeScreen

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Inicio")
    object FeatureOne : Screen("feature_one", "Funcionalidad 1")
    object FeatureTwo : Screen("feature_two", "Funcionalidad 2")
}

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.FeatureOne.route) {
            FeatureOneScreen(navController)
        }
        composable(Screen.FeatureTwo.route) {
            FeatureTwoScreen(navController)
        }
    }
}