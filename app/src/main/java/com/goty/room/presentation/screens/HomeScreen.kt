package com.goty.room.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goty.room.presentation.components.home.ComponentItem
import com.goty.room.presentation.components.home.InfoCard

@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(Modifier.height(10.dp))
            // Header con degradado morado
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0xFF9D00FF), Color(0xFF6E00B3))
                        )
                    )
                    .padding(24.dp)
            ) {
                Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Text(
                        text = "¿Qué es Room?",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        item {
            // Card de información principal con estilo traslúcido
            InfoCard(
                text = "Room Database es una biblioteca de persistencia de datos que forma parte de Android Jetpack. En términos sencillos, es una capa o \"caparazón\" que se coloca encima de SQLite (la base de datos nativa de Android) para hacer que trabajar con ella sea muchísimo más fácil, seguro y eficiente. Antes de que existiera Room, los desarrolladores tenían que escribir mucho código repetitivo y consultas en texto plano para usar SQLite, lo que causaba muchos errores que solo se descubrían cuando la app ya se estaba ejecutando.",
            )
        }

        item {
            Text(
                text = "Componentes principales",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                color = Color(0xFFD0BCFF),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        item {
            // Lista de componentes en cards minimalistas
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ComponentItem(title = "Entity", description = "Representan las tablas de tu base de datos. Básicamente, defines una clase común de código (como Usuario o Producto) y Room la convierte automáticamente en una tabla.")
                ComponentItem(title = "DAO", description = "Son las interfaces donde defines qué quieres hacer con los datos (insertar, borrar, actualizar o consultar) usando funciones de código simples.")
                ComponentItem(title = "Database", description = "Es el punto de acceso principal que conecta tu aplicación con los datos guardados en el dispositivo.")
            }
        }

        item {
            SectionHeader("Dependencias para usar Room Database(libs.versions.toml)")
        }

        item {
            CodeBlock(
                lugar = "libraries",
                code = listOf(
                    "androidx-room-runtime = { group = \"androidx.room\", name = \"room-runtime\", version.ref = \"roomData\"}",
                    "androidx-room-compiler = { group = \"androidx.room\", name = \"room-compiler\", version.ref = \"roomData\"}",
                    "androidx-room-ktx = { group = \"androidx.room\", name = \"room-ktx\", version.ref = \"roomData\" }",
                )
            )
        }

        item {
            SectionHeader("Importancia de KSP")
        }

        item {
            KspCard()
        }

        item { Spacer(Modifier.height(20.dp)) }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        color = Color(0xFFD0BCFF),
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
fun CodeBlock(
    lugar: String,
    code: List<String>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF1E1E1E))
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Terminal, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text(lugar, color = Color.Gray, fontSize = 12.sp)
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.DarkGray)
        code.forEach {
            Text(
                text = styleDependencyCode(it),
                color = Color(0xFFCE9178), // Color tipo String en VS Code
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
                lineHeight = 18.sp
            )

            Spacer(Modifier.height(10.dp))
        }

    }
}

@Composable
fun KspCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0x11FFFFFF))
            .padding(16.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Code, contentDescription = null, tint = Color(0xFF9D00FF))
                Spacer(Modifier.width(8.dp))
                Text("¿Por qué KSP?", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "KSP (Kotlin Symbol Processing) es necesario para que Room genere el código de las bases de datos en tiempo de compilación. Es más rápido que el antiguo KAPT y está optimizado para Kotlin.",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )
            Spacer(Modifier.height(12.dp))
            CodeBlock(
                lugar = "plugins",
                code = listOf("ksp = { id = \"com.google.devtools.ksp\", version.ref = \"ksp\" }")
            )
        }
    }
}

// Función para resaltar el código
private fun styleDependencyCode(text: String): AnnotatedString {
    return buildAnnotatedString {
        val orange = Color(0xFFCE9178)
        val yellow = Color.Yellow
        val white = Color.White
        val green = Color(0xFF6A9955) // Un verde estilo VS Code para los strings

        // Tokens que deben ir en naranja según tu lista
        val orangeTokens = listOf(
            "androidx-room-runtime", "androidx-room-compiler", "androidx-room-ktx",
            "group", "name", "version.ref", "ksp", "id"
        )

        // Regex para identificar: strings entre comillas, llaves, o palabras clave
        val regex = Regex("""("[^"]*")|([{}])|([a-zA-Z0-9\-\.]+)|([=])""")
        var lastIndex = 0

        regex.findAll(text).forEach { match ->
            // Añadir el texto normal (espacios, =, etc) antes del match
            append(text.substring(lastIndex, match.range.first))

            val value = match.value
            when {
                // Strings -> Verdes
                value.startsWith("\"") -> withStyle(SpanStyle(color = green)) { append(value) }
                // Llaves -> Amarillas
                value == "{" || value == "}" -> withStyle(SpanStyle(color = yellow)) { append(value) }

                value == "=" -> withStyle(SpanStyle(color = white)) { append(value) }
                // Tus palabras clave -> Naranjas
                orangeTokens.contains(value) -> withStyle(SpanStyle(color = orange)) { append(value) }
                // El resto (como roomData) se queda con el color por defecto (blanco/gris)
                else -> append(value)
            }
            lastIndex = match.range.last + 1
        }
        append(text.substring(lastIndex))
    }
}