package com.ayushman.animeversepro.presentation.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayushman.animeversepro.domain.model.Anime
import com.ayushman.animeversepro.domain.usecase.SearchAnimeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchAnimeUseCase: SearchAnimeUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<SearchUiState> = _searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.length >= 2) {
                searchAnimeUseCase(query)
                    .map<List<Anime>, SearchUiState> { results ->
                        if (results.isEmpty()) {
                            SearchUiState.Empty
                        } else {
                            SearchUiState.Success(results)
                        }
                    }
                    .catch { exception ->
                        emit(SearchUiState.Error(exception.message ?: "Search failed"))
                    }
            } else {
                flowOf(SearchUiState.Idle)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SearchUiState.Idle
        )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }
}

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Empty : SearchUiState()
    data class Success(val results: List<Anime>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
}