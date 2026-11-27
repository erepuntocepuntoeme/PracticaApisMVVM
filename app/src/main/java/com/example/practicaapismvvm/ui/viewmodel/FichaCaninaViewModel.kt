package com.example.practicaapismvvm.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicaapismvvm.data.repository.FichaCaninaRepository
import com.example.practicaapismvvm.model.FichaCanina
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FichaCaninaUiState(
    val cargando: Boolean = false,
    val ficha: FichaCanina? = null,
    val error: String? = null
)

class FichaCaninaViewModel(
    private val repository: FichaCaninaRepository = FichaCaninaRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(FichaCaninaUiState())
    val uiState: StateFlow<FichaCaninaUiState> = _uiState.asStateFlow()

    init {
        cargarFicha()
    }

    fun cargarFicha() {
        viewModelScope.launch {
            _uiState.value = FichaCaninaUiState(cargando = true)
            try {
                val resultado = repository.obtenerFichaCanina()
                _uiState.value = FichaCaninaUiState(ficha = resultado)
            } catch (e: Exception) {
                _uiState.value = FichaCaninaUiState(
                    error = e.localizedMessage ?: "No se pudo cargar la ficha canina"
                )
            }
        }
    }
}