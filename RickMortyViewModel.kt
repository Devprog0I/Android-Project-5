package com.example.task5.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task5.data.Character
import com.example.task5.data.Episode
import com.example.task5.data.Location
import com.example.task5.data.RickMortyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: List<T>) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@HiltViewModel
class RickMortyViewModel @Inject constructor(
    private val repository: RickMortyRepository
) : ViewModel() {

    var characterState: UiState<Character> by mutableStateOf(UiState.Loading)
        private set

    var locationState: UiState<Location> by mutableStateOf(UiState.Loading)
        private set

    var episodeState: UiState<Episode> by mutableStateOf(UiState.Loading)
        private set

    init {
        getCharacters()
        getLocations()
        getEpisodes()
    }

    fun getCharacters(name: String? = null) {
        viewModelScope.launch {
            characterState = UiState.Loading
            try {
                val response = repository.getCharacters(1, name)
                characterState = UiState.Success(response.results)
            } catch (e: Exception) {
                characterState = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun getLocations(name: String? = null) {
        viewModelScope.launch {
            locationState = UiState.Loading
            try {
                val response = repository.getLocations(1, name)
                locationState = UiState.Success(response.results)
            } catch (e: Exception) {
                locationState = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun getEpisodes(name: String? = null) {
        viewModelScope.launch {
            episodeState = UiState.Loading
            try {
                val response = repository.getEpisodes(1, name)
                episodeState = UiState.Success(response.results)
            } catch (e: Exception) {
                episodeState = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
