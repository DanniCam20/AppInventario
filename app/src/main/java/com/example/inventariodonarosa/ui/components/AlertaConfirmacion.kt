package com.example.inventariodonarosa.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun AlertaConfirmacion(
    titulo: String,
    mensaje: String,
    textoConfirmar: String = "Aceptar",
    textoCancelar: String = "Cancelar",
    colorConfirmar: Color = Color.Unspecified,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {

    AlertDialog(
        onDismissRequest = onCancelar,

        title = {
            Text(text = titulo)
        },
        text = {
            Text(text = mensaje)
        },
        confirmButton = {
            TextButton(onClick = onConfirmar) {
                Text(text = textoConfirmar, color = colorConfirmar)
            }
        },

        dismissButton = {
            TextButton(onClick = onCancelar) {
                Text(text = textoCancelar)
            }
        }
    )
}