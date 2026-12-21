package com.example.inventariodonarosa.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.inventariodonarosa.data.DatosIniciales
import com.example.inventariodonarosa.ui.components.BottomBar
import com.example.inventariodonarosa.ui.components.TarjetaResumen
import com.example.inventariodonarosa.ui.components.TopBar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventarioScreen(navController: NavHostController){

    Scaffold(
        topBar = {

            TopBar(
                Icons.Outlined.Assessment,
                "Inventario",
                "Gestionar el inventario a nivel general"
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
                .padding(12.dp)
        ) {

            Text(
                text = "Resumen",
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding( 12.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TarjetaResumen(
                        icono = Icons.Outlined.Inventory2,
                        valor = DatosIniciales.totalProductosRegistrados().toString(),
                        descripcion = "Productos registrados",
                        colorFondo = Color(0xFFEEF3FF),
                        colorAcento = Color(0xFF1D4ED8),
                        modifier = Modifier
                            .weight(1f)
                    )

                    TarjetaResumen(
                        icono = Icons.Outlined.Wallet,
                        valor = "$%,.0f".format(Locale("es", "CO"), DatosIniciales.valorTotalInventario()),
                        descripcion = "Valor general de inventario",
                        colorFondo = Color(0xFFE1F8DC),
                        colorAcento = Color(0xFF29D81D),
                        modifier = Modifier
                            .weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TarjetaResumen(
                        icono = Icons.Outlined.Warning,
                        valor = DatosIniciales.productosPorAgotarse().toString(),
                        descripcion = "Productos por agotarse",
                        colorFondo = Color(0xFFF6D8D5),
                        colorAcento = Color(0xFFBB4D3F),
                        modifier = Modifier
                            .weight(1f)
                    )

                    TarjetaResumen(
                        icono = Icons.Outlined.Widgets,
                        valor = DatosIniciales.totalUnidadesEnStock().toString(),
                        descripcion = "Tolat unidades disponibles ",
                        colorFondo = Color(0xFFFADCBA),
                        colorAcento = Color(0xFFCC7007),
                        modifier = Modifier
                            .weight(1f)
                    )
                }

            }
        }
    }
}