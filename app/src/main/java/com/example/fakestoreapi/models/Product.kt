package com.example.fakestoreapi.models

data class Product(
    val id : Int,
    val title : String,
    val price : Double,
    val description : String,
    val category : String,
    val image : String,
    val rating : Rating
)

val products = listOf(Product(0, "producto1", 15.0, "Un producto", "categoria", "", rating[0]),
    Product(1, "producto2", 30.0, "Un producto", "categoria", "", rating[2]))