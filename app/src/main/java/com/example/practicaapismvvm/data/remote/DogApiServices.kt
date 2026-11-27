package com.example.practicaapismvvm.data.remote

import com.example.practicaapismvvm.data.remote.dto.DogFactDto
import com.example.practicaapismvvm.data.remote.dto.DogImageDto
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface DogFactApiService {
    @GET("api/")
    suspend fun obtenerDato(): DogFactDto
}

interface DogImageApiService {
    @GET("api/breeds/image/random")
    suspend fun obtenerImagen(): DogImageDto
}

object DogRetrofitProvider {
    val factApi: DogFactApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://dog-api.kinduff.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DogFactApiService::class.java)
    }

    val imageApi: DogImageApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://dog.ceo/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DogImageApiService::class.java)
    }
}