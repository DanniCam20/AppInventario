package com.example.inventariodonarosa.model

data class Producto(

    val id: Int,
    var producto: String,
    var precio: Double,
    var cantidadInicial: Int,
    var cantidadActual: Int
){

    val limite: Double
        get() = cantidadInicial * 0.10

    val aviso: String
        get() = if (cantidadActual <= limite){
            "Stock bajo"
        } else {
            "Disponible"
        }
}