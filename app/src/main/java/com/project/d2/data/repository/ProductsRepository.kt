package com.project.d2.data.repository

import com.project.d2.domain.Products
import kotlinx.coroutines.flow.Flow

interface ProductsRepository {

    suspend fun addProduct (products: Products)

    fun getAllProducts(): Flow<List<Products>>

    suspend fun updateProduct(products: Products)

    suspend fun deleteProduct(products: Products)

}