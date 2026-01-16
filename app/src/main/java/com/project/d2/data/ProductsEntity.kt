package com.project.d2.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "products_table")
data class ProductsEntity(
    @PrimaryKey (autoGenerate = true) val id: Int = 0,
    @ColumnInfo (name = "product_name") val productName: String,
    @ColumnInfo (name = "product_description") val productDescription: String
)
