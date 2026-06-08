package com.goty.room.presentation.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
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
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import com.goty.room.presentation.components.code.DaoContent
import com.goty.room.presentation.components.code.DatabaseContent
import com.goty.room.presentation.components.code.EntityContent
import com.goty.room.presentation.navigation.Route
import com.goty.room.presentation.viewmodels.CodeViewModel

@Composable
fun CodeScreen(
    onNavigate: (NavKey) -> Unit,
    viewmodel: CodeViewModel = viewModel()
) {
    val code by viewmodel.blockCode.collectAsStateWithLifecycle()
    var selectComponent by remember { mutableStateOf("Entity") }


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(Modifier.height(10.dp))
            // Header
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
                    text = "Código de Room",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        item{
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

                        val bgColor by animateColorAsState(
                            targetValue = if(isSelected) Color(0xFF9D00FF) else Color.Transparent,
                            label = "bgColor"
                        )

                        val textColor by animateColorAsState(
                            targetValue = if (isSelected) Color.White else Color.White.copy(alpha = 0.6f),
                            label = "textColor"
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(16.dp))
                                .background(bgColor)
                                .clickable {
                                    selectComponent = name
                                    viewmodel.getCode(name)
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

        item {
            AnimatedContent(
                targetState = selectComponent,
                transitionSpec = {
                    // 3. Corregimos el cálculo de dirección usando la lista de componentes real
                    val componentsList = listOf("Entity", "Dao", "Database")
                    val fromIndex = componentsList.indexOf(initialState)
                    val toIndex = componentsList.indexOf(targetState)
                    val direction = if (toIndex > fromIndex) 1 else -1

                    (slideInHorizontally { it * direction } + fadeIn()) togetherWith
                            (slideOutHorizontally { it * -direction } + fadeOut())
                },
                label = "componentContent"
            ) { component ->
                when (component) {
                    "Entity" -> EntityContent(
                        codeContent = {
                            KotlinCodeBlock(
                                fileName = "UserEntity.kt",
                                code = code.trimIndent(),
                                onAnnotationClick = { annotation ->
                                    val target = when (annotation) {
                                        "@Entity", "@PrimaryKey" -> "Entity"
                                        "@Dao", "@Insert", "@Update", "@Delete", "@Query" -> "Dao"
                                        "@Database" -> "Database"
                                        else -> "Entity"
                                    }
                                    // Pasamos el componente Y la anotación específica
                                    onNavigate(Route.NotacionesScreen(component = target, targetAnnotation = annotation))
                                }
                            )
                        }
                    )
                    "Dao" -> DaoContent(
                        codeContent = {
                            KotlinCodeBlock(
                                fileName = "UserDao.kt",
                                code = code.trimIndent(),
                                onAnnotationClick = { annotation ->
                                    val target = when (annotation) {
                                        "@Entity", "@PrimaryKey" -> "Entity"
                                        "@Dao", "@Insert", "@Update", "@Delete", "@Query" -> "Dao"
                                        "@Database" -> "Database"
                                        else -> "Entity"
                                    }
                                    // Pasamos el componente Y la anotación específica
                                    onNavigate(Route.NotacionesScreen(component = target, targetAnnotation = annotation))
                                }
                            )
                        }
                    )
                    "Database" -> DatabaseContent(
                        codeContent = {
                            KotlinCodeBlock(
                                fileName = "AppDatabase.kt",
                                code = code.trimIndent(),
                                onAnnotationClick = { annotation ->
                                    val target = when (annotation) {
                                        "@Entity", "@PrimaryKey" -> "Entity"
                                        "@Dao", "@Insert", "@Update", "@Delete", "@Query" -> "Dao"
                                        "@Database" -> "Database"
                                        else -> "Entity"
                                    }
                                    // Pasamos el componente Y la anotación específica
                                    onNavigate(Route.NotacionesScreen(component = target, targetAnnotation = annotation))
                                }
                            )
                        }
                    )
                    else       -> Unit
                }
            }
        }

        item { Spacer(Modifier.height(30.dp)) }
    }
}

@Composable
fun KotlinCodeBlock(
    fileName: String,
    code: String,
    onAnnotationClick: (String) -> Unit
) {
    val annotatedCode = styleKotlinCode(code)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF1E1E1E))
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Code, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text(fileName, color = Color.Gray, fontSize = 12.sp)
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.DarkGray)

        ClickableText(
            text = annotatedCode,
            style = TextStyle(
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
                lineHeight = 18.sp,
                color = Color.White
            ),
            onClick = { offset ->
                annotatedCode.getStringAnnotations(tag = "NAV", start = offset, end = offset)
                    .firstOrNull()?.let { annotation ->
                        onAnnotationClick(annotation.item)
                    }
            }
        )
    }
}

private fun styleKotlinCode(text: String): AnnotatedString {
    return buildAnnotatedString {
        val keywordColor = Color(0xFF569CD6)   // Azul (data class, val)
        val annotationColor = Color(0xFFDCDCAA) // Amarillo/Dorado (@Entity)
        val typeColor = Color(0xFF4EC9B0)       // Turquesa (Int, String)
        val stringColor = Color(0xFFCE9178)     // Naranja/Rojo ("user_table")
        val database = Color(0xFFAD66B3)    // Verde

        val keywords = listOf(
            "data",
            "class",
            "val",
            "var",
            "true",
            "false",
            "interface",
            "suspend",
            "fun",
            "abstract",
            "companion",
            "object",
            "private",
            "null",
            "return",
            "this",

        )
        val types = listOf("Int", "String", "Long", "Boolean", "Float")
        val characterDatabase = listOf("INSTANCE", "applicationContext", "java")
        val characterEspecials = listOf( "(", ")", "{", "}", "<", ">", "[", "]")

        val regex = Regex("""(@\w+)|("[^"]*")|(\b\w+\b)|([()])|([,])""")
        var lastIndex = 0

        regex.findAll(text).forEach { match ->
            append(text.substring(lastIndex, match.range.first))
            val value = match.value

            when {
                value.startsWith("@") -> {
                    pushStringAnnotation(tag = "NAV", annotation = value)
                    withStyle(SpanStyle(color = annotationColor, fontWeight = FontWeight.Bold)) {
                        append(value)
                    }
                    pop()
                }
                value.startsWith("\"") -> withStyle(SpanStyle(color = stringColor)) { append(value) }
                characterEspecials.contains(value) -> withStyle(SpanStyle(color = Color.Yellow)) { append(value) }
                characterDatabase.contains(value) -> withStyle(SpanStyle(color = database)) { append(value) }
                keywords.contains(value) -> withStyle(SpanStyle(color = keywordColor, fontWeight = FontWeight.Bold)) { append(value) }
                types.contains(value) -> withStyle(SpanStyle(color = typeColor)) { append(value) }
                else -> withStyle(SpanStyle(color = Color.White)) { append(value) }
            }
            lastIndex = match.range.last + 1
        }
        append(text.substring(lastIndex))
    }
}
