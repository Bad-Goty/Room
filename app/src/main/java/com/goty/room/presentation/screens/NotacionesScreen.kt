package com.goty.room.presentation.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.goty.room.presentation.components.home.InfoCard
import com.goty.room.presentation.viewmodels.NotacionesViewModel


@Composable
fun NotacionesScreen(
    initialComponent: String = "Entity",
    targetAnnotation: String? = null,
    viewModel: NotacionesViewModel = viewModel()
) {
    val lista by viewModel.listaNotaciones.collectAsStateWithLifecycle()
    var selectComponent by remember(initialComponent) { mutableStateOf(initialComponent) }

    // 1. Creamos el estado de la lista para controlar el scroll
    val scrollState = rememberLazyListState()

    LaunchedEffect(initialComponent) {
        viewModel.seleccionarComponente(initialComponent)
        selectComponent = initialComponent
    }

    // 2. Efecto para hacer scroll automático cuando la lista cambia y tenemos un objetivo
    LaunchedEffect(lista, targetAnnotation) {
        if (targetAnnotation != null) {
            val index = lista.indexOfFirst { it.name == targetAnnotation }
            if (index >= 0) {
                // El index + 5 es porque hay 5 elementos 'item' fijos antes de llegar al 'items(lista)'
                // (Header, InfoCard, Texto, Selector y Spacer)
                scrollState.animateScrollToItem(index + 5)
            }
        }
    }

    LazyColumn(
        state = scrollState, // 3. Asignamos el estado a la LazyColumn
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(modifier = Modifier.height(10.dp))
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
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "NOTACIONES",
                        color = Color.White,
                        fontSize = 28.sp,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            InfoCard(
                title = "¿Qué es una anotación en general?",
                text = "Una anotación es una forma de metadato. En palabras simples, es una \"etiqueta\" o una nota al pie de página que le pones a tu código (a una clase, a una función o a una variable) para darle información extra al compilador o a las herramientas de desarrollo.",
                imageVector = null
            )
            Spacer(Modifier.height(16.dp))
        }


        item {
            Text(
                text = "¿Qué funcionalidad tienen las anotaciones en Room?",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                color = Color(0xFFD0BCFF),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        item {
            // --- SELECTOR ESTILO SEGMENTED CONTROL ---
            val components = listOf("Entity", "Dao", "Database")

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0x1AFFFFFF) // Fondo traslúcido "Glass"
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    components.forEach { name ->
                        val isSelected = selectComponent == name

                        // Animaciones de color
                        val bgColor by animateColorAsState(
                            if (isSelected) Color(0xFF9D00FF) else Color.Transparent,
                            label = "bgColor"
                        )
                        val textColor by animateColorAsState(
                            if (isSelected) Color.White else Color.White.copy(alpha = 0.6f),
                            label = "textColor"
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(12.dp))
                                .background(bgColor)
                                .clickable {
                                    selectComponent = name
                                    viewModel.seleccionarComponente(name)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = name,
                                color = textColor,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 15.sp
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(8.dp)) }

        // Lista de anotaciones con un diseño de item tipo "Chip/Card"
        items(lista) { annotation ->
            AnnotationItem(
                annotation = annotation.name,
                description = annotation.description,
                // Si el nombre coincide con el que buscamos, se inicia rotada
                initiallyRotated = annotation.name == targetAnnotation
            )
        }

        item { Spacer(Modifier.height(24.dp)) }

    }
}


@Composable
fun AnnotationItem(
    annotation: String,
    description: String,
    initiallyRotated: Boolean = false // Nuevo parámetro
) {
    // Usamos initiallyRotated como valor inicial del estado
    var rotated by remember(initiallyRotated) { mutableStateOf(initiallyRotated) }

    val rotation by animateFloatAsState(
        targetValue = if (rotated) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "CardRotation"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .padding(vertical = 4.dp)
            .graphicsLayer {
                cameraDistance = 12 * density
                rotationY = rotation
            }
            .clickable() {
                rotated = !rotated
            },
        shape = RoundedCornerShape(12.dp),
        color = Color(0x0DFFFFFF), // Fondo muy sutil
        border = BorderStroke(1.dp, Color(0xFF9D00FF))
    ) {
        if (rotation <= 90f) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = annotation,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Monospace, // Estilo código
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = annotation,
                    color = Color(0xFFD0BCFF),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = description,
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    fontSize = 15.sp
                )
            }
        }
    }
}
