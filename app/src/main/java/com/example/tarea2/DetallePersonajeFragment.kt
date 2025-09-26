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
import com.example.tarea2.Personaje
import com.example.tarea2.R
import com.example.tarea2.databinding.FragmentDetallePersonajeBinding
import com.example.tarea2.DetalleStandActivity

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
            // Lógica para establecer el fondo único del Fragmento
            val fondoUnicoId = when (it.nombre) {
                "Jonathan Joestar" -> R.drawable.jonathan_joestar_background
                "Joseph Joestar" -> R.drawable.joseph_joestar_background
                "Jotaro Kujo" -> R.drawable.jotaro_kujo_background
                "Josuke Higashikata" -> R.drawable.josuke_higashikata_background
                "Giorno Giovanna" -> R.drawable.giorno_giovanna_background
                "Jolyne Kujo" -> R.drawable.jolyne_kujo_background
                else -> R.drawable.fondo // Elige un fondo predeterminado
            }
            binding.fragmentDetallePersonaje.setBackgroundResource(fondoUnicoId)

            // Rellenar las vistas con los datos del personaje
            binding.nombrePersonajeDetalle.text = it.nombre
            binding.imagenPersonajeDetalle.setImageResource(it.imagenResId)
            binding.biografiaPersonaje.text = it.biografia
            binding.nombreStand.text = it.stand.nombre
            binding.imagenStandDetalle.setImageResource(it.stand.imagenResId)
            binding.imagenStandDetalle.setOnClickListener {
                val intent = Intent(context, DetalleStandActivity::class.java)
                // Pasa el objeto 'stand' completo
                intent.putExtra("stand", personaje.stand)
                startActivity(intent)
            }

            val adapterGaleria = GaleriaAdapter(it.galeriaFotos) { fotoResId, sharedView ->
                val intent = Intent(context, ImagenAmpliadaActivity::class.java)
                intent.putExtra("imagen_ampliada", fotoResId)

                // Opciones para la transición
                val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                    requireActivity(),
                    sharedView,
                    sharedView.transitionName // Usa el nombre de la transición
                )

                // Iniciar la actividad con la transición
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