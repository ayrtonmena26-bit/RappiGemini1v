package com.rappicalc.peru

import java.util.Locale

object RappiCalculator {

    fun evaluate(payoutSoles: Double, distanceKm: Double): String {
        if (distanceKm <= 0.0) {
            return "Distancia inválida (0 km)"
        }
        val perKm = payoutSoles / distanceKm
        val rating = when {
            perKm >= 2.0 -> "BUENO"
            perKm >= 1.2 -> "REGULAR"
            else -> "BAJO"
        }
        return String.format(
            Locale.US,
            "S/ %.2f/km (%s) | S/ %.2f en %.1f km",
            perKm,
            rating,
            payoutSoles,
            distanceKm
        )
    }
}
