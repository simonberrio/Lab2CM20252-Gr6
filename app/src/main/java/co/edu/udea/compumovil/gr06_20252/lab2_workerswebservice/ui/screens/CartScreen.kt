package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.R
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.models.Cart

@Composable
fun CartScreen(cart: Cart = viewModel()) {
    val cartItems by cart.cartItems.collectAsState()
    if (cartItems.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.cart_empty))
        }
    } else {
        Column(modifier = Modifier.padding(16.dp)) {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { item ->
                    Text("${item.product.title} x${item.quantity} — $${item.product.price * item.quantity}")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Total: $${cart.getTotalPrice()}",
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}