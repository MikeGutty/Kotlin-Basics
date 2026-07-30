package Practice

fun main(){
    val numeros = listOf<Int>(10,20,30,40,50)
    var mayor = numeros[0]
    var menor = numeros[0]
    var suma = 0
    var promedio = 0
    var pares = 0
    var impares = 0

    numeros.forEach {
        if (it > mayor) {
            mayor = it
        }

        if (it < menor) {
            menor = it
        }
        // suma = suma + it
        suma += it

        if (it % 2 == 0) {
            // pares = pares + 1
            pares++
        } else {
            impares++
        }
    }
    promedio = suma / numeros.size
    println("El mayor es $mayor")
    println("El menor es $menor")
    println("La suma es $suma")
    println("El promedio es $promedio")
    println("La cantidad de pares son $pares")
    println("La cantidad de impares son $impares")
}