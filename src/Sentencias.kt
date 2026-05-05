fun main() {
    println("Sentencias")
    println("Ingrese un valor numérico:")
    val x = readln().toInt()
    println("Ingrese otro valor numérico:")
    val y = readln().toInt()

    println("Sentencia if else:")
    if (false)
        println("If se cumplió")

    if (x == y)
        println("X es igual a Y")
    else
        println("X desigual a Y")

    if (x > y)
        println("X > Y")
    else if (x >= y) {
        print("X > Y")
        println(" o X = Y")
    } else println("No es ni mayor ni igual")

    println("Sentencia when:")
    println("Ingresa tu nombre para consultar tu salario:")
    val nombre = readln()
    when(nombre) {
        "Juan" -> println("$100.0 USD")
        "María" -> println("$110.0 USD")
        "Alberto" -> println("$210.0 USD")
        "Joy",
        "Guadalupe" -> println("$230.0 USD")
        "Alex" -> {
            println("$210.0 USD")
            println("$110.0 USD")
        }
        else -> println("50.0 USD")
    }
}