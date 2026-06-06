package com.techstore.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.techstore.catalog.data.repository.CategoryRepositoryImpl
import com.techstore.catalog.data.repository.ProductRepositoryImpl
import com.techstore.catalog.ui.navigation.AppNavHost
import com.techstore.catalog.ui.theme.TechStoreCatalogTheme
import com.techstore.catalog.viewmodel.CategoryViewModelFactory
import com.techstore.catalog.viewmodel.ProductViewModelFactory
import com.techstore.catalog.viewmodel.CategoryViewModel
import com.techstore.catalog.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechStoreCatalogTheme(darkTheme = true) {
                val navController = rememberNavController()

                val categoryRepository = remember { CategoryRepositoryImpl() }
                val productRepository = remember { ProductRepositoryImpl() }

                val categoryViewModel: CategoryViewModel = viewModel(
                    factory = CategoryViewModelFactory(categoryRepository)
                )
                val productViewModel: ProductViewModel = viewModel(
                    factory = ProductViewModelFactory(productRepository)
                )

                AppNavHost(
                    navController = navController,
                    productViewModel = productViewModel,
                    categoryViewModel = categoryViewModel
                )
            }
        }
    }
}
