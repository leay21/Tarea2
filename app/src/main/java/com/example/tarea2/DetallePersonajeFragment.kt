package com.example.tarea2

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityOptionsCompat
import androidx.core.text.HtmlCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tarea2.databinding.FragmentDetallePersonajeBinding

class DetallePersonajeFragment : Fragment() {

    private var _binding: FragmentDetallePersonajeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetallePersonajeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Obtener el objeto Personaje de forma segura
        val personaje = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requireActivity().intent.getParcelableExtra("personaje", Personaje::class.java)
        } else {
            @Suppress("DEPRECATION")
            requireActivity().intent.getParcelableExtra("personaje")
        }

        personaje?.let {
            // --- LÓGICA DE FONDO DINÁMICO ---
            val isDark = ThemePreference.isDarkModeEnabled(requireContext())

            // 1. Construir el nombre base del fondo
            val baseName = it.nombre.replace(" ", "_").lowercase() + "_background"

            // 2. Añadir el sufijo '_dark' si el modo oscuro está activo
            val nombreFondoFinal = if (isDark) baseName + "_dark" else baseName

            // 3. Buscar el ID del recurso
            val fondoUnicoId = resources.getIdentifier(
                nombreFondoFinal,
                "drawable",
                requireContext().packageName
            )

            // 4. Aplicar el fondo o usar un color de reserva
            if (fondoUnicoId != 0) {
                binding.fragmentDetallePersonaje.setBackgroundResource(fondoUnicoId)
            } else {
                // Reserva: usa el color de fondo del tema cargado en la Activity
                binding.fragmentDetallePersonaje.setBackgroundColor(
                    if (isDark) resources.getColor(R.color.background_dark) else resources.getColor(R.color.background_light)
                )
            }
            // ------------------------------------------

            // Rellenar las vistas con los datos del personaje
            binding.nombrePersonajeDetalle.text = it.nombre
            binding.imagenPersonajeDetalle.setImageResource(it.imagenResId)

            // Justificar la biografía con HTML
            val biografiaHtml = "<p align=\"justify\">${it.biografia}</p>"
            binding.biografiaPersonaje.text = HtmlCompat.fromHtml(biografiaHtml, HtmlCompat.FROM_HTML_MODE_LEGACY)

            // Rellenar las vistas del Stand y configurar el clic
            binding.nombreStand.text = it.stand.nombre
            binding.imagenStandDetalle.setImageResource(it.stand.imagenResId)
            binding.imagenStandDetalle.setOnClickListener {
                val intent = Intent(context, DetalleStandActivity::class.java)
                intent.putExtra("stand", personaje.stand)
                startActivity(intent)
            }

            // Configurar el RecyclerView para la galería de fotos
            val adapterGaleria = GaleriaAdapter(it.galeriaFotos) { fotoResId, sharedView ->
                val intent = Intent(context, ImagenAmpliadaActivity::class.java)
                intent.putExtra("imagen_ampliada", fotoResId)

                val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                    requireActivity(),
                    sharedView,
                    sharedView.transitionName
                )
                startActivity(intent, options.toBundle())
            }
            binding.recyclerViewGaleria.adapter = adapterGaleria
            binding.recyclerViewGaleria.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
