/**
 * 1 bit = la unidad mas basica de un sistema informatico(0, 1)
 * 1 kb = 1024 bits = 2, 4, 8 , 16, 64, 128, 256, 512, 1024
 * 1 Mb = 1024 Kb
 * 1 Gb = 1024 Mb...
 * */

fun main() {
    println("Boolean:")// tipo boolean = 1 bit, es decir:
    val soymexicano: Boolean = true//1 = true, 0 = false
    print("¿Soy mexicano? ")
    println(soymexicano)

    println("Números enteros:")
    val paises: Int = 120 //-2,147,483,648 - 2,147,483,647
    print("Paises: ")
    println(paises)

    val milisegundos: Long = 21_474_836_471L //-9223372036854775807L - 9223372036854775807L
    print("Milisegundos: ")// Long.MAX_VALUE
    println(milisegundos)

    println("Números decimales:")
    val pesos: Float = 20.50f// 1.4E-45F - 3.4028235E38F
    print("Saldo: ")
    println(pesos)

    val diametrodelunar: Double = 2.56_666_666_666_666//4.9E-324 - 1.7976931348623157E308
    print("Diametro: ")
    println(diametrodelunar)

    println("Textos:")
    val letra1: Char = 'A'
    val letra2: Char = 'l'
    val letra3: Char = 'a'
    val letra4: Char = 'i'
    val letra5: Char = 'n'
    print(letra1)
    print(letra2)
    print(letra3)
    print(letra4)
    println(letra5)

    val nombrecompleto: String = "Alain"
    println(nombrecompleto)

    val casosespeciales: String = "La última letra es la \"n\" gracias a la \\ y no a \$letra1"
    println(casosespeciales)

    println("Concatenación:")
    val nombre = readln()//entrada de datos
    println("Hola " + nombre)
    println("Hola $nombre")

    println("Nulos:")
    var sobrenombre: String? = null
    sobrenombre = "Al"
    println("Longítud de sobrenombre: ${sobrenombre!!.length}")
    sobrenombre = null
    println("Longítud de sobrenombre: ${sobrenombre?.length}")
}