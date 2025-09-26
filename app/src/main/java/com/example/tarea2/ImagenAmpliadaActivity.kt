package com.example.tarea2

import android.os.Bundle
import android.view.Window
import androidx.appcompat.app.AppCompatActivity
import com.example.tarea2.databinding.ActivityImagenAmpliadaBinding

class ImagenAmpliadaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImagenAmpliadaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        window.requestFeature(Window.FEATURE_CONTENT_TRANSITIONS)
        super.onCreate(savedInstanceState)
        binding = ActivityImagenAmpliadaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener la ID de la imagen del Intent
        val fotoResId = intent.getIntExtra("imagen_ampliada", 0)

        // Si la ID es válida, mostrar la imagen
        if (fotoResId != 0) {
            binding.imagenAmpliada.setImageResource(fotoResId)
        }
    }
}