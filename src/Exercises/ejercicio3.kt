package Exercises

fun main () {
    var sum = 0
    var cont = 0
    var numero: Int

    print("ingrese un numero:")
    numero = readln().toInt()

    while (numero != 0) {
        sum = sum + numero
        cont = cont + 1

        print("ingrese un numero:")
        numero = readln().toInt()
    }
    print("la sumatoria es: $sum")
    println("el promedio es: ${sum/cont}")

}