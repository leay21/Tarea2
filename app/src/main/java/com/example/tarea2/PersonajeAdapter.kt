package com.example.tarea2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tarea2.databinding.ItemPersonajeBinding
import com.example.tarea2.Personaje

class PersonajeAdapter(
    private val personajes: List<Personaje>,
    private val onItemClicked: (Personaje) -> Unit // The name of the callback
) : RecyclerView.Adapter<PersonajeAdapter.PersonajeViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonajeViewHolder {
        val binding = ItemPersonajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PersonajeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PersonajeViewHolder, position: Int) {
        val personaje = personajes[position]
        holder.bind(personaje)
    }

    override fun getItemCount(): Int {
        return personajes.size
    }

    inner class PersonajeViewHolder(private val binding: ItemPersonajeBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val personaje = personajes[position]
                    onItemClicked(personaje) // Call the callback here
                }
            }
        }

        fun bind(personaje: Personaje) {
            binding.imageViewPersonaje.setImageResource(personaje.imagenResId)
            binding.textViewNombrePersonaje.text = personaje.nombre
        }
    }
}