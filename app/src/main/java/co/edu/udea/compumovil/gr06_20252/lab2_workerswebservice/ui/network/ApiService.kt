package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.network

import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.models.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}