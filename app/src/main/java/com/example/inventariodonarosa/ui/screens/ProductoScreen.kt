package com.example.inventariodonarosa.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.inventariodonarosa.data.DatosIniciales
import com.example.inventariodonarosa.model.Producto
import com.example.inventariodonarosa.ui.components.AlertaConfirmacion
import com.example.inventariodonarosa.ui.components.BottomBar
import com.example.inventariodonarosa.ui.components.DialogoEditarProducto
import com.example.inventariodonarosa.ui.components.ProductItem
import com.example.inventariodonarosa.ui.components.TopBar
import com.example.inventariodonarosa.utils.ValidadorProducto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductosScreen(navController: NavHostController) {

    var productoAEditar by remember { mutableStateOf<Producto?>(null) }

    var productoAEliminar by remember { mutableStateOf<Producto?>(null) }

    Scaffold(
        topBar = {
            TopBar(
                Icons.Outlined.Inventory2,
                "Ver Productos",
                "Administración de cada producto registrado"
            )
        },

        bottomBar = {
            BottomBar(navController)
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

            if (DatosIniciales.listaInicial.isEmpty()) {

                Text(
                    text = "No hay prouctos registrados ⛔" ,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.LightGray,
                    fontSize = 17.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 40.dp),
                    textAlign = TextAlign.Center
                )
            } else {

                LazyColumn(
                    contentPadding = PaddingValues(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    items(
                        items = DatosIniciales.listaInicial,
                        key = { producto -> producto.id }
                    ) { productoActual ->

                        ProductItem(
                            producto = productoActual,
                            onEditarClick = {
                                productoAEditar = productoActual
                            },
                            onEliminarClick = {
                                productoAEliminar = productoActual
                            }
                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(15.dp)
                        )
                    }

                }
            }
        }
    }

    productoAEliminar?.let { producto ->
        AlertaConfirmacion(
            titulo = "Eliminar registro",
            mensaje = "¿Deseas eliminar ${producto.producto}?",
            textoConfirmar = "Eliminar",

            onConfirmar = {
                DatosIniciales.eliminarProducto(producto)
                productoAEliminar = null
            },

            onCancelar = {
                productoAEliminar = null
            }
        )
    }

    productoAEditar?.let { producto ->
        DialogoEditarProducto(

            producto = producto,
            onDismiss = { productoAEditar = null },

            onConfirmar = { nuevoNombre, nuevoPrecio, nuevaCantidad ->

                DatosIniciales.editarProducto(
                    id = producto.id,
                    nuevoNombre = nuevoNombre,
                    nuevoPrecio = nuevoPrecio,
                    nuevaCantidadActual = nuevaCantidad
                )
                productoAEditar = null
            }
        )
    }

}
