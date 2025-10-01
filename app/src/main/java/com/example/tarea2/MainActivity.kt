package com.example.tarea2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tarea2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}