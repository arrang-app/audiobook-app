package com.arrang.audiobookapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arrang.audiobookapp.data.model.Audiobook
import com.arrang.audiobookapp.data.repository.AudiobookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AudiobookUiState(
    val audiobooks: List<Audiobook> = emptyList(),
    val favorites: List<Audiobook> = emptyList(),
    val currentAudiobook: Audiobook? = null,
    val isPlaying: Boolean = false,
    val currentPosition: Long = 0
)

class AudiobookViewModel(private val repository: AudiobookRepository = AudiobookRepository()) :
    ViewModel() {

    private val _uiState = MutableStateFlow(AudiobookUiState())
    val uiState: StateFlow<AudiobookUiState> = _uiState.asStateFlow()

    init {
        loadAllAudiobooks()
        loadFavorites()
    }

    private fun loadAllAudiobooks() {
        viewModelScope.launch {
            repository.getAllAudiobooks().collect { audiobooks ->
                _uiState.value = _uiState.value.copy(audiobooks = audiobooks)
            }
        }
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            repository.getFavoriteAudiobooks().collect { favorites ->
                _uiState.value = _uiState.value.copy(favorites = favorites)
            }
        }
    }

    fun selectAudiobook(audiobook: Audiobook) {
        _uiState.value = _uiState.value.copy(
            currentAudiobook = audiobook,
            currentPosition = audiobook.currentPosition
        )
    }

    fun togglePlayPause() {
        _uiState.value = _uiState.value.copy(
            isPlaying = !_uiState.value.isPlaying
        )
    }

    fun updateCurrentPosition(position: Long) {
        _uiState.value = _uiState.value.copy(currentPosition = position)
    }

    fun searchAudiobooks(query: String) {
        viewModelScope.launch {
            repository.searchAudiobooks(query).collect { audiobooks ->
                _uiState.value = _uiState.value.copy(audiobooks = audiobooks)
            }
        }
    }
}
