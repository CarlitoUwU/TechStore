package com.techstore.catalog.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.techstore.catalog.data.model.Product
import com.techstore.catalog.ui.components.*
import com.techstore.catalog.viewmodel.CategoryUiState

@Composable
fun EditProductScreen(
    product: Product,
    categoryUiState: CategoryUiState,
    snackbarMessage: String?,
    onUpdateProduct: (nombre: String, precio: String, descripcion: String, imagenUrl: String, categoriaId: String) -> Unit,
    onClearSnackbar: () -> Unit,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf(product.nombre) }
    var precio by remember { mutableStateOf(product.precio.toString()) }
    var descripcion by remember { mutableStateOf(product.descripcion) }
    var imagenUrl by remember { mutableStateOf(product.imagenUrl) }
    var selectedCategoryId by remember { mutableStateOf(product.categoriaId) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            onClearSnackbar()
        }
    }

    val categories = (categoryUiState as? CategoryUiState.Success)?.categories ?: emptyList()

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Editar producto",
                onBack = onBack
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.background
    ) { padding ->
        ProductFormContent(
            nombre = nombre,
            onNombreChange = { nombre = it },
            precio = precio,
            onPrecioChange = { precio = it },
            descripcion = descripcion,
            onDescripcionChange = { descripcion = it },
            imagenUrl = imagenUrl,
            onImagenUrlChange = { imagenUrl = it },
            selectedCategoryId = selectedCategoryId,
            onCategorySelected = { selectedCategoryId = it },
            categories = categories,
            submitLabel = "Guardar cambios",
            onSubmit = {
                onUpdateProduct(nombre, precio, descripcion, imagenUrl, selectedCategoryId)
            },
            onCancel = onBack,
            modifier = androidx.compose.ui.Modifier.padding(padding)
        )
    }
}
