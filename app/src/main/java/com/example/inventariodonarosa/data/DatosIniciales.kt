package com.example.inventariodonarosa.data

import androidx.compose.runtime.mutableStateListOf
import com.example.inventariodonarosa.model.Producto

object DatosIniciales {

    val listaInicial = mutableStateListOf(
        Producto(
            id = 1,
            producto = "Peras",
            precio = 4000.0,
            cantidadInicial = 65,
            cantidadActual = 65
        ),
        Producto(
            id = 2,
            producto = "Limones",
            precio = 1500.0,
            cantidadInicial = 25,
            cantidadActual = 25
        ),
        Producto(
            id = 3,
            producto = "Moras",
            precio = 2000.0,
            cantidadInicial = 30,
            cantidadActual = 30
        ),
        Producto(
            id = 4,
            producto = "Piñas",
            precio = 3000.0,
            cantidadInicial = 15,
            cantidadActual = 15
        ),
        Producto(
            id = 5,
            producto = "Tomates",
            precio = 1000.0,
            cantidadInicial = 30,
            cantidadActual = 30
        ),
        Producto(
            id = 6,
            producto = "Fresas",
            precio = 3000.0,
            cantidadInicial = 12,
            cantidadActual = 12
        ),
        Producto(
            id = 7,
            producto = "Frunas",
            precio = 300.0,
            cantidadInicial = 50,
            cantidadActual = 50
        ),
        Producto(
            id = 8,
            producto = "Galletas",
            precio = 500.0,
            cantidadInicial = 400,
            cantidadActual = 400
        ),
        Producto(
            id = 9,
            producto = "Chocolates",
            precio = 1200.0,
            cantidadInicial = 500,
            cantidadActual = 500
        ),
        Producto(
            id = 10,
            producto = "Arroz",
            precio = 1200.0,
            cantidadInicial = 60,
            cantidadActual = 60
        )
    )

    fun agregarProducto(nombre: String, precio: Double, cantInicial: Int) {

        val nuevoId = (listaInicial.maxOfOrNull { it.id } ?: 0) + 1

        listaInicial.add(
            Producto(
                id = nuevoId,
                producto = nombre,
                precio = precio,
                cantidadInicial = cantInicial,
                cantidadActual = cantInicial
            )
        )
    }

    fun eliminarProducto(producto: Producto) {
        listaInicial.remove(producto)
    }

    fun editarProducto(
        id: Int,
        nuevoNombre: String,
        nuevoPrecio: Double,
        nuevaCantidadActual: Int
    ) {

        val indice = listaInicial.indexOfFirst { it.id == id }

        if (indice != -1) {

            listaInicial[indice] = listaInicial[indice].copy(
                producto = nuevoNombre,
                precio = nuevoPrecio,
                cantidadActual = nuevaCantidadActual
            )
        }
    }

    fun totalProductosRegistrados(): Int = listaInicial.size

    fun totalUnidadesEnStock(): Int = listaInicial.sumOf { it.cantidadActual }

    fun valorTotalInventario(): Double = listaInicial.sumOf { it.precio * it.cantidadActual }

    fun productosPorAgotarse(): Int = listaInicial.count { it.cantidadActual <= it.limite }

}