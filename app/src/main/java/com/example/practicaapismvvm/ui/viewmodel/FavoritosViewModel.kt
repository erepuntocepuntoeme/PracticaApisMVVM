package com.example.practicaapismvvm.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicaapismvvm.data.local.FichaCaninaDatabase
import com.example.practicaapismvvm.data.repository.FavoritosRepository
import com.example.practicaapismvvm.model.FichaCanina
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritosViewModel(application: Application) : AndroidViewModel(application) {

    private val favoritosRepositorio = FavoritosRepository(
        FichaCaninaDatabase.obtener(application).favoritoDao()
    )

    val favoritos: StateFlow<List<FichaCanina>> = favoritosRepositorio
        .observarFavoritos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun quitarFavorito(imagenUrl: String) {
        viewModelScope.launch {
            favoritosRepositorio.quitar(imagenUrl)
        }
    }
}