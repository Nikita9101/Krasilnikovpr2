import kotlin.random.Random

fun main() {
    val rows = readPositiveInt("Введите количество строк: ")
    val cols = readPositiveInt("Введите количество столбцов: ")

    val array = Array(rows) { IntArray(cols) { Random.nextInt(100, 1000) } }

    val uniqueDigits = mutableSetOf<Char>()
    for (row in array) {
        for (num in row) {
            for (ch in num.toString()) {
                uniqueDigits.add(ch)
            }
        }
    }

    println("\nСгенерированный массив:")
    for (row in array) {
        println(row.joinToString("   "))
    }

    println("\nВ массиве использовано ${uniqueDigits.size} различных цифр")
}

fun readPositiveInt(prompt: String): Int {
    while (true) {
        print(prompt)
        val input = readLine()
        val number = input?.toIntOrNull()
        if (number != null && number > 0) {
            return number
        } else {
            println("Ошибка: введите положительное целое число.")
        }
    }
}