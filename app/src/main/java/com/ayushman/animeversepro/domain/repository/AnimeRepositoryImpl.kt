package com.ayushman.animeversepro.data.repository

import com.ayushman.animeversepro.data.local.database.dao.AnimeDao
import com.ayushman.animeversepro.data.local.database.entities.toDomain
import com.ayushman.animeversepro.data.remote.api.JikanApiService
import com.ayushman.animeversepro.data.remote.dto.toEntity
import com.ayushman.animeversepro.domain.model.Anime
import com.ayushman.animeversepro.domain.repository.AnimeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AnimeRepositoryImpl @Inject constructor(
    private val apiService: JikanApiService,
    private val animeDao: AnimeDao
) : AnimeRepository {

    override fun getTopAnime(): Flow<List<Anime>> = flow {
        // Emit cached data first (offline-first strategy)
        val cachedAnime = animeDao.getTopAnime(50)
        cachedAnime.collect { cached ->
            if (cached.isNotEmpty()) {
                emit(cached.map { it.toDomain() })
            }
        }

        // Then fetch fresh data from API
        try {
            val response = apiService.getTopAnime(page = 1, limit = 25)
            val entities = response.data.map { it.toEntity() }

            // Save to database
            animeDao.upsertAnimeList(entities)

            // Emit fresh data
            emit(entities.map { it.toDomain() })
        } catch (e: Exception) {
            // If API fails and we have no cache, let error propagate
            e.printStackTrace()
        }
    }

    override suspend fun getAnimeDetails(animeId: Int): Anime? {
        // Try cache first
        val cached = animeDao.getAnimeById(animeId)
        if (cached != null) {
            return cached.toDomain()
        }

        // Fetch from API if not cached
        return try {
            val response = apiService.getAnimeDetails(animeId)
            val entity = response.data.toEntity()
            animeDao.upsertAnime(entity)
            entity.toDomain()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override fun getAnimeDetailsFlow(animeId: Int): Flow<Anime?> {
        return animeDao.getAnimeByIdFlow(animeId).map { it?.toDomain() }
    }

    override fun searchAnime(query: String): Flow<List<Anime>> = flow {
        // Search in local database first
        animeDao.searchAnime(query).collect { localResults ->
            if (localResults.isNotEmpty()) {
                emit(localResults.map { it.toDomain() })
            }
        }

        // Then search via API
        try {
            val response = apiService.searchAnime(query, page = 1, limit = 25)
            val entities = response.data.map { it.toEntity() }
            animeDao.upsertAnimeList(entities)
            emit(entities.map { it.toDomain() })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun getFavoriteAnime(): Flow<List<Anime>> {
        return animeDao.getFavoriteAnime().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun toggleFavorite(animeId: Int) {
        val anime = animeDao.getAnimeById(animeId)
        anime?.let {
            animeDao.updateFavoriteStatus(animeId, !it.isFavorite)
        }
    }

    override suspend fun syncData() {
        // Clear old cached data (older than 7 days)
        val cutoffTime = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000)
        animeDao.clearOldCache(cutoffTime)
    }
}