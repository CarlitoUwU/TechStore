package com.techstore.catalog.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.techstore.catalog.data.model.Category
import com.techstore.catalog.data.repository.CategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class CategoryViewModel(
    private val repository: CategoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CategoryUiState>(CategoryUiState.Loading)
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    init {
        loadCategories()
    }

    fun loadCategories() {
        _uiState.value = CategoryUiState.Loading
        val list = repository.getAll()
        _uiState.value = if (list.isEmpty()) {
            CategoryUiState.Success(emptyList())
        } else {
            CategoryUiState.Success(list)
        }
    }

    fun createCategory(nombre: String, descripcion: String, icono: String): Boolean {
        if (nombre.isBlank()) {
            _snackbarMessage.value = "El nombre no puede estar vacío."
            return false
        }
        val newCategory = Category(
            id = "cat_${UUID.randomUUID()}",
            nombre = nombre.trim(),
            descripcion = descripcion.trim(),
            icono = icono.trim().ifBlank { "category" }
        )
        val success = repository.create(newCategory)
        if (success) {
            _snackbarMessage.value = "Categoría '${newCategory.nombre}' creada."
            loadCategories()
        } else {
            _snackbarMessage.value = "Error al crear la categoría."
        }
        return success
    }

    fun updateCategory(id: String, nombre: String, descripcion: String, icono: String): Boolean {
        if (nombre.isBlank()) {
            _snackbarMessage.value = "El nombre no puede estar vacío."
            return false
        }
        val updated = Category(
            id = id,
            nombre = nombre.trim(),
            descripcion = descripcion.trim(),
            icono = icono.trim().ifBlank { "category" }
        )
        val success = repository.update(updated)
        if (success) {
            _snackbarMessage.value = "Categoría actualizada."
            loadCategories()
        } else {
            _snackbarMessage.value = "Error al actualizar la categoría."
        }
        return success
    }

    fun deleteCategory(id: String): Boolean {
        val result = repository.delete(id)
        return result.fold(
            onSuccess = {
                _snackbarMessage.value = "Categoría eliminada."
                loadCategories()
                true
            },
            onFailure = { e ->
                _snackbarMessage.value = e.message ?: "Error al eliminar."
                false
            }
        )
    }

    fun getCategoryById(id: String): Category? = repository.getById(id)

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }
}

class CategoryViewModelFactory(
    private val repository: CategoryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CategoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CategoryViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}
