package com.project.d2.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.project.d2.data.repository.ProductsRepository
import com.project.d2.domain.Products
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val repository: ProductsRepository
): ViewModel() {





    fun addProduct(products: Products){
        viewModelScope.launch {
            repository.addProduct(products)
        }
    }








}