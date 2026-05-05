fun main() {
    println("Throw:")
    val ex = "Lucy"
    val nombre = readln()
    try {
        if (nombre == ex) {
            throw Exception("La que no debe ser nombrada :(")
        } else {
            println("Claro que recuerdo a $nombre :)")
        }
    } catch (e: Exception) {
        println(e)
    } finally {
        println("Que bueno que ya se fue el amigo incomodo...")
    }

    println("Try, catch y finally")
    println("Mi programa continua...")
}