package com.techstore.catalog.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.techstore.catalog.ui.screens.*
import com.techstore.catalog.viewmodel.CategoryViewModel
import com.techstore.catalog.viewmodel.ProductViewModel
import androidx.hilt.navigation.compose.hiltViewModel

object Routes {
    const val HOME = "home"
    const val PRODUCTS = "products"
    const val CREATE_PRODUCT = "create_product"
    const val EDIT_PRODUCT = "edit_product/{productId}"
    const val DELETE_PRODUCT = "delete_product/{productId}"
    const val CATEGORIES = "categories"
    const val CREATE_CATEGORY = "create_category"
    const val EDIT_CATEGORY = "edit_category/{categoryId}"
    const val DELETE_CATEGORY = "delete_category/{categoryId}"

    fun editProduct(productId: String) = "edit_product/$productId"
    fun deleteProduct(productId: String) = "delete_product/$productId"
    fun editCategory(categoryId: String) = "edit_category/$categoryId"
    fun deleteCategory(categoryId: String) = "delete_category/$categoryId"
}

@Composable
fun AppNavHost(
    navController: NavHostController,
) {
    val productViewModel: ProductViewModel = hiltViewModel()
    val categoryViewModel: CategoryViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToProducts = { navController.navigate(Routes.PRODUCTS) },
                onNavigateToCategories = { navController.navigate(Routes.CATEGORIES) }
            )
        }

        composable(Routes.PRODUCTS) {
            val uiState by productViewModel.uiState.collectAsState()
            val searchQuery by productViewModel.searchQuery.collectAsState()
            val selectedCategoryId by productViewModel.selectedCategoryId.collectAsState()
            val snackbarMessage by productViewModel.snackbarMessage.collectAsState()
            val categories by categoryViewModel.uiState.collectAsState()

            ProductsScreen(
                uiState = uiState,
                searchQuery = searchQuery,
                selectedCategoryId = selectedCategoryId,
                categoryUiState = categories,
                snackbarMessage = snackbarMessage,
                onSearchQueryChange = productViewModel::onSearchQueryChange,
                onCategoryFilterChange = productViewModel::onCategoryFilterChange,
                onAddProduct = { navController.navigate(Routes.CREATE_PRODUCT) },
                onEditProduct = { navController.navigate(Routes.editProduct(it)) },
                onDeleteProduct = { navController.navigate(Routes.deleteProduct(it)) },
                onClearSnackbar = productViewModel::clearSnackbar,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CREATE_PRODUCT) {
            val categoryUiState by categoryViewModel.uiState.collectAsState()
            val snackbarMessage by productViewModel.snackbarMessage.collectAsState()
            CreateProductScreen(
                categoryUiState = categoryUiState,
                snackbarMessage = snackbarMessage,
                onCreateProduct = { nombre, precio, desc, url, catId ->
                    val success = productViewModel.createProduct(nombre, precio, desc, url, catId)
                    if (success) navController.popBackStack()
                },
                onClearSnackbar = productViewModel::clearSnackbar,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.EDIT_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: return@composable
            val product = productViewModel.getProductById(productId) ?: return@composable
            val categoryUiState by categoryViewModel.uiState.collectAsState()
            val snackbarMessage by productViewModel.snackbarMessage.collectAsState()
            EditProductScreen(
                product = product,
                categoryUiState = categoryUiState,
                snackbarMessage = snackbarMessage,
                onUpdateProduct = { nombre, precio, desc, url, catId ->
                    val success = productViewModel.updateProduct(productId, nombre, precio, desc, url, catId)
                    if (success) navController.popBackStack()
                },
                onClearSnackbar = productViewModel::clearSnackbar,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.DELETE_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: return@composable
            val product = productViewModel.getProductById(productId) ?: return@composable
            DeleteProductScreen(
                product = product,
                onConfirmDelete = {
                    productViewModel.deleteProduct(productId)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CATEGORIES) {
            val uiState by categoryViewModel.uiState.collectAsState()
            val snackbarMessage by categoryViewModel.snackbarMessage.collectAsState()
            CategoriesScreen(
                uiState = uiState,
                snackbarMessage = snackbarMessage,
                onAddCategory = { navController.navigate(Routes.CREATE_CATEGORY) },
                onEditCategory = { navController.navigate(Routes.editCategory(it)) },
                onDeleteCategory = { navController.navigate(Routes.deleteCategory(it)) },
                onClearSnackbar = categoryViewModel::clearSnackbar,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CREATE_CATEGORY) {
            val snackbarMessage by categoryViewModel.snackbarMessage.collectAsState()
            CreateCategoryScreen(
                snackbarMessage = snackbarMessage,
                onCreateCategory = { nombre, desc, icono ->
                    val success = categoryViewModel.createCategory(nombre, desc, icono)
                    if (success) navController.popBackStack()
                },
                onClearSnackbar = categoryViewModel::clearSnackbar,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.EDIT_CATEGORY,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: return@composable
            val category = categoryViewModel.getCategoryById(categoryId) ?: return@composable
            val snackbarMessage by categoryViewModel.snackbarMessage.collectAsState()
            EditCategoryScreen(
                category = category,
                snackbarMessage = snackbarMessage,
                onUpdateCategory = { nombre, desc, icono ->
                    val success = categoryViewModel.updateCategory(categoryId, nombre, desc, icono)
                    if (success) navController.popBackStack()
                },
                onClearSnackbar = categoryViewModel::clearSnackbar,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.DELETE_CATEGORY,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: return@composable
            val category = categoryViewModel.getCategoryById(categoryId) ?: return@composable
            DeleteCategoryScreen(
                category = category,
                onConfirmDelete = {
                    categoryViewModel.deleteCategory(categoryId)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
