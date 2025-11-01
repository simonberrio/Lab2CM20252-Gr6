package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.models.Cart
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.CartScreen
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.CatalogScreen
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.HomeScreen
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens.SettingsScreen

@Composable
fun MaterialCatalogNavHost(
    navController: NavHostController,
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var cart by remember { mutableStateOf(Cart()) }

    NavHost(
        navController = navController,
        startDestination = Section.Home.route,
        modifier = modifier
    ) {
        composable(Section.Home.route) {
            HomeScreen()
        }
        composable(Section.Catalog.route) {
            CatalogScreen(cart = cart)
        }
        composable(Section.Cart.route) { CartScreen(cart = cart) }
        composable(Section.Settings.route) {
            SettingsScreen(
                selectedLanguage = selectedLanguage,
                onLanguageChange = onLanguageChange
            )
        }
    }
}