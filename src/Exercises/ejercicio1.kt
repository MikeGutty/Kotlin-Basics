package Exercises

fun main () {
    print("ingrese su nota: ")
    val nota = readln().toInt()

    if (nota >= 90) {
        println("excelente")
    } else if (nota >= 70) {
        println("bueno")
    } else if (nota >= 50){
        println("regular")
    } else {
        println("reprobado")
    }
}