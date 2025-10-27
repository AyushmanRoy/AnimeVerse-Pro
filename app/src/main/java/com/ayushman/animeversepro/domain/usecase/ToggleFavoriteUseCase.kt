package com.ayushman.animeversepro.domain.usecase

import com.ayushman.animeversepro.domain.repository.AnimeRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: AnimeRepository
) {
    suspend operator fun invoke(animeId: Int) {
        repository.toggleFavorite(animeId)
    }
}