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
fun DatabaseContent(
    codeContent: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Text(
            text = "3. Definir Database",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFD0BCFF),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        codeContent()

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "1. La Configuración de la Base de Datos",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        FeatureItem(
            title = "@Database(entities = [User::class], version = 1, exportSchema = false)",
            description = "Es la etiqueta del plano general. Le avisa a Room qué tablas debe crear (en este caso la clase 'User'), qué número de versión tiene la base de datos (vital para futuras actualizaciones) y 'exportSchema = false' evita que se genere un archivo de historial en tu proyecto, manteniendo el código más limpio."
        )

        FeatureItem(
            title = "abstract class AppDatabase : RoomDatabase()",
            description = "Define la clase principal de tu base de datos. Debe ser abstracta porque tú no programas la lógica interna; Room se encargará de heredar de ella y escribir todo el código real en segundo plano."
        )

        FeatureItem(
            title = "abstract fun userDao(): UserDao",
            description = "Es el puente de conexión. Expone tu interfaz DAO para que la aplicación pueda acceder a las funciones de insertar, actualizar o eliminar usuarios que definiste previamente."
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "2. El Patrón Singleton y el Hilo de Ejecución (Companion Object)",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        FeatureItem(
            title = "companion object { ... }",
            description = "Crea un bloque estático dentro de la clase. Todo lo que esté aquí adentro se puede invocar desde cualquier parte de la app sin necesidad de crear una copia o instancia nueva de la base de datos."
        )

        FeatureItem(
            title = "@Volatile private var INSTANCE: AppDatabase? = null",
            description = "Garantiza la seguridad entre hilos. '@Volatile' asegura que cualquier cambio que sufra la variable 'INSTANCE' sea visible inmediatamente para todos los hilos del procesador, evitando que dos partes de la app intenten leer datos desactualizados."
        )

        FeatureItem(
            title = "fun getDatabase(context: Context): AppDatabase",
            description = "Es la función pública que usarás en toda tu app para obtener la base de datos. Recibe el 'Context' del teléfono porque Room necesita acceder al almacenamiento del sistema operativo para guardar el archivo."
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "3. La Creación Segura de la Instancia",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        FeatureItem(
            title = "return INSTANCE ?: synchronized(this) { ... }",
            description = "Aplica el patrón Singleton con cerrojo de seguridad. El operador '?:' verifica si la base de datos ya existe para reutilizarla. Si no existe, 'synchronized(this)' bloquea el acceso temporalmente para que dos hilos no puedan crear dos bases de datos al mismo tiempo por error."
        )

        FeatureItem(
            title = "val instance = Room.databaseBuilder(...).build()",
            description = "Es el constructor real de Room. Toma el contexto de la aplicación, la clase abstracta 'AppDatabase' y le asigna el nombre físico 'app_database' al archivo que se guardará de forma interna y oculta en el almacenamiento del celular."
        )

        FeatureItem(
            title = "INSTANCE = instance \ninstance",
            description = "Guarda la base de datos recién creada en la variable compartida para que la próxima vez no se tenga que reconstruir todo desde cero, y finalmente la retorna para que la app pueda empezar a usarla de inmediato."
        )
    }
}