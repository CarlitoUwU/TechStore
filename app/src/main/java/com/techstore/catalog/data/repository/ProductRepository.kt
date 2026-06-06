package com.techstore.catalog.data.repository

import com.techstore.catalog.data.model.Product

interface ProductRepository {
    fun getAll(): List<Product>
    fun getById(id: String): Product?
    fun getByCategoryId(categoryId: String): List<Product>
    fun search(query: String, categoryId: String?): List<Product>
    fun create(product: Product): Boolean
    fun update(product: Product): Boolean
    fun delete(id: String): Boolean
}
