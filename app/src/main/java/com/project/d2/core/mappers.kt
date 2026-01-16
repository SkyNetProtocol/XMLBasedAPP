package com.project.d2.core

import com.project.d2.data.ProductsEntity
import com.project.d2.domain.Products

fun ProductsEntity.toDomain() = Products(
    id = id,
    productName = productName,
    productDescription = productDescription
)


fun Products.toEntity() = ProductsEntity(
    id = id,
    productName = productName,
    productDescription = productDescription
)