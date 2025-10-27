package com.ayushman.animeversepro.domain.repository

import com.ayushman.animeversepro.domain.model.Anime
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for all Anime-related data and actions.
 */
interface AnimeRepository {

    /** Observe top anime list, first from cache, then updates from remote. */
    fun getTopAnime(): Flow<List<Anime>>

    /** Get full anime details for a specific animeId. Returns latest data or null if not available. */
    suspend fun getAnimeDetails(animeId: Int): Anime?

    /** Observe details for the animeId as a Flow, auto-updating with database changes. */
    fun getAnimeDetailsFlow(animeId: Int): Flow<Anime?>

    /** Search for anime by query (searches both local database and remote for freshness). */
    fun searchAnime(query: String): Flow<List<Anime>>

    /** Observe all favorited anime as a Flow. */
    fun getFavoriteAnime(): Flow<List<Anime>>

    /** Toggle favorite status of given animeId. */
    suspend fun toggleFavorite(animeId: Int)

    /** Optionally (not required for Seekho): Prune old cache/data as needed. */
    suspend fun syncData()
}