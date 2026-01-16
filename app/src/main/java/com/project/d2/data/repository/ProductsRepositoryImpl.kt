package com.project.d2.data.repository

import com.project.d2.core.ResultsWrapper
import com.project.d2.core.toEntity
import com.project.d2.data.ProductsDao
import com.project.d2.domain.Products
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


class ProductsRepositoryImpl @Inject constructor(
    private val productsDao: ProductsDao
): ProductsRepository {


    override suspend fun addProduct(products: Products) {
        withContext(Dispatchers.IO){
            try {
                val data = productsDao.addProduct(products.toEntity())
                ResultsWrapper.OnSuccess(data)
            } catch (e: Exception){
                ResultsWrapper.OnFailure(e)
            }
        }
    }


}