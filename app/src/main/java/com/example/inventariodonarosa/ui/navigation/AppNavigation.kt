package com.example.inventariodonarosa.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.inventariodonarosa.ui.screens.InicioScreen
import com.example.inventariodonarosa.ui.screens.InventarioScreen
import com.example.inventariodonarosa.ui.screens.ProductosScreen
import com.example.inventariodonarosa.ui.screens.RegistrarScreen

object Rutas {

    const val INICIO = "inicio"
    const val PRODUCTOS = "productos"
    const val REGISTRAR = "registrar"
    const val INVENTARIO = "inventario"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.INICIO
    ) {

        composable(Rutas.INICIO) {
            InicioScreen(navController)
        }

        composable(Rutas.PRODUCTOS) {
            ProductosScreen(navController)
        }

        composable(Rutas.REGISTRAR) {
            RegistrarScreen(navController)
        }

        composable(Rutas.INVENTARIO) {
            InventarioScreen(navController)
        }
    }
}