package com.aziz.smartshop.repository

import com.aziz.smartshop.data.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ProductRepository {

    private val db = FirebaseFirestore.getInstance()
    private val productsRef = db.collection("products")

    suspend fun getProducts(): List<Product> {
        val snapshot = productsRef.get().await()
        return snapshot.documents.mapNotNull { doc ->
            doc.toObject(Product::class.java)?.copy(id = doc.id)
        }
    }

    suspend fun addProduct(product: Product) {
        productsRef.add(product).await()
    }

    suspend fun updateProduct(product: Product) {
        productsRef.document(product.id).set(product).await()
    }

    suspend fun deleteProduct(id: String) {
        productsRef.document(id).delete().await()
    }
}
