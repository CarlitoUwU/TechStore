package com.techstore.catalog.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techstore.catalog.ui.components.*
import com.techstore.catalog.viewmodel.CategoryUiState
import com.techstore.catalog.viewmodel.ProductUiState

@Composable
fun ProductsScreen(
    uiState: ProductUiState,
    searchQuery: String,
    selectedCategoryId: String?,
    categoryUiState: CategoryUiState,
    snackbarMessage: String?,
    onSearchQueryChange: (String) -> Unit,
    onCategoryFilterChange: (String?) -> Unit,
    onAddProduct: () -> Unit,
    onEditProduct: (String) -> Unit,
    onDeleteProduct: (String) -> Unit,
    onClearSnackbar: () -> Unit,
    onBack: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            onClearSnackbar()
        }
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Productos",
                onBack = onBack
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddProduct,
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                },
                text = { Text("Nuevo producto") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                AppSearchBar(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    placeholder = "Buscar productos..."
                )
                Spacer(modifier = Modifier.height(12.dp))

                if (categoryUiState is CategoryUiState.Success) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedCategoryId == null,
                            onClick = { onCategoryFilterChange(null) },
                            label = { Text("Todos") },
                            shape = RoundedCornerShape(10.dp)
                        )
                        categoryUiState.categories.forEach { category ->
                            FilterChip(
                                selected = selectedCategoryId == category.id,
                                onClick = {
                                    onCategoryFilterChange(
                                        if (selectedCategoryId == category.id) null else category.id
                                    )
                                },
                                label = { Text(category.nombre) },
                                shape = RoundedCornerShape(10.dp)
                            )
                        }
                    }
                }
            }

            when (uiState) {
                is ProductUiState.Loading -> LoadingView()
                is ProductUiState.Error -> ErrorView(mensaje = uiState.mensaje)
                is ProductUiState.Success -> {
                    if (uiState.products.isEmpty()) {
                        EmptyState(
                            title = "Sin productos",
                            subtitle = "No se encontraron productos con los filtros aplicados.",
                            icon = Icons.Default.Devices
                        )
                    } else {
                        val categories = (categoryUiState as? CategoryUiState.Success)?.categories
                            ?: emptyList()
                        LazyColumn(
                            contentPadding = PaddingValues(
                                start = 16.dp,
                                end = 16.dp,
                                top = 4.dp,
                                bottom = 100.dp
                            ),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            item {
                                Text(
                                    text = "${uiState.products.size} producto${if (uiState.products.size != 1) "s" else ""}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                            }
                            items(
                                items = uiState.products,
                                key = { it.id }
                            ) { product ->
                                val categoryName = categories
                                    .find { it.id == product.categoriaId }?.nombre
                                    ?: "Sin categoría"
                                ProductCard(
                                    product = product,
                                    categoryName = categoryName,
                                    onEdit = { onEditProduct(product.id) },
                                    onDelete = { onDeleteProduct(product.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
