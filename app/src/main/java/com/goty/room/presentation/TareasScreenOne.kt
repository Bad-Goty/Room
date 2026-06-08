package com.goty.room.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.goty.room.data.local.AppDatabase
import com.goty.room.data.local.entity.TareasEntity
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

@Composable
fun TareasScreenOne(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val db = AppDatabase.getDatabase(context)
    val tareasDao = db.tareasDao()

    var nombreTarea by remember { mutableStateOf("") }
    var listaTareas by remember { mutableStateOf( listOf<TareasEntity>() ) }

    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        listaTareas = tareasDao.getAllTareas()
    }

    Scaffold() {innerpadding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerpadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = nombreTarea,
                onValueChange = { nombreTarea = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = {
                coroutineScope.launch{
                    val nuevaTarea = TareasEntity(
                        nombre = nombreTarea,
                        descripcion = ""
                    )

                    tareasDao.insertTarea(nuevaTarea)
                    listaTareas = tareasDao.getAllTareas()
                }
            }) {
                Text("Guardar Tarea")
            }

            LazyColumn(modifier = Modifier
                .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(listaTareas, key = {it.id}) {
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .background(Color.LightGray),

                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = it.nombre
                        )
                    }
                }
            }
        }
    }
}