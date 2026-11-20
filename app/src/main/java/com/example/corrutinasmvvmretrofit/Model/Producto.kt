package com.example.corrutinasmvvmretrofit.Model

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double
)

val productos = listOf(
    Producto(1, "Tortillas 1 kg", 24.00),
    Producto(2, "Leche 1 L", 27.50),
    Producto(3, "Huevo 12 pz", 52.00),
    Producto(4, "Frijol 1 kg", 38.00)
)
