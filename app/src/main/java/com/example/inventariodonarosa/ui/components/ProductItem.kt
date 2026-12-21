package com.example.inventariodonarosa.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventariodonarosa.data.DatosIniciales
import com.example.inventariodonarosa.model.Producto

@Preview(showBackground = true)
@Composable
fun ProductItem(
    producto: Producto,
    onEditarClick: () -> Unit = {},
    onEliminarClick: () -> Unit = {}
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${producto.producto}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    fontFamily = FontFamily.Monospace
                )

                Text(
                    text = "${producto.aviso}",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Monospace,
                    color = if (producto.aviso == "Disponible"){
                        Color.Blue
                    }else{
                        Color.Red
                    }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Precio: ${producto.precio}",
                    fontSize = 15.sp,
                    color = Color.Gray
                )

                Text(
                    text = "Cantidad: ${producto.cantidadActual}",
                    fontSize = 15.sp,
                    color = Color.Gray
                )
            }



            LinearProgressIndicator(
                progress = { 0.65f }, // En Material 3 se pasa como lambda { ... }
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp), // Grosor de la barra
                color = Color(0xFF1D4ED8), // Azul de relleno
                trackColor = Color(0xFFE5E7EB), // Gris claro del fondo
                strokeCap = StrokeCap.Round, // Esquinas redondeadas como en la imagen
                gapSize = 0.dp, // Quita el espacio blanco entre el relleno y el fondo
                drawStopIndicator = {} // Quita el punto final por defecto de Material 3
            )

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Button(
                    onClick = onEditarClick ,
                    modifier = Modifier
                        .weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0x365480EE),
                        contentColor = Color(0xFF5480EE)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Brush,
                        contentDescription = null
                    )
                    Text(text = "Editar")
                }

                Button(
                    onClick = onEliminarClick ,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0x31C20606),
                        contentColor = Color(0xD0FA0202)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = null
                    )
                    Text(text = "Eliminar")
                }
            }
        }
    }
}