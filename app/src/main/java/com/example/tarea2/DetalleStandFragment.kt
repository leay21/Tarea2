package com.example.tarea2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.tarea2.databinding.FragmentDetalleStandBinding
import com.github.mikephil.charting.charts.RadarChart
import com.github.mikephil.charting.data.RadarData
import com.github.mikephil.charting.data.RadarDataSet
import com.github.mikephil.charting.data.RadarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import android.graphics.Color
import android.os.Build
import androidx.core.content.ContextCompat // Importa esta clase para manejo seguro de recursos
import com.example.tarea2.R

class DetalleStandFragment : Fragment() {

    private var _binding: FragmentDetalleStandBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleStandBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Obtener el objeto Stand de forma segura
        val stand = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelable("stand", Stand::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getParcelable("stand")
        }

        stand?.let {
            val isDark = ThemePreference.isDarkModeEnabled(requireContext())

            // --- APLICACIÓN DE COLOR ÚNICO AL TEXTO ---
            // 1. Obtener el color único
            val uniqueStandColor = getStandColor(it.nombre)

            // 2. Determinar el color del texto: único si es oscuro, negro si es claro
            val textColor = if (isDark) {
                uniqueStandColor
            } else {
                ContextCompat.getColor(requireContext(), R.color.text_primary_light)
            }

            // ---------------- LÓGICA DE FONDO DINÁMICO ---------------
            if (isDark) {
                binding.fragmentDetalleStand.setBackgroundColor(Color.BLACK)
            } else {
                val baseName = it.nombre.replace(" ", "_").lowercase() + "_background"
                val fondoUnicoId = resources.getIdentifier(
                    baseName,
                    "drawable",
                    requireContext().packageName
                )

                if (fondoUnicoId != 0) {
                    binding.fragmentDetalleStand.setBackgroundResource(fondoUnicoId)
                } else {
                    binding.fragmentDetalleStand.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.background_light))
                }
            }
            // ----------------------------------------------------------------

            // Rellenar vistas y aplicar el color dinámico
            binding.nombreStandGrande.text = it.nombre
            binding.nombreStandGrande.setTextColor(textColor)

            binding.imagenStandGrande.setImageResource(it.imagenResId)

            binding.standBiografia.text = it.biografia
            binding.standBiografia.setTextColor(textColor)

            // Configurar las habilidades del Stand
            binding.habilidadesTitulo.setTextColor(textColor)
            val habilidadesTexto = it.habilidades.joinToString(separator = "\n- ", prefix = "- ")
            binding.habilidadesStand.text = habilidadesTexto
            binding.habilidadesStand.setTextColor(textColor)

            // Configurar las estadísticas del Stand y pasar el color
            setupRadarChart(it.estadisticas, uniqueStandColor)
        }
    }
    private fun getStandColor(standName: String): Int {
        val colorId = when (standName) {
            "Hamon" -> R.color.hamon_color
            "Star Platinum" -> R.color.star_platinum_color
            "Hermit Purple" -> R.color.hermit_purple_color
            "Crazy Diamond" -> R.color.crazy_diamond_color
            "Golden Experience" -> R.color.golden_experience_color
            "Stone Free" -> R.color.stone_free_color
            else -> R.color.jojo_primary // Color base por defecto
        }
        return ContextCompat.getColor(requireContext(), colorId)
    }

    private fun setupRadarChart(standStats: Map<String, Int>, standTextColor: Int) {
        val radarChart = binding.radarChartStandStats

        val entries = ArrayList<RadarEntry>()
        val labels = ArrayList<String>()

        val categories = listOf("poder", "velocidad", "rango", "durabilidad", "precision", "potencial")

        for (category in categories) {
            val statValue = standStats[category]?.toFloat() ?: 0f
            entries.add(RadarEntry(statValue))
            labels.add(category.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() })
        }

        // Determinar el color de la gráfica y los ejes
        val chartColor = standTextColor // Usar el color único del Stand para la gráfica
        val labelColor = if (ThemePreference.isDarkModeEnabled(requireContext())) Color.WHITE else Color.BLACK

        val dataSet = RadarDataSet(entries, "Estadísticas del Stand")
        dataSet.color = chartColor
        dataSet.fillColor = chartColor
        dataSet.setDrawFilled(true)
        dataSet.fillAlpha = 180
        dataSet.lineWidth = 2f
        dataSet.setDrawHighlightIndicators(false)
        dataSet.isDrawHighlightCircleEnabled = false

        val data = RadarData(dataSet)
        data.setValueTextSize(8f)
        data.setDrawValues(false)

        radarChart.data = data
        radarChart.isHighlightPerTapEnabled = false
        radarChart.invalidate()

        // Configuración de los Ejes
        val xAxis = radarChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        xAxis.textSize = 12f
        xAxis.textColor = labelColor

        val yAxis = radarChart.yAxis
        yAxis.setLabelCount(5, false)
        yAxis.axisMinimum = 0f
        yAxis.axisMaximum = 5f
        yAxis.setDrawLabels(false)
        yAxis.textColor = labelColor
        yAxis.gridColor = Color.GRAY

        radarChart.webLineWidth = 1f
        radarChart.webColor = Color.GRAY
        radarChart.webLineWidthInner = 1f
        radarChart.webColorInner = Color.GRAY
        radarChart.description.isEnabled = false
        radarChart.legend.isEnabled = false
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
