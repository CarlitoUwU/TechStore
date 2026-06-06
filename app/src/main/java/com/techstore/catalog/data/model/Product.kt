package com.techstore.catalog.data.model

data class Product(
    val id: String,
    val nombre: String,
    val precio: Double,
    val descripcion: String,
    val imagenUrl: String,
    val categoriaId: String
)
