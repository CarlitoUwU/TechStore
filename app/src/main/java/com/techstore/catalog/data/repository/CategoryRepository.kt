package com.techstore.catalog.data.repository

import com.techstore.catalog.data.model.Category

interface CategoryRepository {
    fun getAll(): List<Category>
    fun getById(id: String): Category?
    fun create(category: Category): Boolean
    fun update(category: Category): Boolean
    fun delete(id: String): Result<Unit>
    fun hasProducts(categoryId: String): Boolean
}
