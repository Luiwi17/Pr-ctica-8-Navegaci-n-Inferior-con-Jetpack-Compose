package com.cursokotlin.barranavegacion2

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavegacionHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "inicio",
        modifier = modifier
    ) {
        composable("inicio") { PantallaInicio() }
        composable("buscar") { PantallaBuscar() }
        composable("perfil") { PantallaPerfil() }
    }
}