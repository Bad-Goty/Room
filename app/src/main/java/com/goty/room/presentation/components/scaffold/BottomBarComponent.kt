package com.goty.room.presentation.components.scaffold

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.goty.room.presentation.navigation.BottomNavItem

@Composable
fun BottomBarComponent(
    currentRoute: NavKey?,
    onNavigate: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {
    val bottomBarHeight = 65.dp
    val fabSize = 60.dp
    val notchRadius = 38.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(bottomBarHeight),
        contentAlignment = Alignment.BottomCenter
    ) {
        // 1. LA BARRA DE NAVEGACIÓN
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(bottomBarHeight)
                .clip(shape = DeepCircularNotchShape(notchRadius))
                .clip(RoundedCornerShape(topEnd = 16.dp, topStart = 16.dp))
                .background(Color(0xFF3D3144)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Notaciones
            BottomBarItem(
                item = BottomNavItem.Notaciones,
                isSelected = currentRoute == BottomNavItem.Notaciones.route,
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
            
            // Código
            BottomBarItem(
                item = BottomNavItem.Codigo,
                isSelected = currentRoute == BottomNavItem.Codigo.route,
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.weight(2.0f))

            // Arquitectura
            BottomBarItem(
                item = BottomNavItem.Arquitectura,
                isSelected = currentRoute == BottomNavItem.Arquitectura.route,
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
            
            // Errores
            BottomBarItem(
                item = BottomNavItem.Errores,
                isSelected = currentRoute == BottomNavItem.Errores.route,
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
        }

        val isHomeSelected = currentRoute == BottomNavItem.Home.route
        val fabScale by animateFloatAsState(if (isHomeSelected) 1.2f else 1f, label = "fabScale")

        // 2. EL BOTÓN FLOTANTE (FAB) - HOME
        FloatingActionButton(
            onClick = { onNavigate(BottomNavItem.Home.route) },
            modifier = Modifier
                .size(fabSize)
                .offset(y = (-30).dp)
                .scale(fabScale)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF9D00FF), Color(0xFF6E00B3))
                    ),
                    shape = CircleShape
                ),
            shape = CircleShape,
            containerColor = Color.Transparent,
            contentColor = Color.White,
            elevation = FloatingActionButtonDefaults.elevation(0.dp)
        ) {
            Icon(BottomNavItem.Home.icon, BottomNavItem.Home.name, modifier = Modifier.size(28.dp))
        }
    }
}

@Composable
fun BottomBarItem(
    item: BottomNavItem,
    isSelected: Boolean,
    onNavigate: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(if (isSelected) 1.2f else 1f, label = "scale")
    val color by animateColorAsState(if (isSelected) Color(0xFFFFFFFF) else Color(0xFFC0A3D0), label = "color")

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        IconButton(
            onClick = { onNavigate(item.route) },
            modifier = Modifier.scale(scale)
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.name,
                tint = color
            )
        }
    }
}

class DeepCircularNotchShape(private val notchRadius: Dp) : Shape {
    override fun createOutline(size: androidx.compose.ui.geometry.Size, layoutDirection: androidx.compose.ui.unit.LayoutDirection, density: Density): Outline {
        val radiusPx = with(density) { notchRadius.toPx() }
        val centerX = size.width / 2f
        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(centerX - radiusPx, 0f)
            val arcRect = Rect(centerX - radiusPx, -radiusPx, centerX + radiusPx, radiusPx)
            arcTo(rect = arcRect, startAngleDegrees = 180f, sweepAngleDegrees = -180f, forceMoveTo = false)
            lineTo(size.width, 0f)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        return Outline.Generic(path)
    }
}