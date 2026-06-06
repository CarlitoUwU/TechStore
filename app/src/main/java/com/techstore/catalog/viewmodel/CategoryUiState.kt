package com.techstore.catalog.viewmodel

import com.techstore.catalog.data.model.Category

sealed class CategoryUiState {
    object Loading : CategoryUiState()
    data class Success(val categories: List<Category>) : CategoryUiState()
    data class Error(val mensaje: String) : CategoryUiState()
}
