package com.ayushman.animeversepro.presentation.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayushman.animeversepro.domain.model.Anime
import com.ayushman.animeversepro.domain.usecase.GetAnimeDetailsUseCase
import com.ayushman.animeversepro.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getAnimeDetailsUseCase: GetAnimeDetailsUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val animeId: Int = savedStateHandle.get<Int>("animeId") ?: 0

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadAnimeDetails()
    }

    private fun loadAnimeDetails() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading

            getAnimeDetailsUseCase(animeId)
                .catch { exception ->
                    _uiState.value = DetailUiState.Error(
                        message = exception.message ?: "Failed to load anime details"
                    )
                }
                .collect { anime ->
                    _uiState.value = if (anime != null) {
                        DetailUiState.Success(anime)
                    } else {
                        DetailUiState.Error("Anime not found")
                    }
                }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            toggleFavoriteUseCase(animeId)
        }
    }

    fun retry() {
        loadAnimeDetails()
    }
}

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val anime: Anime) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}