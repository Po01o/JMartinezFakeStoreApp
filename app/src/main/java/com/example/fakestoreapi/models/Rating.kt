package com.example.fakestoreapi.models

data class Rating(
    val rate : Double,
    val count : Int
)

val rating = listOf(Rating(10.0,5),
                        Rating(6.0, 7))