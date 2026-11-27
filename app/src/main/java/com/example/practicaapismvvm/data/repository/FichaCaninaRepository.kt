package com.example.practicaapismvvm.data.repository

import com.example.practicaapismvvm.data.mapper.mapearAFichaCanina
import com.example.practicaapismvvm.data.remote.DogFactApiService
import com.example.practicaapismvvm.data.remote.DogImageApiService
import com.example.practicaapismvvm.data.remote.DogRetrofitProvider
import com.example.practicaapismvvm.model.FichaCanina
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class FichaCaninaRepository(
    private val factApi: DogFactApiService = DogRetrofitProvider.factApi,
    private val imageApi: DogImageApiService = DogRetrofitProvider.imageApi
) {
    suspend fun obtenerFichaCanina(): FichaCanina = coroutineScope {
        val factDeferred = async { factApi.obtenerDato() }
        val imageDeferred = async { imageApi.obtenerImagen() }

        mapearAFichaCanina(
            factDto = factDeferred.await(),
            imageDto = imageDeferred.await()
        )
    }
}