package com.example.practicaapismvvm.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favoritos")
data class FavoritoEntity(
    @PrimaryKey val imagenUrl: String,
    val datoCurioso: String,
    val agregadoEn: Long = System.currentTimeMillis()
)