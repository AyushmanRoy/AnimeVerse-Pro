package com.ayushman.animeversepro.domain.usecase

import com.ayushman.animeversepro.domain.model.Anime
import com.ayushman.animeversepro.domain.repository.AnimeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTopAnimeUseCase @Inject constructor(
    private val repository: AnimeRepository
) {
    operator fun invoke(): Flow<List<Anime>> {
        return repository.getTopAnime()
    }
}