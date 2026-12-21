package com.example.inventariodonarosa.utils

object ValidadorProducto {

    fun validar(
        producto: String,
        precioTexto: String,
        cantidadTexto: String
    ): String? {

        if (producto.isBlank()) {
            return "Ingresa el nombre del producto"
        }

        val precio = precioTexto.toDoubleOrNull()
        if (precio == null || precio <= 0 ) {
            return "Ingrese un precio válido"
        }

        val cantidad = cantidadTexto.toIntOrNull()
        if ( cantidad == null || cantidad <= 0 ) {
            return "Ingrese una cantidad válida"
        }

        return null
    }
}