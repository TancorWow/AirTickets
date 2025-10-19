package org.example

data class FlightStatistics(
    val flight: Flight,
    val totalSeats: Int,
    val reservedSeats: Int,
    val availableSeats: Int
){
    val occupancyRate: Double
        get() = (reservedSeats.toDouble() / totalSeats.toDouble()) * 100
}