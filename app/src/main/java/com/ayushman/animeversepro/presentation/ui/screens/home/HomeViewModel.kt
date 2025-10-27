package com.ayushman.animeversepro.presentation.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayushman.animeversepro.domain.model.Anime
import com.ayushman.animeversepro.domain.usecase.GetTopAnimeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTopAnimeUseCase: GetTopAnimeUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadTopAnime()
    }

    fun loadTopAnime() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading

            getTopAnimeUseCase()
                .catch { exception ->
                    _uiState.value = HomeUiState.Error(
                        message = exception.message ?: "Unknown error occurred"
                    )
                }
                .collect { animeList ->
                    _uiState.value = if (animeList.isEmpty()) {
                        HomeUiState.Empty
                    } else {
                        HomeUiState.Success(animeList)
                    }
                }
        }
    }

    fun retry() {
        loadTopAnime()
    }
}

sealed class HomeUiState {
    object Loading : HomeUiState()
    object Empty : HomeUiState()
    data class Success(val animeList: List<Anime>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}