package com.example.practicaapismvvm.data.mapper

import com.example.practicaapismvvm.data.remote.dto.DogFactDto
import com.example.practicaapismvvm.data.remote.dto.DogImageDto
import com.example.practicaapismvvm.model.FichaCanina

fun mapearAFichaCanina(factDto: DogFactDto, imageDto: DogImageDto): FichaCanina {
    val dato = factDto.facts.firstOrNull() ?: "Los perros tienen un sentido del olfato increíble."
    return FichaCanina(
        datoCurioso = dato,
        imagenUrl = imageDto.message
    )
}