package com.example.fakestoreapi

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main(){
    //hilo: Espacio donde se puede correr un programa
    println("Inicio en hilo: ${Thread.currentThread().name}")
    println("Hola")

    println("Hola2")

    //Corrutinas: Necesitan ejecutarse en un espacio, un Scope

    //saludoAsyncrono() //No se pueden funciones asincronas dentro de un main

    /*runBlocking {
        //Solo usar runBlocking para pruebas, porque en aplicaciones detendra la UI
        saludoAsyncrono()
    }*/

    //cAsync()
    cWithContext()

    println("Fin en hilo: ${Thread.currentThread().name}")
}

fun myGlobal() {
    GlobalScope.launch {
        //En la aplicación se tienen diferentes espacios
        saludoAsyncrono()
    }
}
//Suspend fun
suspend fun saludoAsyncrono(){
    println("Hola")
    delay(2000) //Se puede usar dentro de funciones asincronas
    println("Termine de saludar")
}
//dispatcher: Es donde ejecutamos la corrutina
//Los hilos son los edificios y las corrutinas los trabajadores
//Edificio 1: UI
//Edificio 2: hilos
fun cAsync() {
    runBlocking {
        val result = async(Dispatchers.Main) {
            println("Consultando datos de una API")
            delay(5000)
            println("Resultados traidos")
            "Datos"
        }
        println("El resultado es: ${result.await()}")
    }
}

fun cWithContext() {
    runBlocking {
        val result = withContext(Dispatchers.IO) {
            println("WithContext en hilo: ${Thread.currentThread().name}")
            println("Consultando info de API")
            delay(2000)
            println("Datos obtenidos")
            "{age : 17}"
        }
        println("El resultado es: $result")
    }
}