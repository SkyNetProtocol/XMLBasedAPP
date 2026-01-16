package com.project.d2.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.room.BuiltInTypeConverters
import com.project.d2.data.repository.ProductsRepository
import com.project.d2.domain.Products
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val repository: ProductsRepository
): ViewModel() {

    val state : StateFlow<ProductsUiState> = repository.getAllProducts()
        .map {
            ProductsUiState.Success(it)
        }
        .catch {
            ProductsUiState.Error(it.message ?: "Unknown Error")
        }
        .stateIn(
            scope = viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            ProductsUiState.Loading
        )

    fun addProduct(products: Products){
        viewModelScope.launch {
            repository.addProduct(products)
        }
    }


    fun deleteProduct(products: Products){
        viewModelScope.launch {
            repository.deleteProduct(products)
        }
    }


    fun updateProduct(products: Products){
        viewModelScope.launch {
            repository.updateProduct(products)
        }
    }

}