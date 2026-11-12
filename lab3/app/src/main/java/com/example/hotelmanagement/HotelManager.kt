package com.example.hotelmanagement

class HotelManager {

    private val roomsList = StringBuilder()
    private val usedRoomNumbers = mutableSetOf<String>()

    fun addRoom(roomNumber: String, floor: String, price: String, roomType: String): String? {
        val number = roomNumber.trim()
        val floorStr = floor.trim()
        val priceStr = price.trim()

        if (number.isEmpty() || floorStr.isEmpty() || priceStr.isEmpty()) {
            return "Заполните все поля!"
        }

        if (usedRoomNumbers.contains(number)) {
            return "Номер $number уже существует!"
        }

        val floorInt = floorStr.toIntOrNull()
        if (floorInt == null || floorInt !in 1..20) {
            return "Этаж должен быть от 1 до 20!"
        }

        val priceDouble = priceStr.toDoubleOrNull()
        if (priceDouble == null || priceDouble <= 0) {
            return "Цена должна быть положительным числом!"
        }

        usedRoomNumbers.add(number)
        val roomInfo = "Номер: $number  Этаж: $floorStr  Тип: $roomType  Цена: $priceStr руб.\n"
        roomsList.append(roomInfo)

        return null
    }

    fun getRoomsText(): String {
        return if (roomsList.isEmpty()) {
            "Информация о номерах появится здесь..."
        } else {
            "Список номеров отеля:\n\n$roomsList"
        }
    }
}