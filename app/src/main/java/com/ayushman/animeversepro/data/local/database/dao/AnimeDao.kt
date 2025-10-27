package com.ayushman.animeversepro.data.local.database.dao

import androidx.room.*
import com.ayushman.animeversepro.data.local.database.entities.AnimeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeDao {

    @Query("SELECT * FROM anime ORDER BY score DESC LIMIT :limit")
    fun getTopAnime(limit: Int = 50): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE id = :animeId")
    suspend fun getAnimeById(animeId: Int): AnimeEntity?

    @Query("SELECT * FROM anime WHERE id = :animeId")
    fun getAnimeByIdFlow(animeId: Int): Flow<AnimeEntity?>

    @Query("""
        SELECT * FROM anime 
        WHERE title LIKE '%' || :query || '%'
        ORDER BY score DESC
        LIMIT 50
    """)
    fun searchAnime(query: String): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE is_favorite = 1 ORDER BY score DESC")
    fun getFavoriteAnime(): Flow<List<AnimeEntity>>

    @Upsert
    suspend fun upsertAnime(anime: AnimeEntity)

    @Upsert
    suspend fun upsertAnimeList(animeList: List<AnimeEntity>)

    @Query("UPDATE anime SET is_favorite = :isFavorite WHERE id = :animeId")
    suspend fun updateFavoriteStatus(animeId: Int, isFavorite: Boolean)

    @Query("DELETE FROM anime WHERE cached_at < :cutoffTime AND is_favorite = 0")
    suspend fun clearOldCache(cutoffTime: Long)

    @Query("DELETE FROM anime")
    suspend fun clearAll()
}