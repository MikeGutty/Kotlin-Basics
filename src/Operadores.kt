fun main() {
    println("Operador Elvis:")
    var version: Int? = 3
    version = null
    println("La versión actual es: ${version ?: 5}")

    println("Operadores matemáticos:")
    println("Ingrese un valor numérico:")
    val x = readln()
    println("Ingrese otro valor numérico:")
    val y = readln()
    println("x + y = ${x.toInt() + y.toInt()}")
    println("x - y = ${x.toInt() - y.toInt()}")
    println("x * y = ${x.toInt() * y.toInt()}")
    println("x / y = ${x.toInt() / y.toInt()}")
    println("x % y = ${x.toInt() % y.toInt()}")

    var numX = x.toInt()
    var numY = y.toInt()
    numX++//numX = numX + 1
    println("(x++) x + 1 = $numX")
    numY--//numY = numY - 1
    println("(y--) y - 1 = $numY")

    numX += 11
    println("(x+=) x + 11 = $numX")
    numX /= 2// numX = numX / 2
    println("(x/=) x / 2 = $numX")

    println("Operadores de igualdad:")
    val esigual: Boolean = (3 == 3)//true //(2 == 4)//false
    val noesigual = (2 != 4)//true
    println(esigual)
    println(noesigual)

    println("Operadores lógicos:")
    val or = (1==1 || 1==5)//true
    /** OR
     * true o true = true
     * true o false = true
     * false o true = true
     * false o false = false
     * */
    println("Or: $or")

    val and = (1==1 && 1==5)//false
    /** AND
     * true y true = true
     * true y false = false
     * false y true = false
     * false y false = false
     * */
    println("And: $and")

    println("Operadores comparativos:")
    val mayorque = (7 > 3)//true
    val menorque = (1 < 3)//true
    println("Mayor que: $mayorque")
    println("Menor que: $menorque")

    val mayoroigualque = (7 >= 7)//true
    val menoroigualque = (3 <= 3)//true
    println("Mayor o igual que: $mayoroigualque")
    println("Menor o igual que: $menoroigualque")

}