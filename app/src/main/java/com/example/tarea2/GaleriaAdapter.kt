package com.example.tarea2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tarea2.databinding.ItemGaleriaBinding

class GaleriaAdapter(
    private val fotos: List<Int>,
    private val onItemClick: (Int, View) -> Unit
) : RecyclerView.Adapter<GaleriaAdapter.GaleriaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GaleriaViewHolder {
        val binding = ItemGaleriaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GaleriaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GaleriaViewHolder, position: Int) {
        holder.bind(fotos[position])
    }

    override fun getItemCount(): Int = fotos.size

    inner class GaleriaViewHolder(private val binding: ItemGaleriaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(fotos[position], binding.imageViewGaleria)
                }
            }
        }

        fun bind(fotoResId: Int) {
            binding.imageViewGaleria.setImageResource(fotoResId)
        }
    }
}