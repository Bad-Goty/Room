package com.goty.room.presentation.viewmodels

import androidx.lifecycle.ViewModel
import com.goty.room.presentation.modals.AnnotationInfo
import com.goty.room.presentation.screens.AnnotationItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NotacionesViewModel : ViewModel() {

    // Cambiamos el mapa para que contenga objetos 'AnnotationInfo'
    private val roomAnnotations: Map<String, List<AnnotationInfo>> = mapOf(
        "Entity" to listOf(
            AnnotationInfo("@Entity", "Se coloca sobre una clase para indicarle a Room que debe transformarla en una tabla de la base de datos. Cada objeto de esta clase representará una columna en la tabla."),
            AnnotationInfo("@PrimaryKey", "Identifica un campo (variable) como la clave primaria de la tabla. Cada fila debe tener un valor único en este campo. Puede incluir el parámetro autoGenerate = true para que Room le asigne un número automático y secuencial (1, 2, 3...) a cada nuevo registro."),
            AnnotationInfo("@ColumnInfo", "Por defecto, Room usa el nombre de tu variable como el nombre de la columna en la base de datos. Si usas @ColumnInfo(name = \"nombre_personalizado\"), puedes cambiar el nombre de la columna en SQLite sin cambiar el nombre de la variable en tu código Kotlin/Java."),
            AnnotationInfo("@Ignore", "Le dice a Room que ignore por completo un campo específico de la clase. Ese campo existirá en tu código para la lógica de la app, pero no se creará una columna para él en la base de datos."),
            AnnotationInfo("@Embedded", "Permite \"incrustar\" los campos de un objeto dentro de otra tabla. Por ejemplo, si tu entidad Usuario tiene un objeto de tipo Direccion (con calle, ciudad, país), al usar @Embedded, Room creará las columnas de la dirección directamente dentro de la tabla del usuario.")

        ),
        "Dao" to listOf(
            AnnotationInfo("@Dao", "Se coloca sobre una interfaz o clase abstracta. Le indica a Room que ahí se definirán todos los métodos para interactuar con los datos (las consultas, inserciones, etc.)."),
            AnnotationInfo("@Insert", "Define una función para insertar/guardar uno o varios registros en la base de datos. Puedes configurar qué hacer en caso de conflicto (por ejemplo, si ya existe el ID) usando onConflict = OnConflictStrategy.REPLACE."),
            AnnotationInfo("@Update","Define una función para actualizar los datos de un registro ya existente. Room buscará el registro usando su clave primaria (@PrimaryKey) y modificará los campos que hayan cambiado."),
            AnnotationInfo("@Delete","Define una función para eliminar uno o varios registros específicos de la base de datos (también se basa en la clave primaria para saber qué borrar)."),
            AnnotationInfo("@Query","Es la anotación más potente. Te permite escribir consultas en lenguaje SQL personalizado (entre comillas). Se usa para operaciones de lectura (SELECT) complejas, filtrados específicos, o para borrar/actualizar registros de forma masiva (por ejemplo, borrar todos los usuarios que no han iniciado sesión)."),
        ),
        "Database" to listOf(
            AnnotationInfo("@Database", "Define la clase principal que actúa como el punto de acceso a la base de datos SQLite. En sus parámetros debes especificar qué entidades (tablas) incluye la base de datos y el número de versión de la misma.")
        )
    )



    // Ahora el StateFlow maneja una lista de nuestro nuevo objeto
    private val _listaNotaciones = MutableStateFlow<List<AnnotationInfo>>(emptyList())
    val listaNotaciones: StateFlow<List<AnnotationInfo>> = _listaNotaciones.asStateFlow()

    init {
        seleccionarComponente("Entity")
    }

    fun seleccionarComponente(componente: String) {
        val anotacionesSeleccionadas = roomAnnotations[componente] ?: emptyList()
        _listaNotaciones.value = anotacionesSeleccionadas
    }
}