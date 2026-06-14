package com.techstore.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.techstore.catalog.ui.navigation.AppNavHost
import com.techstore.catalog.ui.theme.TechStoreCatalogTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechStoreCatalogTheme(darkTheme = true) {
                val navController = rememberNavController()
                AppNavHost(navController = navController)
            }
        }
    }
}