package Exercises

fun main(){
    print("Ingrese un numero: ")
    val num = readln().toInt()
    var par = 0
    var impar = 0

    for (i in 1..10) {
        var res = num*i
        println("$num x $i = $res")

        if (res % 2 == 0) {
            par++
        } else {
            impar++
        }
    }
    print("Resultado pares: $par | Resultado impares: $impar")
}
