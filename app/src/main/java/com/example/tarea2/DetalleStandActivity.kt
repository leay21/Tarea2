package com.example.tarea2

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tarea2.databinding.ActivityDetalleStandBinding

class DetalleStandActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleStandBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // APLICAR TEMA: Carga la preferencia guardada antes de crear la Activity
        ThemePreference.applyTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleStandBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener el objeto Stand del Intent
        val stand = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("stand", Stand::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("stand")
        }

        val bundle = Bundle()
        // Pasa el objeto 'stand' completo al bundle
        bundle.putParcelable("stand", stand)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerViewStand, DetalleStandFragment::class.java, bundle)
            .commit()
    }
}
