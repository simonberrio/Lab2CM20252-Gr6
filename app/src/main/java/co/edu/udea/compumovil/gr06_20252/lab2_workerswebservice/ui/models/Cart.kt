package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.models

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)

class Cart : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems = _cartItems.asStateFlow()

    fun addToCart(product: Product) {
        val current = _cartItems.value.toMutableList()
        val existingItem = current.find { it.product.id == product.id }

        if (existingItem != null) {
            existingItem.quantity++
        } else {
            current.add(CartItem(product))
        }

        _cartItems.value = current
    }

    fun removeFromCart(product: Product) {
        val current = _cartItems.value.toMutableList()
        current.removeAll { it.product.id == product.id }
        _cartItems.value = current
    }

    fun getTotalPrice(): Double =
        _cartItems.value.sumOf { it.product.price * it.quantity }
}