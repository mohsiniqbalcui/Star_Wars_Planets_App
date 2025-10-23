package com.example.starwarsplanetsapp.data.api

import com.example.starwarsplanetsapp.data.model.PlanetResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface StarWarsApiService {
    @GET("planets/")
    suspend fun getPlanets(
        @Query("page") page: Int = 1,
        @Query("search") search: String? = null
    ): Response<PlanetResponse>
}
