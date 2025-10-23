package com.example.starwarsplanetsapp.ui.planets

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.starwarsplanetsapp.data.model.Planet
import com.example.starwarsplanetsapp.databinding.ItemPlanetBinding

class PlanetsAdapter(
    private val onPlanetClick: (Planet) -> Unit
) : ListAdapter<Planet, PlanetsAdapter.PlanetViewHolder>(PlanetDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlanetViewHolder {
        val binding = ItemPlanetBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PlanetViewHolder(binding, onPlanetClick)
    }

    override fun onBindViewHolder(holder: PlanetViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PlanetViewHolder(
        private val binding: ItemPlanetBinding,
        private val onPlanetClick: (Planet) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(planet: Planet) {
            binding.planet = planet
            binding.root.setOnClickListener {
                onPlanetClick(planet)
            }
            binding.executePendingBindings()
        }
    }

    class PlanetDiffCallback : DiffUtil.ItemCallback<Planet>() {
        override fun areItemsTheSame(oldItem: Planet, newItem: Planet): Boolean {
            return oldItem.name == newItem.name
        }

        override fun areContentsTheSame(oldItem: Planet, newItem: Planet): Boolean {
            return oldItem == newItem
        }
    }
}
