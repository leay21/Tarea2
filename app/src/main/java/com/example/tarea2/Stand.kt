package com.example.tarea2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Stand(
    val nombre: String,
    val imagenResId: Int,
    val biografia: String,
    val estadisticas: Map<String, Int>, // Mapa para las estadísticas (Poder, Velocidad, etc.)
    val habilidades: List<String> // Lista de descripciones de las habilidades
) : Parcelable