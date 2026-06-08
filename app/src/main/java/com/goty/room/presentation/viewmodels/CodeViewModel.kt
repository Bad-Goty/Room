package com.goty.room.presentation.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CodeViewModel : ViewModel() {

    private val codeBlocks: Map<String, String> = mapOf(
        "Entity" to """
        1 @Entity(tableName = "user_table")
        2 data class User(
        3     @PrimaryKey(autoGenerate = true)
        4     val id: Int = 0,
        5     val name: String,
        6     val age: Int
        7 )
    """.trimIndent(),

        "Dao" to """
        1 @Dao
        2 interface UserDao {
        3     @Insert
        4     suspend fun insertUser(user: User)
        5
        6    @Update
        7    suspend fun updateUser(user: User)
        8
        9    @Delete
        10   suspend fun deleteUser(user: User)
        11
        12   @Query("SELECT * FROM usuarios WHERE id = :userId")
        13   suspend fun getUserById(userId: Long): User?
        14
        15   @Query("SELECT * FROM usuarios ORDER BY nombre_usuario ASC")
        16   fun getAllUsers(): Flow<List<User>>
        17 }
    """.trimIndent(),

        "Database" to """
        @Database(
            entities = [User::class], 
            version = 1, 
            exportSchema = false
        )
        abstract class AppDatabase : RoomDatabase() {
            
            abstract fun userDao(): UserDao

            companion object {
                @Volatile
                private var INSTANCE: AppDatabase? = null

                fun getDatabase(context: Context): AppDatabase {
                    return INSTANCE ?: synchronized(this) {
                        val instance = Room.databaseBuilder(
                            context.applicationContext,
                            AppDatabase::class.java,
                            "app_database"
                        ).build()
                        INSTANCE = instance
                        instance
                    }
                }
            }
        }
    """.trimIndent()
    )

    private val _blockCode = MutableStateFlow("")
    val blockCode: StateFlow<String> = _blockCode.asStateFlow()

    init {
        getCode("Entity")
    }

    fun getCode(code: String) {
        val codigo = codeBlocks[code] ?: ""
        _blockCode.value = codigo
    }
}