package com.techstore.catalog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Category
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techstore.catalog.data.datasource.FakeDataSource
import com.techstore.catalog.ui.components.*
import com.techstore.catalog.viewmodel.CategoryUiState

@Composable
fun CategoriesScreen(
    uiState: CategoryUiState,
    snackbarMessage: String?,
    onAddCategory: () -> Unit,
    onEditCategory: (String) -> Unit,
    onDeleteCategory: (String) -> Unit,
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
                title = "Categorías",
                onBack = onBack
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddCategory,
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                },
                text = { Text("Nueva categoría") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        when (uiState) {
            is CategoryUiState.Loading -> LoadingView()
            is CategoryUiState.Error -> ErrorView(mensaje = uiState.mensaje)
            is CategoryUiState.Success -> {
                if (uiState.categories.isEmpty()) {
                    EmptyState(
                        title = "Sin categorías",
                        subtitle = "Agrega tu primera categoría para organizar los productos.",
                        icon = Icons.Default.Category
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                            bottom = 100.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(padding)
                    ) {
                        item {
                            Text(
                                text = "${uiState.categories.size} categoría${if (uiState.categories.size != 1) "s" else ""}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }
                        items(
                            items = uiState.categories,
                            key = { it.id }
                        ) { category ->
                            val productCount = FakeDataSource.products
                                .count { it.categoriaId == category.id }
                            CategoryCard(
                                category = category,
                                productCount = productCount,
                                onEdit = { onEditCategory(category.id) },
                                onDelete = { onDeleteCategory(category.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
