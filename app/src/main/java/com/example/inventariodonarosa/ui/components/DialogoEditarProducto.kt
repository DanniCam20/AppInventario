package com.example.inventariodonarosa.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventariodonarosa.model.Producto
import com.example.inventariodonarosa.utils.ValidadorProducto
import java.nio.file.WatchEvent

@Composable
fun DialogoEditarProducto(
    producto: Producto,
    onDismiss: () -> Unit,
    onConfirmar: (String, Double, Int) -> Unit
) {

    var nombre by remember { mutableStateOf(producto.producto) }
    var precio by remember { mutableStateOf(producto.precio.toString()) }
    var cantidad by remember { mutableStateOf(producto.cantidadActual.toString()) }

    var mensajeError by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar producto") },
        text = {

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre del producto") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text
                    )
                )
                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
                OutlinedTextField(
                    value = cantidad,
                    onValueChange = { cantidad = it },
                    label = { Text("Cantidad actual") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )

                mensajeError?.let { error ->

                    Box(
                        modifier = Modifier
                            .padding( 5.dp)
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
            }
        },

        confirmButton = {
            Button(
                onClick = {

                    var error = ValidadorProducto.validar(
                        nombre,
                        precio,
                        cantidad
                    )

                    if (error != null){
                        mensajeError = error
                    } else {

                        val precioDouble = precio.trim().toDouble()
                        val cantidadInt = cantidad.trim().toInt()
                        onConfirmar(nombre, precioDouble, cantidadInt)
                    }
                }
            ) {
                Text("Editar")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}