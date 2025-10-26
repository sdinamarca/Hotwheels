package com.hotwheels.domain.data

import com.hotwheels.domain.model.AutosModel
import kotlinx.coroutines.flow.Flow

// El repositorio toma el DAO en su constructor
class AutosRepository(private val autoDao: AutoDao) {

    // Simplemente pasa la llamada al DAO
    fun obtenerTodos(): Flow<List<AutosModel>> {
        return autoDao.obtenerTodos()
    }

    // Pasa la llamada al DAO para insertar
    suspend fun insertar(auto: AutosModel) {
        autoDao.insertar(auto)
    }

    // Pasa la llamada al DAO para eliminar
    suspend fun eliminarTodo() {
        autoDao.eliminarTodo()
    }
}
