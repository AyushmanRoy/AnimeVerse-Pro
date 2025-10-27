package com.ayushman.animeversepro.domain.usecase

import com.ayushman.animeversepro.domain.model.Anime
import com.ayushman.animeversepro.domain.repository.AnimeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAnimeDetailsUseCase @Inject constructor(
    private val repository: AnimeRepository
) {
    operator fun invoke(animeId: Int): Flow<Anime?> {
        return repository.getAnimeDetailsFlow(animeId)
    }
}