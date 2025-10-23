package com.example.starwarsplanetsapp.ui.planets

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.starwarsplanetsapp.R
import com.example.starwarsplanetsapp.databinding.FragmentPlanetsBinding
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PlanetsFragment : Fragment() {

    private var _binding: FragmentPlanetsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PlanetsViewModel by viewModels()
    private lateinit var planetsAdapter: PlanetsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlanetsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        setupRefreshButton()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        planetsAdapter = PlanetsAdapter { planet ->
            // Navigate to planet detail
            val action = PlanetsFragmentDirections.actionPlanetsFragmentToPlanetDetailFragment(planet.name)
            findNavController().navigate(action)
        }

        binding.planetsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = planetsAdapter
        }
    }

    private fun setupSearch() {
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.searchPlanets(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupRefreshButton() {
        binding.refreshFab.setOnClickListener {
            viewModel.loadPlanets()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.planets.collect { planets ->
                planetsAdapter.submitList(planets)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { uiState ->
                binding.loadingLayout.visibility = if (uiState.isLoading) View.VISIBLE else View.GONE
                binding.emptyStateLayout.visibility = if (uiState.isEmpty && !uiState.isLoading) View.VISIBLE else View.GONE
                binding.planetsRecyclerView.visibility = if (!uiState.isEmpty && !uiState.isLoading) View.VISIBLE else View.GONE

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
