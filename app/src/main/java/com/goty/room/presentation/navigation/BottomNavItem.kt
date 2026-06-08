package com.goty.room.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.CodeOff
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey

sealed class BottomNavItem(val name: String, val route: NavKey, val icon: ImageVector) {

    object Home: BottomNavItem(
        name = "Home",
        route = Route.HomeScreen,
        icon = Icons.Default.Home
    )

    object Notaciones: BottomNavItem(
        name = "Notaciones",
        route = Route.NotacionesScreen(),
        icon = Icons.Default.AlternateEmail
    )

    object Codigo: BottomNavItem(
        name = "Code",
        route = Route.CodeScreen,
        icon = Icons.Default.Code
    )

    object Arquitectura: BottomNavItem(
        name = "Arquitectura",
        route = Route.ArquitecturaScreen,
        icon = Icons.Default.Construction
    )

    object Errores: BottomNavItem(
        name = "Errores",
        route = Route.ErrorScreen,
        icon = Icons.Default.Terminal
    )

}