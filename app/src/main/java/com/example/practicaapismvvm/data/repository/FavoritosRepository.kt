package com.example.practicaapismvvm.data.repository

import com.example.practicaapismvvm.data.local.FavoritoDao
import com.example.practicaapismvvm.data.mapper.aEntidadFavorito
import com.example.practicaapismvvm.data.mapper.aModelo
import com.example.practicaapismvvm.model.FichaCanina
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritosRepository(private val dao: FavoritoDao) {

    fun observarFavoritos(): Flow<List<FichaCanina>> =
        dao.observarFavoritos().map { entidades ->
            entidades.map { it.aModelo() }
        }

    fun observarUrls(): Flow<Set<String>> =
        dao.observarUrlsFavoritos().map { urls ->
            urls.toSet()
        }

    suspend fun agregar(ficha: FichaCanina) {
        dao.insertar(ficha.aEntidadFavorito())
    }

    suspend fun quitar(imagenUrl: String) {
        dao.eliminarPorUrl(imagenUrl)
    }
}