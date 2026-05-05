package Exercises
fun main (){
    print("Ingrese el primer numero: ")
    val num1 = readln().toInt()

    print("Ingrese el segundo numero: ")
    val num2 = readln().toInt()

    print("Ingrese la operacion: ")
    val operador = readln()

    when(operador){
        "+" -> println("$num1 + $num2 = ${num1 + num2}")
        "-" -> println("$num1 - $num2 = ${num1 - num2}")
        "*" -> println("$num1 * $num2 = ${num1 * num2}")
        "/" -> println("$num1 / $num2 = ${num1 / num2}")
        else -> println("operador invalido")
    }
}
