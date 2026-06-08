package com.goty.room.presentation.viewmodels

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goty.room.data.local.AppDatabase
import com.goty.room.data.local.entity.TareasEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TareasViewMoodel(application: Application) : AndroidViewModel(application) {
    val db = AppDatabase.getDatabase(application)
    val tareaDao = db.tareasDao()

    private val _listaTareas = MutableStateFlow<List<TareasEntity>>(emptyList())
    val listaTareas: StateFlow<List<TareasEntity>> = _listaTareas.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    init {
        cargarTareas()
    }

    fun insertarTarea(nombre: String) {
        if (nombre.isBlank()) return
        viewModelScope.launch {
                val tareaNueva = TareasEntity(
                    nombre = nombre,
                    descripcion = ""
                )

            tareaDao.insertTarea(tareaNueva)
            cargarTareas()
        }
    }

    fun cargarTareas() {
        viewModelScope.launch(Dispatchers.IO) {
            _loading.value = true

            _listaTareas.value = tareaDao.getAllTareas()

            _loading.value = false
        }
    }

}