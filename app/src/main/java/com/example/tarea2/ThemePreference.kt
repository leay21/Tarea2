package com.example.tarea2

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences

object ThemePreference {
    private const val PREFS_NAME = "JojoAppPrefs"
    private const val KEY_DARK_MODE = "isDarkModeEnabled"

    // Función para leer la preferencia del tema. Por defecto es 'false' (Modo Claro).
    fun isDarkModeEnabled(context: Context): Boolean {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_DARK_MODE, false)
    }

    // Función para guardar la preferencia del tema.
    fun setDarkModeEnabled(context: Context, isDark: Boolean) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_DARK_MODE, isDark).apply()
    }

    // Función que aplica el tema antes de setContentView(). Debe llamarse en el onCreate()
    fun applyTheme(activity: Activity) {
        val themeId = if (isDarkModeEnabled(activity)) {
            R.style.Theme_Tarea2_Dark // Aplica el tema oscuro
        } else {
            R.style.Theme_Tarea2_Light // Aplica el tema claro
        }
        activity.setTheme(themeId)
    }
}