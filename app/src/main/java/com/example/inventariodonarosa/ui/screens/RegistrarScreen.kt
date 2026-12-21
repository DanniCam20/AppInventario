package com.example.inventariodonarosa.ui.screens

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.AttachMoney
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.CleaningServices
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Numbers
import androidx.compose.material.icons.outlined.PriceCheck
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.inventariodonarosa.data.DatosIniciales
import com.example.inventariodonarosa.ui.components.AlertaConfirmacion
import com.example.inventariodonarosa.ui.components.BottomBar
import com.example.inventariodonarosa.ui.components.TopBar
import com.example.inventariodonarosa.utils.ValidadorProducto

@Composable
fun RegistrarScreen(navController: NavHostController) {

    var producto by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var cantidadInicial by remember { mutableStateOf("") }

    var mostrarAlerta by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    Scaffold(

        topBar = {
            TopBar(
                Icons.Outlined.AddCircle,
                "Registrar Productos",
                "Agrega productos al inventario"
            )
        },

        bottomBar = {
            BottomBar(navController)
        }

    ) { innerPadding ->

        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 12.dp, vertical = 20.dp),
            shape = RoundedCornerShape(12.dp)

        ) {

            Column(
                modifier = Modifier

                    .padding(12.dp)
            ) {

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(
                                color = Color(0xFFEEF3FF),
                                shape = CircleShape
                            ),

                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.Inventory2,
                            contentDescription = null,
                            tint = Color(0xFF1D4ED8),
                            modifier = Modifier.size(40.dp)
                        )
                    }

                    Text(
                        text = "Añadir Producto",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding( top= 12.dp, bottom = 5.dp),
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Completa el formulario para añadir un nuevo producto",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp,
                        color = Color.LightGray,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding( bottom = 10.dp),
                        textAlign = TextAlign.Center
                    )
                }

                OutlinedTextField(
                    value = producto,
                    onValueChange = {
                        producto = it
                        mensajeError = null
                    },
                    label = {Text(text = "Nombre del producto")},
                    placeholder = {Text(text = "Ej, Harina")},
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Inventory2,
                            contentDescription = null
                        )
                    }
                )

                OutlinedTextField(
                    value = precio,
                    onValueChange = {
                        precio = it
                        mensajeError = null
                    },
                    label = {Text( text = "Precio del producto (COP)")},
                    placeholder = {Text(text = "Ej, 2000")},
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.AttachMoney,
                            contentDescription = null
                        )
                    }
                )

                OutlinedTextField(
                    value = cantidadInicial,
                    onValueChange = {
                        cantidadInicial = it
                        mensajeError = null
                    },
                    label = {Text( text = "Cantidad")},
                    placeholder = {Text(text = "Ej, 100")},
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Numbers,
                            contentDescription = null
                        )
                    }
                )

                mensajeError?.let { error ->

                    Box(
                        modifier = Modifier
                            .padding( 10.dp)
                            .fillMaxWidth()
                            .background(
                                color = Color(0x2DB60000),
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center,

                    ){

                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Info,
                                contentDescription = null,
                                tint = Color.Red,
                                modifier = Modifier
                                    .padding(10.dp)
                            )

                            Text(
                                text = error,
                                color = Color.Red,
                                fontSize = 13.sp,
                                modifier = Modifier
                                    .padding(10.dp)
                            )
                        }
                    }
                }

                Button(
                    onClick = {

                        val error = ValidadorProducto.validar(
                            producto = producto,
                            precioTexto = precio,
                            cantidadTexto = cantidadInicial
                        )

                        if (error != null) {
                            mensajeError = error
                        } else {
                            mensajeError = null
                            mostrarAlerta = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                ) {
                    Row(

                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Save,
                            contentDescription = null
                        )

                        Text(
                            text = "Guardar",
                            fontSize = 15.sp,
                            modifier = Modifier
                                .padding(5.dp)
                        )
                    }
                }

                Button(
                    onClick = {
                        producto = ""
                        precio = ""
                        cantidadInicial = ""
                        mensajeError = null
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xF06C6969)
                    )

                ) {

                    Row(

                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CleaningServices,
                            contentDescription = null
                        )

                        Text(
                            text = "Limpiar Campos",
                            fontSize = 15.sp,
                            modifier = Modifier
                                .padding(5.dp)
                        )
                    }

                }

            }

        }

        if (mostrarAlerta)  {
            AlertaConfirmacion(
                titulo = "Confirmar Registro",
                mensaje = "¿Deseas guardar el producto: $producto? ",
                textoConfirmar = "Guardar",
                onConfirmar = {

                    DatosIniciales.agregarProducto(
                        nombre = producto,
                        precio = precio.toDoubleOrNull() ?: 0.0,
                        cantidadInicial.toIntOrNull() ?:0
                    )

                    producto = ""
                    precio = ""
                    cantidadInicial = ""
                    mostrarAlerta = false
                },

                onCancelar = {mostrarAlerta = false}
            )
        }
    }
}