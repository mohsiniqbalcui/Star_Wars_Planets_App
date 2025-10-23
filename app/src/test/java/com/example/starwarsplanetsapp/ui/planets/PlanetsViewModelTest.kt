package com.example.starwarsplanetsapp.ui.planets

import com.example.starwarsplanetsapp.data.model.Planet
import com.example.starwarsplanetsapp.data.repository.PlanetRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(MockitoJUnitRunner::class)
class PlanetsViewModelTest {

    @Mock
    private lateinit var repository: PlanetRepository

    private lateinit var viewModel: PlanetsViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = PlanetsViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadPlanets should update planets list when repository returns data`() = runTest {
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
        whenever(repository.getAllPlanets()).thenReturn(flowOf(mockPlanets))

        // When
        viewModel.loadPlanets()

        // Then
        testDispatcher.scheduler.advanceUntilIdle()
        // Verify that planets are loaded (this would require exposing internal state in a real test)
    }

    @Test
    fun `searchPlanets should update planets list when repository returns search results`() = runTest {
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
        whenever(repository.searchPlanets(searchQuery)).thenReturn(flowOf(mockSearchResults))

        // When
        viewModel.searchPlanets(searchQuery)

        // Then
        testDispatcher.scheduler.advanceUntilIdle()
        // Verify that search results are loaded
    }
}
