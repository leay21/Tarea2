package com.example.tarea2 // Cambia esto por el nombre de tu paquete

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Personaje(
    val nombre: String,
    val imagenResId: Int,
    val biografia: String,
    val stand: Stand,
    val galeriaFotos: List<Int>
) : Parcelable