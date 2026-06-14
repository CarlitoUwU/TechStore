package com.techstore.catalog.di

import com.techstore.catalog.data.repository.CategoryRepository
import com.techstore.catalog.data.repository.CategoryRepositoryImpl
import com.techstore.catalog.data.repository.ProductRepository
import com.techstore.catalog.data.repository.ProductRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        impl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl
    ): CategoryRepository
}