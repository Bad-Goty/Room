package com.goty.room.presentation.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.Dp


@Composable
fun ArquitecturaScreen() {
    var selectComponent by remember { mutableStateOf("Sin Arquitectura") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(Modifier.height(10.dp))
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
                Text(
                    text = "Arquitectura",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        item {
            val components = listOf("Sin Arquitectura", "Con Arquitectura", "Hilt")
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0x1AFFFFFF)
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    components.forEach { arch ->
                        val isSelected = selectComponent == arch
                        val bgColor by animateColorAsState(if (isSelected) Color(0xFF9D00FF) else Color.Transparent)
                        val textColor by animateColorAsState(
                            if (isSelected) Color.White else Color.White.copy(
                                alpha = 0.6f
                            )
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(16.dp))
                                .background(bgColor)
                                .clickable { selectComponent = arch },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = arch.replace(" ", "\n"),
                                color = textColor,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                lineHeight = 14.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            AnimatedContent(
                targetState = selectComponent,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "archContent"
            ) { target ->
                Column {
                    when (target) {
                        "Sin Arquitectura" -> {
                            NoArchitectureVisual()
                            ExplanationCard(
                                title = "¿Cuándo usarla?",
                                description = "Es ideal únicamente cuando estás **aprendiendo las bases de Room**. Te permite entender cómo se conecta el DAO con la UI sin distracciones. No se recomienda para apps reales porque se vuelve imposible de testear y mantener.",
                                pros = listOf("Curva de aprendizaje mínima", "Ideal para prototipos rápidos"),
                                cons = listOf("Código espagueti", "Difícil de escalar")
                            )
                        }
                        "Con Arquitectura" -> {
                            WithArchitectureVisual()
                            ExplanationCard(
                                title = "¿Por qué es recomendable?",
                                description = "Separa la lógica de negocio de la UI. El **ViewModel** retiene los datos ante cambios de pantalla y el **Repository** centraliza el acceso a Room. Es el estándar para que una app sea profesional y crezca sin errores.",
                                pros = listOf("Fácil de testear", "Código organizado y limpio"),
                                cons = listOf("Requiere más archivos", "Curva de aprendizaje media")
                            )
                        }
                        "Hilt" -> {
                            HiltArchitectureVisual()
                            ExplanationCard(
                                title = "El estándar de la industria",
                                description = "Hilt gestiona automáticamente la creación de objetos (como la base de datos). Elimina el código repetitivo de configuración y permite que tus componentes estén **desacoplados**, lo que facilita enormemente las pruebas unitarias.",
                                pros = listOf("Elimina el Boilerplate", "Inyección automática de dependencias"),
                                cons = listOf("Configuración inicial compleja")
                            )
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(30.dp)) }
    }
}

@Composable
fun NoArchitectureVisual() {
    ArchitectureCard(
        title = "Estructura Monolítica",
        subtitle = "Todo el código está mezclado en la Activity."
    ) {
        FolderItem("app") {
            FolderItem("src") {
                FileItem("MainActivity.kt", "UI + Lógica + BD", Color(0xFFFF79EA))
                FolderItem("room") {
                    FileItem("AppDatabase.kt", "Database")
                    FileItem("UserDao.kt", "DAO")
                    FileItem("UserEntity.kt", "Entity")
                }
            }
        }
    }
}

@Composable
fun WithArchitectureVisual() {
    ArchitectureCard(
        title = "Clean Architecture + MVVM",
        subtitle = "Separación total de capas para facilitar pruebas y mantenimiento."
    ) {
        FolderItem("app") {
            FolderItem("src") {
                // CAPA DE DATOS
                FolderItem("data") {
                    FolderItem("local") {
                        FileItem("AppDatabase.kt", "Base de Datos")
                        FolderItem("dao") {
                            FileItem("UserDao.kt", "El DAO de Room")
                        }
                        FolderItem("entity") {
                            FileItem("UserEntity.kt", "Entidad de BD")
                        }
                    }
                    FolderItem("repository") {
                        FileItem("UserRepositoryImpl.kt", "Implementación del Repo")
                    }
                }

                // CAPA DE DOMINIO
                FolderItem("domain") {
                    FolderItem("model") {
                        FileItem("User.kt", "Modelo puro (UI)")
                    }
                    FolderItem("repository") {
                        FileItem("UserRepository.kt", "Interfaz (Contrato)")
                    }
                    FolderItem("usecase") {
                        FileItem("InsertUserUseCase.kt", "Lógica de negocio")
                        FileItem("GetAllUsersUseCase.kt", "Lógica de negocio")
                    }
                }

                // CAPA DE PRESENTACIÓN
                FolderItem("presentation") {
                    FolderItem("user_screen") {
                        FileItem("UserScreen.kt", "Vista (Compose)", Color(0xFFFF79EA))
                        FileItem("UserViewModel.kt", "Gestor de Estado")
                    }
                }
            }
        }
    }
}

@Composable
fun HiltArchitectureVisual() {
    ArchitectureCard(
        title = "Inyección de Dependencias con Hilt",
        subtitle = "Gestión automática del ciclo de vida de los componentes."
    ) {
        FolderItem("app") {
            FolderItem("src") {
                // CLASE APPLICATION
                FileItem(
                    "MyNotificationApp.kt",
                    "@HiltAndroidApp (Punto de entrada)",
                    Color(0xFFFF79EA)
                )

                // MÓDULOS DE DI
                FolderItem("di") {
                    FileItem("DatabaseModule.kt", "Provee Database y DAOs")
                    FileItem("RepositoryModule.kt", "Vincula interfaces con Impl")
                }

                // CAPA DE DATOS
                FolderItem("data") {
                    FolderItem("local") {
                        FileItem("AppDatabase.kt", "Database")
                        FolderItem("dao") { FileItem("UserDao.kt", "DAO") }
                    }
                    FolderItem("repository") {
                        FileItem("UserRepositoryImpl.kt", "Inyectado con @Inject")
                    }
                }

                // CAPA DE DOMINIO
                FolderItem("domain") {
                    FolderItem("usecase") {
                        FileItem("InsertUserUseCase.kt", "Recibe el Repo inyectado")
                    }
                }

                // CAPA DE PRESENTACIÓN
                FolderItem("presentation") {
                    FolderItem("user_screen") {
                        FileItem("UserScreen.kt", "UI")
                        FileItem("UserViewModel.kt", "@HiltViewModel (Inyecta UseCases)")
                    }
                }
            }
        }
    }
}


@Composable
fun ArchitectureCard(title: String, subtitle: String, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0x12FFFFFF))
            .padding(20.dp)
    ) {
        Text(title, color = Color(0xFFD0BCFF), fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(subtitle, color = Color.White.copy(alpha = 0.6f), fontSize = 14.sp)
        Spacer(Modifier.height(20.dp))
        content()
    }
}

@Composable
fun FolderItem(name: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.padding(start = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.Folder,
                null,
                tint = Color(0xFF9D00FF),
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
        Box(
            modifier = Modifier
                .padding(start = 9.dp)
                .leftBorder(1.dp, Color.White.copy(alpha = 0.2f))
        ) {
            Column(modifier = Modifier.padding(start = 12.dp, top = 4.dp, bottom = 4.dp)) {
                content()
            }
        }
    }
}

@Composable
fun FileItem(name: String, description: String, iconTint: Color = Color.White.copy(alpha = 0.5f)) {
    Row(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Description, null, tint = iconTint, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text(name, color = Color.White, fontSize = 14.sp)
            Text(description, color = Color.White.copy(alpha = 0.4f), fontSize = 11.sp)
        }
    }
}

@Composable
fun ExplanationCard(
    title: String,
    description: String,
    pros: List<String>,
    cons: List<String> = emptyList()
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0x11FFFFFF))
            .padding(16.dp)
    ) {
        Text(title, color = Color(0xFFD0BCFF), fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        Text(description, color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp, lineHeight = 20.sp)

        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) {
                Text("✓ Pros", color = Color(0xFF6A9955), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                pros.forEach { Text("• $it", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp) }
            }
            if (cons.isNotEmpty()) {
                Column(Modifier.weight(1f)) {
                    Text("✗ Contras", color = Color(0xFFCE9178), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    cons.forEach { Text("• $it", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp) }
                }
            }
        }
    }
}

private fun Modifier.leftBorder(width: Dp, color: Color) = drawBehind {
    drawLine(
        color = color,
        start = Offset(0f, 0f),
        end = Offset(0f, size.height),
        strokeWidth = width.toPx()
    )
}