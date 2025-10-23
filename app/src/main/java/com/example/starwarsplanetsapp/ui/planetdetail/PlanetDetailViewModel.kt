package com.example.starwarsplanetsapp.ui.planetdetail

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
class PlanetDetailViewModel @Inject constructor(
    private val repository: PlanetRepository
) : ViewModel() {

    private val _planet = MutableStateFlow<Planet?>(null)
    val planet: StateFlow<Planet?> = _planet.asStateFlow()

    private val _uiState = MutableStateFlow(PlanetDetailUiState())
    val uiState: StateFlow<PlanetDetailUiState> = _uiState.asStateFlow()

    fun loadPlanet(planetName: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                val planet = repository.getPlanetByName(planetName)
                _planet.value = planet
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load planet details"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class PlanetDetailUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)
