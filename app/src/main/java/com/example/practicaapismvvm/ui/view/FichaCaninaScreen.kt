package com.example.practicaapismvvm.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practicaapismvvm.ui.viewmodel.FichaCaninaViewModel

@Composable
fun FichaCaninaScreen(
    modifier: Modifier = Modifier,
    viewModel: FichaCaninaViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text("Ficha Canina", style = MaterialTheme.typography.headlineMedium)

        when {
            estado.cargando -> {
                CircularProgressIndicator()
            }

            estado.error != null -> {
                Text(
                    text = estado.error ?: "Error",
                    color = MaterialTheme.colorScheme.error
                )
            }

            estado.ficha != null -> {
                val ficha = estado.ficha!!
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Dato curioso:", style = MaterialTheme.typography.titleMedium)
                            IconButton(onClick = { viewModel.alternarFavorito() }) {
                                Icon(
                                    imageVector = if (estado.esFavorito) {
                                        Icons.Default.Favorite
                                    } else {
                                        Icons.Default.FavoriteBorder
                                    },
                                    contentDescription = if (estado.esFavorito) {
                                        "Quitar de favoritos"
                                    } else {
                                        "Agregar a favoritos"
                                    },
                                    tint = if (estado.esFavorito) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                        Text(ficha.datoCurioso)
                        Text("Foto URL:", style = MaterialTheme.typography.titleMedium)
                        Text(ficha.imagenUrl, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        Button(onClick = { viewModel.cargarFicha() }) {
            Text("Nueva ficha")
        }
    }
}