package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.models

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String
)