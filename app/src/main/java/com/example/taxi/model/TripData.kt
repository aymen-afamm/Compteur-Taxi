package com.example.taxi.model

data class TripData(
    var isActive: Boolean = false,
    var startTime: Long = 0L,
    var distanceInKm: Double = 0.0,
    var timeInMinutes: Double = 0.0,
    var totalFare: Double = 0.0,

    // Tarifs selon le projet
    val baseFare: Double = 2.5,        // Prise en charge
    val ratePerKm: Double = 1.5,       // Prix par km
    val ratePerMinute: Double = 0.5    // Prix par minute
) {
    fun calculateFare(): Double {
        return baseFare + (distanceInKm * ratePerKm) + (timeInMinutes * ratePerMinute)
    }

    fun reset() {
        isActive = false
        startTime = 0L
        distanceInKm = 0.0
        timeInMinutes = 0.0
        totalFare = 0.0
    }

    fun getFormattedDistance(): String {
        return String.format("%.2f km", distanceInKm)
    }

    fun getFormattedTime(): String {
        val hours = (timeInMinutes / 60).toInt()
        val mins = (timeInMinutes % 60).toInt()
        return if (hours > 0) {
            String.format("%dh %02dm", hours, mins)
        } else {
            String.format("%d min", mins)
        }
    }

    fun getFormattedFare(): String {
        return String.format("%.2f DH", totalFare)
    }
}