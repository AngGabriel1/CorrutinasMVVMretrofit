
package com.example.corrutinasmvvmretrofit.ViewModel

import com.example.corrutinasmvvmretrofit.Model.Gasto

data class PresupuestoState(
    val ingresoMensual: String = "4500",
    val gastos: List<Gasto> = emptyList()
) {
    val ingreso: Double
        get() = ingresoMensual.toDoubleOrNull() ?: 0.0

    val totalGastado: Double
        get() = gastos.sumOf { it.monto }

    val saldoDisponible: Double
        get() = ingreso - totalGastado

    val porcentajeUsado: Float
        get() = if (ingreso > 0) {
            (totalGastado / ingreso).toFloat()
        } else {
            0f
        }

    val categoriaMayorGasto: String
        get() = gastos
            .groupBy { it.categoria }
            .maxByOrNull { grupo ->
                grupo.value.sumOf { it.monto }
            }
            ?.key ?: "Ninguna"

    val montoExcedido: Double
        get() = if (totalGastado > ingreso) {
            totalGastado - ingreso
        } else {
            0.0
        }
}
