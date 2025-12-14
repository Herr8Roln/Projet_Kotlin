package com.aziz.smartshop.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.aziz.smartshop.data.Product
import com.aziz.smartshop.repository.ProductRepository
import kotlinx.coroutines.launch

@Composable
fun ProductCrudScreen(navController: NavController) {
    val repository = remember { ProductRepository() }
    val coroutineScope = rememberCoroutineScope()

    var products by remember { mutableStateOf(listOf<Product>()) }
    var showDialog by remember { mutableStateOf(false) }
    var editingProduct by remember { mutableStateOf<Product?>(null) }

    // Fetch products from Firestore on launch
    LaunchedEffect(Unit) {
        products = try {
            repository.getProducts()
        } catch (e: Exception) {
            emptyList()
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Product List",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(products) { product ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = product.name, style = MaterialTheme.typography.titleMedium)
                            Text(text = "Price: \$${product.price}")
                            Text(text = "Quantity: ${product.quantity}")
                        }
                        Row {
                            Button(onClick = {
                                editingProduct = product
                                showDialog = true
                            }) {
                                Text("Edit")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = {
                                coroutineScope.launch {
                                    repository.deleteProduct(product.id)
                                    products = repository.getProducts()
                                }
                            }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            editingProduct = null
            showDialog = true
        }) {
            Text("Add Product")
        }
    }

    // Dialog for Add/Edit
    if (showDialog) {
        var name by remember { mutableStateOf(editingProduct?.name ?: "") }
        var price by remember { mutableStateOf(editingProduct?.price ?: "") }
        var quantity by remember { mutableStateOf(editingProduct?.quantity ?: "") }

        AlertDialog(
            onDismissRequest = {
                showDialog = false
                editingProduct = null
            },
            title = {
                Text(if (editingProduct == null) "Add Product" else "Edit Product")
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Product Name") }
                    )
                    OutlinedTextField(
                        value = price,
                        onValueChange = { price = it },
                        label = { Text("Price") }
                    )
                    OutlinedTextField(
                        value = quantity,
                        onValueChange = { quantity = it },
                        label = { Text("Quantity") }
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    coroutineScope.launch {
                        val product = Product(
                            id = editingProduct?.id ?: "",
                            name = name,
                            price = price,
                            quantity = quantity
                        )
                        if (editingProduct == null) {
                            repository.addProduct(product)
                        } else {
                            repository.updateProduct(product)
                        }
                        products = repository.getProducts()
                        showDialog = false
                        editingProduct = null
                    }
                }) {
                    Text(if (editingProduct == null) "Add" else "Update")
                }
            },
            dismissButton = {
                Button(onClick = {
                    showDialog = false
                    editingProduct = null
                }) {
                    Text("Cancel")
                }
            }
        )
    }
}
