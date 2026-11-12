fun multiply(a: Long, b: Long): Long {
    var result = 0L
    var count = 0L

    while (count != b) {
        result += a
        count++
    }

    return result
}

fun main() {
    println("Введите первое число:")
    val a = readLine()?.toLongOrNull() ?: 0L

    println("Введите второе число:")
    val b = readLine()?.toLongOrNull() ?: 0L

    if (a <= 0L || b <= 0L) {
        println("Ошибка: числа должны быть натуральными (больше нуля)")
        return
    }

    println("$a * $b = ${multiply(a, b)}")
}