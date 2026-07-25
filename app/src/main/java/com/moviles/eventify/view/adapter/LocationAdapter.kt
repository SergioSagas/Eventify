package com.moviles.eventify.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.moviles.eventify.databinding.ItemLocationBinding
import com.moviles.eventify.model.Ubication

class LocationAdapter(private val onLocationClick: (Ubication) -> Unit) : 
    RecyclerView.Adapter<LocationAdapter.ViewHolder>() {

    private var locations = listOf<Ubication>()

    fun updateData(newLocations: List<Ubication>) {
        this.locations = newLocations
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLocationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val location = locations[position]
        holder.bind(location)
    }

    override fun getItemCount() = locations.size

    inner class ViewHolder(private val binding: ItemLocationBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(location: Ubication) {
            binding.tvLocationName.text = location.name
            binding.tvLocationAddress.text = location.address
            // Aquí podrías usar Glide para la imagen si viene de URL
            // Glide.with(itemView).load(location.photo).into(binding.ivLocationImage)
            
            binding.root.setOnClickListener { onLocationClick(location) }
        }
    }
}
