package com.techstore.catalog.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.techstore.catalog.data.model.Product
import com.techstore.catalog.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategoryId = MutableStateFlow<String?>(null)
    val selectedCategoryId: StateFlow<String?> = _selectedCategoryId.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        _uiState.value = ProductUiState.Loading
        applyFilters()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun onCategoryFilterChange(categoryId: String?) {
        _selectedCategoryId.value = categoryId
        applyFilters()
    }

    private fun applyFilters() {
        val results = repository.search(
            query = _searchQuery.value,
            categoryId = _selectedCategoryId.value
        )
        _uiState.value = ProductUiState.Success(results)
    }

    fun createProduct(
        nombre: String,
        precio: String,
        descripcion: String,
        imagenUrl: String,
        categoriaId: String
    ): Boolean {
        val precioDouble = precio.toDoubleOrNull()
        when {
            nombre.isBlank() -> {
                _snackbarMessage.value = "El nombre no puede estar vacío."
                return false
            }
            precioDouble == null || precioDouble <= 0 -> {
                _snackbarMessage.value = "Ingresa un precio válido mayor a 0."
                return false
            }
            categoriaId.isBlank() -> {
                _snackbarMessage.value = "Selecciona una categoría."
                return false
            }
        }
        val newProduct = Product(
            id = "prod_${UUID.randomUUID()}",
            nombre = nombre.trim(),
            precio = precioDouble!!,
            descripcion = descripcion.trim(),
            imagenUrl = imagenUrl.trim(),
            categoriaId = categoriaId
        )
        val success = repository.create(newProduct)
        if (success) {
            _snackbarMessage.value = "Producto '${newProduct.nombre}' creado."
            applyFilters()
        } else {
            _snackbarMessage.value = "Error al crear el producto."
        }
        return success
    }

    fun updateProduct(
        id: String,
        nombre: String,
        precio: String,
        descripcion: String,
        imagenUrl: String,
        categoriaId: String
    ): Boolean {
        val precioDouble = precio.toDoubleOrNull()
        when {
            nombre.isBlank() -> {
                _snackbarMessage.value = "El nombre no puede estar vacío."
                return false
            }
            precioDouble == null || precioDouble <= 0 -> {
                _snackbarMessage.value = "Ingresa un precio válido mayor a 0."
                return false
            }
            categoriaId.isBlank() -> {
                _snackbarMessage.value = "Selecciona una categoría."
                return false
            }
        }
        val updated = Product(
            id = id,
            nombre = nombre.trim(),
            precio = precioDouble!!,
            descripcion = descripcion.trim(),
            imagenUrl = imagenUrl.trim(),
            categoriaId = categoriaId
        )
        val success = repository.update(updated)
        if (success) {
            _snackbarMessage.value = "Producto actualizado."
            applyFilters()
        } else {
            _snackbarMessage.value = "Error al actualizar el producto."
        }
        return success
    }

    fun deleteProduct(id: String): Boolean {
        val success = repository.delete(id)
        if (success) {
            _snackbarMessage.value = "Producto eliminado."
            applyFilters()
        } else {
            _snackbarMessage.value = "Error al eliminar el producto."
        }
        return success
    }

    fun getProductById(id: String): Product? = repository.getById(id)

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }
}

class ProductViewModelFactory(
    private val repository: ProductRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}
