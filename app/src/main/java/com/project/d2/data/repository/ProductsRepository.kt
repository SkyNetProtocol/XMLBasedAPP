package com.project.d2.data.repository

import com.project.d2.domain.Products

interface ProductsRepository {

    suspend fun addProduct (products: Products)


}