fun main() {
    fun addition(num1: Double, num2: Double): Double = num1 + num2
    fun subtraction(num1: Double, num2: Double): Double = num1 - num2
    fun multiplication(num1: Double, num2: Double): Double = num1 * num2
    fun division(num1: Double, num2: Double) {
        if (num2 == 0.0) {
            println("Деление на 0")
        }
        else println(num1/num2)
    }
    println("Введите первое число")
    val num1 = readLine()!!.toDouble()
    println("Введите номер операции: 1-'+'; 2-'-'; 3-'*'; 4-'/'")
    val operator = readLine()!!.toInt()
    println("Введите второе число")
    val num2 = readLine()!!.toDouble()
    when (operator) {
        1 -> println(addition(num1, num2))
        2 -> println(subtraction(num1, num2))
        3 -> println(multiplication(num1, num2))
        4 -> println(division(num1, num2))
    }
}