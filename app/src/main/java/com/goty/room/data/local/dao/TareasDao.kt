package com.goty.room.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.goty.room.data.local.entity.TareasEntity

@Dao
interface TareasDao {
    @Insert
    suspend fun insertTarea(tarea: TareasEntity)

    @Query("SELECT * FROM tareas")
    suspend fun getAllTareas(): List<TareasEntity>

    @Delete
    suspend fun deleteTarea(tarea: TareasEntity)
}