package com.project.d2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addProduct(productsEntity: ProductsEntity)


    @Query("SELECT * FROM products_table")
    fun getAllProducts() : Flow<List<ProductsEntity>>


    @Update
    suspend fun updateProduct(productsEntity: ProductsEntity)

    @Delete
    suspend fun deleteProduct(productsEntity: ProductsEntity)

}