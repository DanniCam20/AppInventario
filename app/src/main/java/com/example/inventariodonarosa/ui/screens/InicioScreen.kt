package com.example.inventariodonarosa.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.inventariodonarosa.ui.components.AccesoRapido
import com.example.inventariodonarosa.ui.components.BottomBar
import com.example.inventariodonarosa.ui.components.TopBar
import com.example.inventariodonarosa.ui.navigation.Rutas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioScreen(navController: NavHostController){

    Scaffold(
        topBar = {

            TopBar(
                Icons.Outlined.Home,
                "Inicio - Doña Rosa",
                "Sistema de gestión de inventario"
            )
        },

        bottomBar = {
            BottomBar(navController)
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFEEF3FF),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp),

                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Icon(
                    imageVector = Icons.Outlined.Storefront,
                    contentDescription = null,
                    tint = Color(0xFF1D4ED8),
                    modifier = Modifier.size(42.dp)
                )

                Text(
                    text = "¡Bienvenida, Doña Rosa!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A)
                )

                Text(
                    text = "Administra los productos y controla las existencias de tu tienda de manera fácil y organizada.",
                    fontSize = 14.sp,
                    color = Color(0xFF475569)
                )
            }

            Text(
                text = "Accesos rápidos",
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp
            )

            AccesoRapido(
                icono = Icons.Outlined.AddCircle,
                titulo = "Registrar producto",
                descripcion = "Agrega nuevos productos a tu tienda",
                colorFondo = Color(0xFFE1F8DC),
                colorAcento = Color(0xFF218C35),
                onClick = {

                    if (navController.currentDestination != null) {
                        navController.navigate(Rutas.REGISTRAR) {
                            popUpTo(Rutas.INICIO) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )

            AccesoRapido(
                icono = Icons.Outlined.Inventory2,
                titulo = "Gestionar productos",
                descripcion = "Consulta, modifica o elimina productos",
                colorFondo = Color(0xFFEEF3FF),
                colorAcento = Color(0xFF1D4ED8),
                onClick = {

                    if (navController.currentDestination != null) {
                        navController.navigate(Rutas.PRODUCTOS) {
                            popUpTo(Rutas.INICIO) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )

            AccesoRapido(
                icono = Icons.Outlined.Assessment,
                titulo = "Consultar inventario",
                descripcion = "Revisa las existencias y el valor total",
                colorFondo = Color(0xFFF1E8FF),
                colorAcento = Color(0xFF7C3AED),
                onClick = {

                    if (navController.currentDestination != null) {
                        navController.navigate(Rutas.INVENTARIO) {
                            popUpTo(Rutas.INICIO) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )

        }
    }
}