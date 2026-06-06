package com.techstore.catalog.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.techstore.catalog.ui.components.*

@Composable
fun CreateCategoryScreen(
    snackbarMessage: String?,
    onCreateCategory: (nombre: String, descripcion: String, icono: String) -> Unit,
    onClearSnackbar: () -> Unit,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var icono by remember { mutableStateOf("") }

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
                title = "Nueva categoría",
                onBack = onBack
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.background
    ) { padding ->
        CategoryFormContent(
            nombre = nombre,
            onNombreChange = { nombre = it },
            descripcion = descripcion,
            onDescripcionChange = { descripcion = it },
            icono = icono,
            onIconoChange = { icono = it },
            submitLabel = "Crear categoría",
            onSubmit = { onCreateCategory(nombre, descripcion, icono) },
            onCancel = onBack,
            modifier = androidx.compose.ui.Modifier.padding(padding)
        )
    }
}
