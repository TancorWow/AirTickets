package org.example

import java.time.LocalDateTime
import java.util.*

class BookingSystem {
    private val flights = mutableListOf<Flight>()
    private val tickets = mutableListOf<Ticket>()
    private var passengers = mutableListOf<Passenger>()

    fun addFlight(flight: Flight){
        flights.add(flight)
    }

    fun addPassenger(passenger: Passenger){
        passengers.add(passenger)
    }

    // Поиск рейсов
    fun searchFlights(
        from: Airport,
        to: Airport,
        date: LocalDateTime
    ): List<Flight>{
           return flights.filter { flight ->
               flight.airportArrival == to &&
               flight.airportDeparture == from &&
               flight.timeDeparture.toLocalDate() == date.toLocalDate()
           }
    }

    // Покупка билета
    fun purchaseTicket(
        passenger: Passenger,
        flight: Flight,
        seatNumber: Int,
        price: Double
    ): Ticket{
        val seat = flight.seats.firstOrNull{it.number == seatNumber}
            ?: throw IllegalArgumentException("Место $seatNumber не существует")

        if (seat.isReserved){
            throw IllegalStateException("Место $seatNumber уже занято")
        }

        val ticket = Ticket(
            id = UUID.randomUUID().toString(),
            passenger = passenger,
            flight = flight,
            seat = seat,
            price = price,
            bookingTime = LocalDateTime.now()
        )

        tickets.add(ticket)
        passenger.tickets.add(ticket)
        return ticket
    }

    // Покупка биллета с автоматическим выбором места
    fun purchaseTicketWithAutoSeat(
        passenger: Passenger,
        flight: Flight,
        seatClass: SeatClass,
        price: Double
    ): Ticket{
        val availableSeats = flight.getAvailableSeatsByClass(seatClass)
        if (availableSeats.isEmpty()){
            throw IllegalStateException("Нет доступных мест в классе $seatClass")
        }
        val seat = availableSeats.first()
        return purchaseTicket(passenger, flight, seat.number, price)
    }

    // Отмена бронирования
    fun cancelTicket(ticket: Ticket){
        ticket.seat.cancelReservation()
        tickets.remove(ticket)
        ticket.passenger.tickets.remove(ticket)
    }

    // Получение билетов пассажира
    fun getPassengerTickets(passenger: Passenger): List<Ticket>{
        return tickets.filter { it.passenger == passenger }
    }

    // Статистика по рейсу
    fun getFlightStatistics(flight: Flight): FlightStatistics {
        val totalSeats = flight.seats.size
        val reservedSeats = flight.seats.count{ it.isReserved }
        val availableSeats = totalSeats - reservedSeats

        return FlightStatistics(flight, totalSeats, reservedSeats, availableSeats)
    }
}