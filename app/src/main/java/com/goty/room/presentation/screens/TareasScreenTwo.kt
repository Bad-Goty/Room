package com.goty.room.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.goty.room.presentation.viewmodels.TareasViewMoodel

@Composable
fun TareasScreenTwo(
    viewmodel: TareasViewMoodel = viewModel()
) {
    val listaTareas by viewmodel.listaTareas.collectAsStateWithLifecycle()
    val isLoading by viewmodel.loading.collectAsStateWithLifecycle()

    var nombreTarea by remember { mutableStateOf("") }

    Scaffold() { innerpadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = nombreTarea,
                onValueChange = { nombreTarea = it }
            )

            Button(onClick = {viewmodel.insertarTarea(nombreTarea)}) {
                Text("Guardar Tarea")
            }

            LazyColumn(modifier = Modifier
                .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(listaTareas, key = {it.id}) {
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .clip(shape = RoundedCornerShape(16.dp))
                        .background(Color.DarkGray)
                        .padding(horizontal = 8.dp),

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