package org.example

import java.time.LocalDateTime

fun main(){
    val bookingSystem = BookingSystem()

    // Создание аэропортов
    val svo = Airport("SVO", "Шереметьево", "Москва", "Россия")
    val led = Airport("LED", "Пулково", "Санкт-Петербург", "Россия")

    // Создание самолета
    val airbus = Aircraft("AC001", "Airbus A320", 180, 20)

    // Создание рейса
    val flight1 = Flight(
        flightNumber = "SU100",
        airportDeparture = svo,
        airportArrival = led,
        timeArrive = LocalDateTime.of(2025, 10, 25, 18, 10),
        timeDeparture = LocalDateTime.of(2025, 10, 25, 15, 10),
        aircraft = airbus
    )

    // Регистрация рейса в системе
    bookingSystem.addFlight(flight1)

    // Создание пассажиров
    val passenger1 = Passenger("P001", "Roma", "Dodik", "romadodik@mail.ru", "+79999999999")
    val passenger2 = Passenger("P002", "Maks", "Rizhiy", "maksrizhiy@mail.ru", "+78888888888")

    // Регистрация пассажиров
    bookingSystem.addPassenger(passenger1)
    bookingSystem.addPassenger(passenger2)

    // Поиск рейсов
    val foundFlights = bookingSystem.searchFlights(svo, led, LocalDateTime.of(2025, 10, 25, 0, 0))
    println("Найдено рейсов: ${foundFlights.size}")

    // Покупка билетов
    try{
        // Покупка с выбором конкретного места
        val ticket1 = bookingSystem.purchaseTicket(passenger1, flight1, 15, 5000.0)
        println("Билет ${ticket1.id} успешно куплен для ${passenger1.firstName}")

        // Покупка с автоматическим выбором места
        val ticket2 = bookingSystem.purchaseTicketWithAutoSeat(passenger2, flight1, SeatClass.BUSINESS, 10000.0)
        println("Билет ${ticket2.id} успешно куплен для ${passenger2.firstName}")

        // Получение статистики
        val stats = bookingSystem.getFlightStatistics(flight1)
        println("Статистика рейса:")
        println("Всего мест: ${stats.totalSeats}")
        println("Забронировано: ${stats.reservedSeats}")
        println("Свободно: ${stats.availableSeats}")
        println("Загрузка: ${"%.2f".format(stats.occupancyRate)}%")

        // Билеты пассажира
        val passenger1Tickets = bookingSystem.getPassengerTickets(passenger1)
        println("Билеты пассажира ${passenger1.firstName}: ${passenger1Tickets.size}")
        val passenger2Tickets = bookingSystem.getPassengerTickets(passenger2)
        println("Билеты пассажира ${passenger2.firstName}: ${passenger2Tickets.size}")
    }catch(e: Exception){
        println("Ошибка при покупке билета: ${e.message}")
    }

}

/*fun main() {
    val ticketsAndAirports = TicketsAndAirports()
    println(ticketsAndAirports.airports)
    val dateArrive = Date(1, 10, 2005)
    val dateDeparture = Date(31, 9, 2005)
    val krutoy = Plane(35, "Крутой")
    val france = Country("Франция", "Париж")
    val roma = User(1, "Рома")
    val russiaFrance = Flight(dateArrive, dateDeparture, krutoy, ticketsOfUsers, france)
    val ticketRoma = Ticket(roma, russiaFrance, sheremetivo)
    ticketsOfUsers.plus(ticketRoma)
    sheremetivo.planesList.plus(krutoy)
    sheremetivo.flightsList.plus(russiaFrance)
    airports += sheremetivo
    airports += domodedovo
    println(airports)
    val result = commandCheck(airports)
    println(result)
    val r = sheremetivo.planesList
    val t = sheremetivo.flightsList
    val l = ticketRoma
    println("$r\n$t\n$l")
}
fun commandCheck(airports: List<Airport>): String{
    println("Что вы хотите сделать?\n Напишите 1, если хотите купить билет на рейс\n Напишите 2, если хотите проверить свой рейс")
    val function = readln()
    if (function == "1"){
        return buyingATicket(airports)
    }else if (function == "2"){
         return checkingAFlight()
    }else {
        println("Вы ввели неверную команду")
        return commandCheck(airports)
    }
}
fun buyingATicket(airports: List<Airport>): String{
    println("Чтобы купить билет вам нужно ввести кое-какие данные:")
    println("Начнем с Вашего имени:")
    val name = checkingName()
    println("Теперь напишите в каком аэропорте будет ваш рейс:")
    val airport = readln()
    println("Напишите ")
    return name
}

fun checkingAFlight(): String{
    return println("2").toString()
}

fun checkingName(): String{
    val name = readln()
    if (name.isEmpty()){
        return (println("Некорректное имя (Нужно хоть что-то ввести)")).toString()
    }
    if (name.all { it.isLetter() }){
        return name
    }else {
        return (println("Некорректное имя (Должны быть только буквы)")).toString()
    }
}*/



