package com.goty.room.presentation.components.code

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goty.room.presentation.components.FeatureItem

@Composable
fun EntityContent(
    codeContent: @Composable () -> Unit,
) {
    // Eliminamos .fillMaxSize() para evitar que rompa el LazyColumn.
    // Usamos .wrapContentHeight() para que ocupe solo el espacio que necesita.
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Text(
            text = "1. Definir la Entidad",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFD0BCFF),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Aquí se renderiza el cuadro de código con la data class User
        codeContent()

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Explicación:",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(8.dp))


        FeatureItem(
            title = "@Entity",
            description = "Representa una tabla dentro de tu base de datos SQLite. Cada variable de la clase se convertirá automáticamente en una columna."
        )

        FeatureItem(
            title = "@PrimaryKey(autoGenerate = true)",
            description = "Define el identificador único de cada registro y le ordena a Room que genere los números (1, 2, 3...) de forma automática."
        )

        FeatureItem(
            title = "El parámetro 'tableName'",
            description = "Te permite renombrar la tabla en la base de datos para mantener un estándar limpio (ej. 'user_table')."
        )

    }
}