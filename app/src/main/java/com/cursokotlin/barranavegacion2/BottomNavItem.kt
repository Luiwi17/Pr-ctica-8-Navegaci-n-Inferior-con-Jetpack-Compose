package com.cursokotlin.barranavegacion2

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val titulo: String,
    val ruta: String,
    val icono: ImageVector
)

val itemsBarra = listOf(
    BottomNavItem("Inicio", "inicio", Icons.Filled.Home),
    BottomNavItem("Buscar", "buscar", Icons.Filled.Search),
    BottomNavItem("Perfil", "perfil", Icons.Filled.Person)
)