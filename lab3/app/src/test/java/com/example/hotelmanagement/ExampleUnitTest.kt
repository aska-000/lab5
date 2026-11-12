package com.example.hotelmanagement

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class HotelManagerTest {

    private lateinit var hotelManager: HotelManager

    @Before
    fun setUp() {
        hotelManager = HotelManager()
    }

    @Test
    fun addRoom_returnsError_whenFieldsEmpty() {
        val error = hotelManager.addRoom("", "3", "4500", "Стандарт")
        assertEquals("Заполните все поля!", error)
    }

    @Test
    fun addRoom_returnsError_whenFloorOutOfRange() {
        val error1 = hotelManager.addRoom("305", "0", "4500", "Стандарт")
        assertEquals("Этаж должен быть от 1 до 20!", error1)

        val error2 = hotelManager.addRoom("306", "21", "4500", "Стандарт")
        assertEquals("Этаж должен быть от 1 до 20!", error2)
    }

    @Test
    fun addRoom_returnsError_whenPriceInvalid() {
        val error1 = hotelManager.addRoom("305", "3", "-100", "Стандарт")
        assertEquals("Цена должна быть положительным числом!", error1)

        val error2 = hotelManager.addRoom("306", "3", "abc", "Стандарт")
        assertEquals("Цена должна быть положительным числом!", error2)
    }

    @Test
    fun addRoom_returnsError_whenNumberIsDuplicate() {
        val firstTry = hotelManager.addRoom("305", "3", "4500", "Стандарт")
        assertNull(firstTry)

        val secondTry = hotelManager.addRoom("305", "5", "5000", "Люкс")
        assertEquals("Номер 305 уже существует!", secondTry)
    }

    @Test
    fun addRoom_returnsNull_whenValidData() {
        val error = hotelManager.addRoom("101", "1", "1500", "Эконом")
        assertNull(error)
    }

    @Test
    fun getRoomsText_returnsDefaultMessage_whenEmpty() {
        assertEquals("Информация о номерах появится здесь...", hotelManager.getRoomsText())
    }

    @Test
    fun getRoomsText_containsAddedRoom_whenRoomAdded() {
        hotelManager.addRoom("305", "3", "4500", "Стандарт")
        val text = hotelManager.getRoomsText()

        assertTrue(text.contains("Номер: 305"))
        assertTrue(text.contains("Тип: Стандарт"))
    }
}