package Exercises

fun main() {
    println("Ingrese su edad: ")
    val edad = readln()

    if (edad == null || edad == "") {
        println("Ingrese una edad correcta")
        return
    }

    if (edad.toInt() >= 18) {
        println("Eres mayor de edad")
    } else {
        println("Eres menor de edad")
    }
}