package com.hotwheels.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.hotwheels.domain.data.AutosRepository
import com.hotwheels.domain.model.AutosModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel
class AutosViewModel(private val repository: AutosRepository) : ViewModel() {

    private val _autos = MutableStateFlow<List<AutosModel>>(emptyList())
    val autos: StateFlow<List<AutosModel>> = _autos.asStateFlow()

    init {
        // Cargar autos al iniciar
        viewModelScope.launch {
            repository.obtenerTodos().collect { lista ->
                _autos.value = lista
            }
        }
    }

    fun agregarAuto(nombre: String, imagenRuta: String) {
        if (nombre.isNotBlank() && imagenRuta.isNotBlank()) {
            viewModelScope.launch {
                repository.insertar(AutosModel(0, nombre, imagenRuta))
            }
        }
    }

    fun eliminarTodo() {
        viewModelScope.launch {
            repository.eliminarTodo()
        }
    }
}

// Factory para ViewModel
class AutosViewModelFactory(private val repository: AutosRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AutosViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AutosViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

