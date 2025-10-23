package com.example.starwarsplanetsapp.ui.planets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsplanetsapp.data.model.Planet
import com.example.starwarsplanetsapp.data.repository.PlanetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlanetsViewModel @Inject constructor(
    private val repository: PlanetRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlanetsUiState())
    val uiState: StateFlow<PlanetsUiState> = _uiState.asStateFlow()

    private val _planets = MutableStateFlow<List<Planet>>(emptyList())
    val planets: StateFlow<List<Planet>> = _planets.asStateFlow()

    init {
        loadPlanets()
    }

    fun loadPlanets() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                repository.refreshPlanets()
                repository.getAllPlanets().collect { planetList ->
                    _planets.value = planetList
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isEmpty = planetList.isEmpty()
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun searchPlanets(query: String) {
        if (query.isBlank()) {
            loadPlanets()
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                repository.searchPlanets(query).collect { planetList ->
                    _planets.value = planetList
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isEmpty = planetList.isEmpty()
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Search failed"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class PlanetsUiState(
    val isLoading: Boolean = false,
    val isEmpty: Boolean = false,
    val error: String? = null
)
