package org.example

import java.time.LocalDateTime

// Билеты
data class Ticket(
    val id: String,
    val passenger: Passenger,
    val flight: Flight,
    val seat: Seat,
    val price: Double,
    val bookingTime: LocalDateTime
){
    init{
        seat.reserve()
    }
}

// Рейс
class Flight(
    val flightNumber: String,
    val airportArrival: Airport,
    val airportDeparture: Airport,
    val timeArrive: LocalDateTime,
    val timeDeparture: LocalDateTime,
    val aircraft: Aircraft,
){
    val seats = mutableListOf<Seat>()

    init {
        generateSeats()
    }

    private fun generateSeats(){
        //Генерация мест бизнес-класса
        for (seatNumber in 1..aircraft.businessClassSeats) {
            seats.add(Seat(seatNumber, SeatClass.BUSINESS, this))
        }
        //Генерация мест эконом-класса
        for (seatNumber in (aircraft.businessClassSeats + 1)..aircraft.totalSeats) {
            seats.add(Seat(seatNumber, SeatClass.ECONOMY, this))
        }
    }

    fun getAvailableSeats(): List<Seat> {
        return seats.filter { !it.isReserved }
    }

    fun getAvailableSeatsByClass(seatClass: SeatClass): List<Seat> {
        return seats.filter { it.seatClass == seatClass && !it.isReserved}
    }
}

data class Aircraft(
    val id: String,
    val model: String,
    val totalSeats: Int,
    val businessClassSeats: Int = 0
) {
    val economyClassSeats: Int
        get() = totalSeats - businessClassSeats
}

class Seat(
    val number: Int,
    val seatClass: SeatClass,
    val flight: Flight
) {
    var isReserved: Boolean = false
        private set

    fun reserve() {
        if (isReserved) {
            throw IllegalStateException("Место $number уже забронировано")
        }
        isReserved = true
    }

    fun cancelReservation() {
        isReserved = false
    }
}

enum class SeatClass {
    ECONOMY, BUSINESS
}

data class Passenger(val id: String, val firstName: String, val lastName: String, val email: String, val numberOfTelephone: String){
    val tickets = mutableListOf<Ticket>()
}

data class Airport(val code: String, val name: String, val city: String, val country: String)