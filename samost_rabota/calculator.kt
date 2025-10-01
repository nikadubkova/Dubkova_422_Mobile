fun main() {
    println("Простой консольный калькулятор")

    print("Введите первое число: ")
    val num1 = readLine()?.toDoubleOrNull()
    if (num1 == null) {
        println("Ошибка: введено не число")
        return
    }

    print("Введите второе число: ")
    val num2 = readLine()?.toDoubleOrNull()
    if (num2 == null) {
        println("Ошибка: введено не число")
        return
    }

    println("Выберите операцию: +, -, *, /")
    val operation = readLine()

    val result = when (operation) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> {
            if (num2 == 0.0) {
                println("Ошибка: деление на ноль")
                return
            } else num1 / num2
        }
        else -> {
            println("Ошибка: неизвестная операция")
            return
        }
    }

    println("Результат: $num1 $operation $num2 = $result")
}
