package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Section(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : Section("home", "Home", Icons.Filled.Home)
    object Catalog : Section("catalog", "Catalog", Icons.Filled.ColorLens)
    object Cart : Section("cart", "Cart", Icons.Filled.ShoppingCart)
    object Settings : Section("settings", "Settings", Icons.Filled.TextFields)
}

val Sections = listOf(
    Section.Home,
    Section.Catalog,
    Section.Cart,
    Section.Settings
)