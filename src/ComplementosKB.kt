package com.cursosant.kotlinbasics

/**
 * Project: Kotlin Basics
 * From: com.cursosant.kotlinbasics
 * Created by: Alain Nicolás Tello
 * On: 21/03/25 at 08:46
 * All rights reserved 2025.
 *
 * All my Udemy Courses:
 * https://www.udemy.com/user/alain-nicolas-tello/
 * And Frogames formación:
 * https://cursos.frogamesformacion.com/pages/instructor-alain-nicolas
 *
 * Coupons on my Website:
 * www.alainnicolastello.com
 */
val global = 8
// Variable que se declara como no nula y se inicializara mas tarde
lateinit var texto: String
// Variable se inicializa solo cuando se usa por primera vez
val lazytime: Long by lazy { time() }

fun time() = System.currentTimeMillis()

fun main(){
    println("Tiempo inicial: ${time()}")

    tema("Variables locales vs globales")
    val local = 5
    //val global = 6
    println("Local: $local")
    println("Global: $global")
    //println("local(): ${local()}")

    tema("Constantes")
    println(Constantes.fechanacimiento)
    val x = readln().toInt()
    println(x * 2)

    tema("Lateinit")
    println("Ingresa un texto: ")
    texto = readln()
    println("local(): ${local()}")

    tema("Lazy")
    println("Tiempo perezoso: $lazytime")
}

fun local() {
    val local = 4
    //println(local)
    //println(global)
    texto = "- $texto -"
    println(texto)
}

fun tema(texto: String) {
    println("\n${Constantes.SEPARADOR} $texto ${Constantes.SEPARADOR}")
}