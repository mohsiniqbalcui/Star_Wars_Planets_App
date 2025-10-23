package com.example.starwarsplanetsapp.data.repository

import com.example.starwarsplanetsapp.data.api.StarWarsApiService
import com.example.starwarsplanetsapp.data.local.PlanetDao
import com.example.starwarsplanetsapp.data.model.Planet
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlanetRepository @Inject constructor(
    private val apiService: StarWarsApiService,
    private val planetDao: PlanetDao
) {
    fun getAllPlanets(): Flow<List<Planet>> = planetDao.getAllPlanets()

    fun searchPlanets(query: String): Flow<List<Planet>> = planetDao.searchPlanets(query)

    suspend fun refreshPlanets() {
        try {
            val response = apiService.getPlanets()
            if (response.isSuccessful) {
                response.body()?.let { planetResponse ->
                    planetDao.insertPlanets(planetResponse.results)
                }
            }
        } catch (e: Exception) {
            // Handle error - for now, we'll just log it
            // In a real app, you might want to emit an error state
        }
    }

    suspend fun getPlanetByName(name: String): Planet? = planetDao.getPlanetByName(name)

    suspend fun getPlanetCount(): Int = planetDao.getPlanetCount()
}
