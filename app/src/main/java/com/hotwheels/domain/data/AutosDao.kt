package com.hotwheels.domain.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hotwheels.domain.model.AutosModel // 1. Importa la clase correcta.
import kotlinx.coroutines.flow.Flow

@Dao
interface AutoDao {

    // 2. Especifica qué hacer en caso de conflicto. REPLACE es una opción segura.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(auto: AutosModel) // 3. Usa AutosModel como parámetro.

    @Query("SELECT * FROM autos_table ORDER BY id DESC") // Ordenar por ID descendente es útil para ver los más nuevos primero
    fun obtenerTodos(): Flow<List<AutosModel>> // 4. El Flow debe devolver una lista de AutosModel.

    @Query("DELETE FROM autos_table")
    suspend fun eliminarTodo()
}

