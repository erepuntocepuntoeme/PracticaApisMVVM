package com.example.practicaapismvvm.data.mapper

import com.example.practicaapismvvm.data.local.FavoritoEntity
import com.example.practicaapismvvm.model.FichaCanina

fun FavoritoEntity.aModelo(): FichaCanina {
    return FichaCanina(
        datoCurioso = datoCurioso,
        imagenUrl = imagenUrl
    )
}

fun FichaCanina.aEntidadFavorito(): FavoritoEntity {
    return FavoritoEntity(
        imagenUrl = imagenUrl,
        datoCurioso = datoCurioso
    )
}