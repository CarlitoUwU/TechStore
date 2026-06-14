package com.techstore.catalog.data.repository

import com.techstore.catalog.data.datasource.FakeDataSource
import com.techstore.catalog.data.model.Product
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor() : ProductRepository {

    override fun getAll(): List<Product> =
        FakeDataSource.products.toList()

    override fun getById(id: String): Product? =
        FakeDataSource.products.find { it.id == id }

    override fun getByCategoryId(categoryId: String): List<Product> =
        FakeDataSource.products.filter { it.categoriaId == categoryId }

    override fun search(query: String, categoryId: String?): List<Product> {
        return FakeDataSource.products.filter { product ->
            val matchesQuery = query.isBlank() ||
                    product.nombre.contains(query, ignoreCase = true) ||
                    product.descripcion.contains(query, ignoreCase = true)
            val matchesCategory = categoryId == null || product.categoriaId == categoryId
            matchesQuery && matchesCategory
        }
    }

    override fun create(product: Product): Boolean {
        if (FakeDataSource.products.any { it.id == product.id }) return false
        FakeDataSource.products.add(product)
        return true
    }

    override fun update(product: Product): Boolean {
        val index = FakeDataSource.products.indexOfFirst { it.id == product.id }
        if (index == -1) return false
        FakeDataSource.products[index] = product
        return true
    }

    override fun delete(id: String): Boolean =
        FakeDataSource.products.removeIf { it.id == id }
}
