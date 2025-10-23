package com.example.starwarsplanetsapp.ui.planetdetail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.starwarsplanetsapp.databinding.FragmentPlanetDetailBinding
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PlanetDetailFragment : Fragment() {

    private var _binding: FragmentPlanetDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PlanetDetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlanetDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        observeViewModel()
        
        val planetName = arguments?.getString("planetName")
        if (planetName != null) {
            viewModel.loadPlanet(planetName)
        }
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.planet.collect { planet ->
                planet?.let {
                    binding.planetName.text = it.name
                    binding.planetClimate.text = "Climate: ${it.climate}"
                    binding.planetTerrain.text = "Terrain: ${it.terrain}"
                    binding.planetDiameter.text = "${it.diameter} km"
                    binding.planetGravity.text = it.gravity
                    binding.planetSurfaceWater.text = "${it.surfaceWater}%"
                    binding.planetRotationPeriod.text = "${it.rotationPeriod} hours"
                    binding.planetOrbitalPeriod.text = "${it.orbitalPeriod} days"
                    binding.planetPopulation.text = it.population
                    
                    binding.toolbar.title = it.name
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                if (uiState.isLoading) {
                    // Show loading state if needed
                }
                
                uiState.error?.let { error ->
                    Snackbar.make(binding.root, error, Snackbar.LENGTH_LONG)
                        .setAction("Dismiss") { viewModel.clearError() }
                        .show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
