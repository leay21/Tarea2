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

        //val stand = arguments?.getParcelable("stand", Stand::class.java)
        val stand = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelable("stand", Stand::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getParcelable("stand")
        }

        stand?.let {
            // Lógica para establecer el fondo único del Stand
            val fondoUnicoId = resources.getIdentifier(
                it.nombre.replace(" ", "_").lowercase() + "_background",
                "drawable",
                requireContext().packageName
            )
            binding.fragmentDetalleStand.setBackgroundResource(fondoUnicoId)

            binding.nombreStandGrande.text = it.nombre
            binding.imagenStandGrande.setImageResource(it.imagenResId)
            binding.standBiografia.text = it.biografia

            // Configurar las estadísticas del Stand
            setupRadarChart(it.estadisticas)

            // Configurar las habilidades del Stand
            val habilidadesTexto = it.habilidades.joinToString(separator = "\n- ", prefix = "- ")
            binding.habilidadesStand.text = habilidadesTexto
        }
    }

    private fun setupRadarChart(standStats: Map<String, Int>) {
        val radarChart = binding.radarChartStandStats

        val entries = ArrayList<RadarEntry>()
        val labels = ArrayList<String>()

        val categories = listOf("poder", "velocidad", "rango", "durabilidad", "precision", "potencial")

        for (category in categories) {
            val statValue = standStats[category]?.toFloat() ?: 0f
            entries.add(RadarEntry(statValue))
            labels.add(category.capitalize())
        }

        val dataSet = RadarDataSet(entries, "Estadísticas del Stand")
        dataSet.color = Color.MAGENTA
        dataSet.fillColor = Color.MAGENTA
        dataSet.setDrawFilled(true)
        dataSet.fillAlpha = 180
        dataSet.lineWidth = 2f
        dataSet.setDrawHighlightIndicators(false)
        dataSet.setDrawHighlightCircleEnabled(false)
        // Y agrega esta línea para deshabilitar el resaltado al tocar
        radarChart.isHighlightPerTapEnabled = false

        val data = RadarData(dataSet)
        data.setValueTextSize(8f)
        data.setDrawValues(false)

        radarChart.data = data
        radarChart.invalidate()

        val xAxis = radarChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        xAxis.textSize = 12f
        xAxis.textColor = Color.WHITE

        val yAxis = radarChart.yAxis
        yAxis.setLabelCount(5, false)
        yAxis.axisMinimum = 0f
        yAxis.axisMaximum = 5f
        yAxis.setDrawLabels(false)
        yAxis.textColor = Color.WHITE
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