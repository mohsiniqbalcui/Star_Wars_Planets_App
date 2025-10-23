package com.example.starwarsplanetsapp.data.repository

import com.example.starwarsplanetsapp.data.api.StarWarsApiService
import com.example.starwarsplanetsapp.data.local.PlanetDao
import com.example.starwarsplanetsapp.data.model.Planet
import com.example.starwarsplanetsapp.data.model.PlanetResponse
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import retrofit2.Response

@RunWith(MockitoJUnitRunner::class)
class PlanetRepositoryTest {

    @Mock
    private lateinit var apiService: StarWarsApiService

    @Mock
    private lateinit var planetDao: PlanetDao

    private lateinit var repository: PlanetRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = PlanetRepository(apiService, planetDao)
    }

    @Test
    fun `getAllPlanets should return planets from dao`() = runTest {
        // Given
        val mockPlanets = listOf(
            Planet(
                name = "Tatooine",
                rotationPeriod = "23",
                orbitalPeriod = "304",
                diameter = "10465",
                climate = "Arid",
                gravity = "1 standard",
                terrain = "Desert",
                surfaceWater = "1",
                population = "200000",
                residents = emptyList(),
                films = emptyList(),
                created = "2014-12-09T13:50:49.641000Z",
                edited = "2014-12-20T20:58:18.411000Z",
                url = "https://swapi.dev/api/planets/1/"
            )
        )
        whenever(planetDao.getAllPlanets()).thenReturn(flowOf(mockPlanets))

        // When
        val result = repository.getAllPlanets()

        // Then
        // Verify that the flow is returned from dao
        assert(result == flowOf(mockPlanets))
    }

    @Test
    fun `searchPlanets should return search results from dao`() = runTest {
        // Given
        val searchQuery = "Tatooine"
        val mockSearchResults = listOf(
            Planet(
                name = "Tatooine",
                rotationPeriod = "23",
                orbitalPeriod = "304",
                diameter = "10465",
                climate = "Arid",
                gravity = "1 standard",
                terrain = "Desert",
                surfaceWater = "1",
                population = "200000",
                residents = emptyList(),
                films = emptyList(),
                created = "2014-12-09T13:50:49.641000Z",
                edited = "2014-12-20T20:58:18.411000Z",
                url = "https://swapi.dev/api/planets/1/"
            )
        )
        whenever(planetDao.searchPlanets(searchQuery)).thenReturn(flowOf(mockSearchResults))

        // When
        val result = repository.searchPlanets(searchQuery)

        // Then
        assert(result == flowOf(mockSearchResults))
    }

    @Test
    fun `refreshPlanets should call api and insert planets to dao`() = runTest {
        // Given
        val mockPlanets = listOf(
            Planet(
                name = "Tatooine",
                rotationPeriod = "23",
                orbitalPeriod = "304",
                diameter = "10465",
                climate = "Arid",
                gravity = "1 standard",
                terrain = "Desert",
                surfaceWater = "1",
                population = "200000",
                residents = emptyList(),
                films = emptyList(),
                created = "2014-12-09T13:50:49.641000Z",
                edited = "2014-12-20T20:58:18.411000Z",
                url = "https://swapi.dev/api/planets/1/"
            )
        )
        val mockResponse = Response.success(
            PlanetResponse(
                count = 1,
                next = null,
                previous = null,
                results = mockPlanets
            )
        )
        whenever(apiService.getPlanets()).thenReturn(mockResponse)

        // When
        repository.refreshPlanets()

        // Then
        verify(apiService).getPlanets()
        verify(planetDao).insertPlanets(mockPlanets)
    }
}
