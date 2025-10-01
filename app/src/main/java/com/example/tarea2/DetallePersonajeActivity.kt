package com.example.tarea2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tarea2.databinding.ActivityDetallePersonajeBinding

class DetallePersonajeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetallePersonajeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // APLICAR TEMA: Carga la preferencia guardada antes de crear la Activity
        ThemePreference.applyTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityDetallePersonajeBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}