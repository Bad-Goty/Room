package com.goty.room.presentation.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.goty.room.presentation.components.scaffold.MyScaffold
import com.goty.room.presentation.screens.ArquitecturaScreen
import com.goty.room.presentation.screens.CodeScreen
import com.goty.room.presentation.screens.ErrorScreen
import com.goty.room.presentation.screens.HomeScreen
import com.goty.room.presentation.screens.NotacionesScreen


@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Route.HomeScreen)

    // Definimos una función de navegación común para reutilizar la lógica
    val navigateTo: (NavKey) -> Unit = { route ->
        if (backStack.lastOrNull() != route) {
            if (route is Route.HomeScreen) {
                while (backStack.size > 1) backStack.removeLastOrNull()
            } else {
                if (backStack.size > 1) backStack.removeLastOrNull()
                backStack.add(route)
            }
        }
    }

    MyScaffold(
        currentRoute = backStack.lastOrNull(),
        onNavigate = { route ->
            // Solo navegamos si no estamos ya en esa ruta
            if (backStack.lastOrNull() != route) {

                if (route == Route.HomeScreen) {
                    // 1. Si el destino es Home, limpiamos TODA la pila hasta dejar solo la raíz
                    while (backStack.size > 1) {
                        backStack.removeLastOrNull()
                    }
                } else {
                    // 2. Si vamos a cualquier otra pestaña (Code, Error, etc.):
                    // Si ya hay algo encima de Home, lo quitamos antes de añadir la nueva
                    // Esto evita que se acumulen: [Home, Code] -> [Home, Error]
                    if (backStack.size > 1) {
                        backStack.removeLastOrNull()
                    }
                    backStack.add(route)
                }
            }
        },
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = {
                // Seguridad: Nunca permitimos que el backstack se quede vacío
                if (backStack.size > 1) {
                    backStack.removeLastOrNull()
                }
            },
            entryProvider = entryProvider {
                entry<Route.HomeScreen> {
                    HomeScreen()
                }

                entry<Route.NotacionesScreen> { route ->
                    NotacionesScreen(
                        initialComponent = route.component,
                        targetAnnotation = route.targetAnnotation // Pasamos el parámetro aquí
                    )
                }

                entry<Route.CodeScreen> {
                    CodeScreen(onNavigate = navigateTo)
                }

                entry<Route.ArquitecturaScreen> {
                    ArquitecturaScreen()
                }

                entry<Route.ErrorScreen> {
                    ErrorScreen()
                 }

            }
        )
    }
}