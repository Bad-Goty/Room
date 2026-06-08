package com.goty.room.presentation.components.code

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goty.room.presentation.components.FeatureItem

@Composable
fun DaoContent(
    codeContent: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Text(
            text = "2. Definir el DAO (Data Access Object)",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFD0BCFF),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Bloque de código con la interfaz UserDao
        codeContent()

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Características principales:",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Lista visual de características mejorada
        FeatureItem(
            title = "@Dao",
            description = "Es el 'puente' entre tu código y la base de datos. Room genera automáticamente la implementación de estas interfaces."
        )
        FeatureItem(
            title = "Consultas inteligentes (@Query)",
            description = "Permite escribir SQL puro. Room lo valida en tiempo de compilación; si escribes mal el nombre de una tabla, la app no compilará."
        )
        FeatureItem(
            title = "Operaciones CRUD",
            description = "@Insert, @Update y @Delete gestionan los objetos sin necesidad de SQL manual, basándose siempre en la clave primaria."
        )
        FeatureItem(
            title = "Corrutinas (suspend)",
            description = "Las operaciones de BD son pesadas. Usar 'suspend' garantiza que se ejecuten en hilos secundarios sin bloquear la pantalla."
        )
        FeatureItem(
            title = "Arquitectura Reactiva (Flow)",
            description = "Al retornar un Flow, la UI se actualiza en tiempo real cada vez que los datos de la tabla cambian."
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

