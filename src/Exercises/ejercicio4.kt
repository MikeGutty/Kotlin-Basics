package Exercises

fun main() {
    val correctPassword = "Java2024"
    var intentos = 0
    var intento: String

    do {
        print("Ingrese la contrasena: ")
        intento = readln()
        intentos++

        if (intento != correctPassword){
            println("contrasena incorrecta, intente nuevamente")
        }

    } while(intento != correctPassword)

    println("acseso concedido. intentos realizados $intentos")

}