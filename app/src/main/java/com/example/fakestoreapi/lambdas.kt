package com.example.fakestoreapi

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

//Callback: es una función que manda a llamar a otra función (Se pasa como parametros)
//hell callbacks

fun main() {
    val a = 1
    val b = 2
    val resultSum = suma(a, b)
    val resultRes = resta(a, b)

    println(resultSum)
    println(resultRes)

    //Se puede de ambas formas
    operacionNumeros(a, b, operacion = {a, b -> suma(a, b)})
    operacionNumeros(a, b) {
        a, b -> resta(a, b)
    }
}

//Función que reciba dos numeros y que regrese dos numeros
fun operacionNumeros(a: Int, b: Int, operacion: (Int, Int) -> Int) {
    println("El numero a vale: $a")
    println("El numero b vale: $b")
    val result = operacion(a, b)
    println(result)
}

fun suma(a: Int, b: Int): Int {
    return a + b
}

fun resta(a: Int, b: Int): Int {
    return a - b
}

@Composable
fun BookCard(onClick: () -> Unit) {
    Column (
        modifier = Modifier
            .clickable{
                onClick()
            }
    ){
        //BLA BLA BLA BLA
    }
}

@Composable
fun HomeScreen() {
    Column {
        BookCard(onClick = {
            println("Navegando a otro lugar")
        })
        BookCard {
            //Se puede de ambas formas
        }
    }
}

/*@Composable
fun MyCard(navController:NavController) {
    Row {
        MyCustomButton(navController)
        Text(text = "Hola")
    }
}

@Composable
fun MyCustomButton(navController:NavController) {
    Button(onClick = {navController.navigate}) {}
}*/
