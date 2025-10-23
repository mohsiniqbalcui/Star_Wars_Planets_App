package com.example.starwarsplanetsapp.data.local

import androidx.room.*
import com.example.starwarsplanetsapp.data.model.Planet
import kotlinx.coroutines.flow.Flow

@Dao
interface PlanetDao {
    @Query("SELECT * FROM planets ORDER BY name ASC")
    fun getAllPlanets(): Flow<List<Planet>>

    @Query("SELECT * FROM planets WHERE name LIKE '%' || :searchQuery || '%' ORDER BY name ASC")
    fun searchPlanets(searchQuery: String): Flow<List<Planet>>

    @Query("SELECT * FROM planets WHERE name = :name")
    suspend fun getPlanetByName(name: String): Planet?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanets(planets: List<Planet>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanet(planet: Planet)

    @Query("DELETE FROM planets")
    suspend fun deleteAllPlanets()

    @Query("SELECT COUNT(*) FROM planets")
    suspend fun getPlanetCount(): Int
}
