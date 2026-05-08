package com.josephnyongesa.joesfirebasemvvm.ui.theme.screens.products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.josephnyongesa.joesfirebasemvvm.data.ProductViewModel
import com.josephnyongesa.joesfirebasemvvm.models.Products
import com.josephnyongesa.joesfirebasemvvm.navigation.ROUTE_ADD_PRODUCT

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewProductsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val productRepository = ProductViewModel(navController, context)
    val emptyProductState = remember { mutableStateListOf<Products>() }
    val products = productRepository.viewProducts(emptyProductState)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "All Products", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1A73E8))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(ROUTE_ADD_PRODUCT) },
                containerColor = Color(0xFF1A73E8),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Product")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (products.isEmpty()) {
                Text(
                    text = "No products found",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 50.dp)
                )
            } else {
                LazyColumn {
                    items(products) { product ->
                        ProductItem(
                            product = product,
                            onDelete = { productRepository.deleteProduct(product.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductItem(product: Products, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = product.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "Quantity: ${product.quantity}", fontSize = 16.sp)
                Text(text = "Price: Ksh ${product.price}", fontSize = 16.sp, color = Color(0xFF1A73E8))
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
            }
        }
    }
}

@Preview
@Composable
private fun ViewPrev() {
    ViewProductsScreen(rememberNavController())
}