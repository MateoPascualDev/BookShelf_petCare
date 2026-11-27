package com.example.myapplication.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {
    @Serializable
    data object Login : Routes()
    @Serializable
    data class Home(val nombre: String) : Routes()
    @Serializable
    data class Mascotas(val nombre: String) : Routes()
    @Serializable
    data object Calendario : Routes()
    @Serializable
    data object Ajustes : Routes()
    @Serializable
    data object Anadir : Routes()
}