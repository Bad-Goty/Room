package com.goty.room.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object HomeScreen : Route

    @Serializable
    data class NotacionesScreen(
        val component: String = "Entity",
        val targetAnnotation: String? = null
    ) : Route
    
    @Serializable
    data object CodeScreen : Route
    
    @Serializable
    data object ArquitecturaScreen : Route
    
    @Serializable
    data object ErrorScreen : Route
}
