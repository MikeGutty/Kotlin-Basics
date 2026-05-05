fun main(){
    println("Estructuras de datos")
    println("Listas inmutables")
    val listadiashabiles: List<String>
    listadiashabiles = listOf("Lunes", "Martes", "Miercoles", "Jueves", "Viernes")
    println("Lista de solo lectura:\n$listadiashabiles")
    println("Día en la posición 1 = ${listadiashabiles[1]}")

    val listaamigos: MutableList<String>
    listaamigos = mutableListOf("Ricardo", "Magdalena", "Arturo", "Laura")
    println("Mis amigos son: $listaamigos")
    listaamigos.add("Juan")
    println("Mis amigos son: $listaamigos")
    listaamigos.remove("Ricardo")
    println("Mis amigos son: $listaamigos")
    listaamigos.removeAt(0)
    println("Mis amigos son: $listaamigos")
    //listaamigos.set(2, "Juan Gabriel")
    listaamigos[2] = "Juan Gabriel"
    println("Mis amigos son: $listaamigos")

    val mapinventario = mutableMapOf<String, Int>()
    mapinventario["T1"] = 13//Tuercas
    mapinventario["M2"] = 4//Martillos
    mapinventario["T2"] = 54//Tablas
    println("Inventario: $mapinventario")
    mapinventario.remove("T2")
    println("Inventario: $mapinventario")
    println(mapinventario.keys)
    println(mapinventario.values)

    println("Transformaciones:")
    val precios = listOf(10, 20, 5)
    println("Impuestos: ${precios.map { it * .16 }}")

    val bebidas = listOf("Soda", "Cerveza", "Agua")
    println("Menú: ${bebidas zip precios}")

    val numeros = listOf(listOf(1, 2 ,3), listOf(4, 5, 6), listOf(7, 8 ,9))
    println(numeros)
    println(numeros.flatten())

    println("Filtros:")
    val herramientas = listOf("Tuercas", "Martillo", "Tablas de 1x1")
    println(herramientas.filter { it.length <= 8 })
    println(herramientas.filter { it.contains("s") })
    println("Indice de Martillo = ${herramientas.indexOf("Martillo")}")

    println("Ordenamiento:")
    println(listadiashabiles)
    println("Reverso: ${listadiashabiles.reversed()}")
    println("Ordenado: ${listadiashabiles.sorted()}")
    println("Ordenado por: ${listadiashabiles.sortedBy { it.length }.reversed()}")
}