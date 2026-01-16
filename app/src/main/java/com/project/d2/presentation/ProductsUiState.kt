package com.project.d2.presentation

import com.project.d2.domain.Products

sealed interface ProductsUiState {
    data class Success(val data : List<Products>): ProductsUiState
    data class Error(val errorMessage: String?): ProductsUiState
    data object Loading: ProductsUiState
}