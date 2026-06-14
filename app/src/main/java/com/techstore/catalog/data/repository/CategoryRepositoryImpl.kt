package com.techstore.catalog.data.repository

import com.techstore.catalog.data.datasource.FakeDataSource
import com.techstore.catalog.data.model.Category
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor() : CategoryRepository {

    override fun getAll(): List<Category> =
        FakeDataSource.categories.toList()

    override fun getById(id: String): Category? =
        FakeDataSource.categories.find { it.id == id }

    override fun create(category: Category): Boolean {
        if (FakeDataSource.categories.any { it.id == category.id }) return false
        FakeDataSource.categories.add(category)
        return true
    }

    override fun update(category: Category): Boolean {
        val index = FakeDataSource.categories.indexOfFirst { it.id == category.id }
        if (index == -1) return false
        FakeDataSource.categories[index] = category
        return true
    }

    override fun delete(id: String): Result<Unit> {
        if (hasProducts(id)) {
            return Result.failure(
                IllegalStateException("No se puede eliminar: la categoría tiene productos asociados.")
            )
        }
        val removed = FakeDataSource.categories.removeIf { it.id == id }
        return if (removed) Result.success(Unit)
        else Result.failure(NoSuchElementException("Categoría no encontrada."))
    }

    override fun hasProducts(categoryId: String): Boolean =
        FakeDataSource.products.any { it.categoriaId == categoryId }
}
