package com.example.practicaapismvvm.data.remote.dto

data class DogFactDto(
    val facts: List<String> = emptyList()
)

data class DogImageDto(
    val message: String = "",
    val status: String = ""
)