package test

import multiply
import org.testng.annotations.Test
import kotlin.test.assertEquals

class MultiplicationTest {

    @Test
    fun testMultiplyPositiveNumbers() {
        assertEquals(15, multiply(3, 5))
        assertEquals(20, multiply(4, 5))
        assertEquals(1, multiply(1, 1))
    }

    @Test
    fun testMultiplyWithZero() {
        assertEquals(0, multiply(0, 5))
        assertEquals(0, multiply(5, 0))
        assertEquals(0, multiply(0, 0))
    }

    @Test
    fun testMultiplyLargeNumbers() {
        assertEquals(1000000, multiply(1000, 1000))
        assertEquals(10000, multiply(100, 100))
    }

    @Test
    fun testMultiplyByOne() {
        assertEquals(7, multiply(7, 1))
        assertEquals(42, multiply(1, 42))
    }

    @Test
    fun testMultiplySameNumbers() {
        assertEquals(25, multiply(5, 5))
        assertEquals(16, multiply(4, 4))
        assertEquals(9, multiply(3, 3))
    }
}