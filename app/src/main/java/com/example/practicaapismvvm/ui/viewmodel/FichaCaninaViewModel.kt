package com.example.practicaapismvvm.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicaapismvvm.data.local.FichaCaninaDatabase
import com.example.practicaapismvvm.data.repository.FavoritosRepository
import com.example.practicaapismvvm.data.repository.FichaCaninaRepository
import com.example.practicaapismvvm.model.FichaCanina
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FichaCaninaUiState(
    val cargando: Boolean = false,
    val ficha: FichaCanina? = null,
    val error: String? = null,
    val esFavorito: Boolean = false
)

class FichaCaninaViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio = FichaCaninaRepository()
    private val favoritosRepositorio = FavoritosRepository(
        FichaCaninaDatabase.obtener(application).favoritoDao()
    )

    private val _estadoApi = MutableStateFlow(FichaCaninaUiState())

    val uiState: StateFlow<FichaCaninaUiState> = combine(
        _estadoApi,
        favoritosRepositorio.observarUrls()
    ) { estadoApi, urlsFavoritas ->
        val urlActual = estadoApi.ficha?.imagenUrl
        estadoApi.copy(esFavorito = urlActual != null && urlActual in urlsFavoritas)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FichaCaninaUiState(cargando = true)
    )

    init {
        cargarFicha()
    }

    fun cargarFicha() {
        viewModelScope.launch {
            _estadoApi.update { it.copy(cargando = true, error = null) }
            try {
                val nuevaFicha = repositorio.obtenerFichaCanina()
                _estadoApi.update { it.copy(cargando = false, ficha = nuevaFicha) }
            } catch (e: Exception) {
                _estadoApi.update {
                    it.copy(cargando = false, error = e.message ?: "Error al cargar la ficha")
                }
            }
        }
    }

    fun alternarFavorito() {
        val estadoActual = uiState.value
        val fichaActual = estadoActual.ficha ?: return
        viewModelScope.launch {
            if (estadoActual.esFavorito) {
                favoritosRepositorio.quitar(fichaActual.imagenUrl)
            } else {
                favoritosRepositorio.agregar(fichaActual)
            }
        }
    }
}