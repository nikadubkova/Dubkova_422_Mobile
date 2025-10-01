// 7. Генератор таблицы умножения
fun printMultiplicationTable(n: Int) {
    for (i in 1..10) {
        println("$n * $i = ${n * i}")
    }
}

fun main() {
    val number = 5
    println("Таблица умножения для $number:")
    printMultiplicationTable(number)
}


//// 8. Подсчет слов в тексте
//fun countWords(text: String): Int {
//    return text.trim()
//        .split("\\s+".toRegex()) // разделяем по пробелам (любое количество)
//        .filter { it.isNotEmpty() } // убираем пустые элементы
//        .size
//}
//
//fun main() {
//    val text = "Я люблю КИПФИН"
//    println("Текст: \"$text\"")
//    val wordCount = countWords(text)
//    println("Количество слов: $wordCount")
//}


//// 9. Поиск простых чисел
//fun findPrimesUpTo(n: Int): List<Int> {
//    return (2..n).filter { num ->
//        (2..Math.sqrt(num.toDouble()).toInt())
//            .all { divisor -> num % divisor != 0 }
//    }
//}
//
//fun main() {
//    val n = 30
//    println("Простые числа до $n:")
//    val primes = findPrimesUpTo(n)
//    println(primes.joinToString(", "))
//}


//// 10. Калькулятор частоты символов
//fun charFrequency(text: String): Map<Char, Int> {
//    return text.groupingBy { it }.eachCount()
//}
//
//fun main() {
//    val text = "hello kotlin"
//    println("Текст: \"$text\"")
//    val frequency = charFrequency(text)
//    println("Частота символов:")
//    for ((char, count) in frequency) {
//        println("'$char' -> $count")
//    }
//}


//// 11. Реверс строки
//fun reverseString(text: String): String {
//    return text.reversed()
//}
//
//fun main() {
//    val text = "Kotlin"
//    println("Оригинальная строка: \"$text\"")
//    val reversed = reverseString(text)
//    println("Реверс строки: \"$reversed\"")
//}


//// 12. Поиск отсутствующего числа
//fun findMissingNumber(numbers: List<Int>): Int {
//    val n = numbers.size + 1  // общее количество чисел
//    val expectedSum = n * (n + 1) / 2
//    val actualSum = numbers.sum()
//    return expectedSum - actualSum
//}
//
//fun main() {
//    val numbers = listOf(1, 2, 4, 5, 6) // пропущено число 3
//    println("Массив: $numbers")
//    val missing = findMissingNumber(numbers)
//    println("Пропущенное число: $missing")
//}


//// 13. Проверка анаграммы
//fun areAnagrams(text1: String, text2: String): Boolean {
//    return text1.lowercase().toCharArray().sorted() ==
//            text2.lowercase().toCharArray().sorted()
//}
//
//fun main() {
//    val str1 = "listen"
//    val str2 = "silent"
//    println("Строки: \"$str1\" и \"$str2\"")
//    val result = areAnagrams(str1, str2)
//    println("Являются анаграммами? $result")
//}


//// 14. Сумма цифр числа
//fun sumOfDigits(number: Int): Int {
//    return number.toString().map { it.digitToInt() }.sum()
//}
//
//fun main() {
//    val number = 12345
//    println("Число: $number")
//    val sum = sumOfDigits(number)
//    println("Сумма цифр: $sum")
//}


//// 15. Числа Фибоначчи
//fun fibonacci(n: Int): Int {
//    if (n <= 1) return n
//    var a = 0
//    var b = 1
//    repeat(n - 1) {
//        val temp = a + b
//        a = b
//        b = temp
//    }
//    return b
//}
//
//fun main() {
//    val n = 10
//    println("N = $n")
//    val fib = fibonacci(n)
//    println("$n-ное число Фибоначчи: $fib")
//}


//// 16. Поиск дубликатов
//fun findDuplicates(numbers: List<Int>): List<Int> {
//    return numbers.groupingBy { it }
//        .eachCount()
//        .filter { it.value > 1 }
//        .keys
//        .toList()
//}
//
//fun main() {
//    val numbers = listOf(1, 2, 3, 2, 4, 5, 3, 3)
//    println("Список: $numbers")
//    val duplicates = findDuplicates(numbers)
//    println("Дублирующиеся элементы: $duplicates")
//}


//// 17. Форматирование времени
//fun formatTime(seconds: Int): String {
//    val h = seconds / 3600
//    val m = (seconds % 3600) / 60
//    val s = seconds % 60
//    return String.format("%02d:%02d:%02d", h, m, s)
//}
//
//fun main() {
//    val totalSeconds = 3665
//    println("Секунды: $totalSeconds")
//    val formatted = formatTime(totalSeconds)
//    println("Формат времени: $formatted")
//}


//// 18. Проверка совершенного числа
//fun isPerfectNumber(n: Int): Boolean {
//    if (n <= 1) return false
//    val sum = (1 until n).filter { n % it == 0 }.sum()
//    return sum == n
//}
//
//fun main() {
//    val number = 28
//    println("Число: $number")
//    val result = isPerfectNumber(number)
//    println("Является совершенным? $result")
//}


//// 19. Валидатор email
//fun isValidEmail(email: String): Boolean {
//    val regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
//    return regex.matches(email)
//}
//
//fun main() {
//    val email1 = "example@mail.com"
//    val email2 = "bad-email@com@"
//
//    println("Проверка email: $email1 -> ${isValidEmail(email1)}")
//    println("Проверка email: $email2 -> ${isValidEmail(email2)}")
//}


