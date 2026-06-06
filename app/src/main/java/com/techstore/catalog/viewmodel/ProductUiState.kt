package com.techstore.catalog.viewmodel

import com.techstore.catalog.data.model.Product

sealed class ProductUiState {
    object Loading : ProductUiState()
    data class Success(val products: List<Product>) : ProductUiState()
    data class Error(val mensaje: String) : ProductUiState()
}
