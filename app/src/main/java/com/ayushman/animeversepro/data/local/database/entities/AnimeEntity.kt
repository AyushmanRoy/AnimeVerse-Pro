package com.ayushman.animeversepro.data.local.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "anime",
    indices = [Index(value = ["score"], name = "idx_score"), Index(
        value = ["title"],
        name = "idx_title"
    )]
)
data class AnimeEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "image_url") val imageUrl: String,
    @ColumnInfo(name = "episodes") val episodes: Int?,
    @ColumnInfo(name = "score") val score: Double?,
    @ColumnInfo(name = "synopsis") val synopsis: String?,
    @ColumnInfo(name = "genres") val genres: String, // Stored as comma-separated string
    @ColumnInfo(name = "status") val status: String?,
    @ColumnInfo(name = "year") val year: Int?,
    @ColumnInfo(name = "trailer_url") val trailerUrl: String?,
    @ColumnInfo(name = "is_favorite") val isFavorite: Boolean = false,
    @ColumnInfo(name = "cached_at") val cachedAt: Long = System.currentTimeMillis()
)

// Mapper functions
fun AnimeEntity.toDomain(): com.ayushman.animeversepro.domain.model.Anime {
    return com.ayushman.animeversepro.domain.model.Anime(
        id = id,
        title = title,
        imageUrl = imageUrl,
        episodes = episodes,
        score = score,
        synopsis = synopsis,
        genres = genres.split(",").map { it.trim() }.filter { it.isNotEmpty() },
        status = status,
        year = year,
        trailerUrl = trailerUrl,
        isFavorite = isFavorite
    )
}

fun com.ayushman.animeversepro.domain.model.Anime.toEntity(): AnimeEntity {
    return AnimeEntity(
        id = id,
        title = title,
        imageUrl = imageUrl,
        episodes = episodes,
        score = score,
        synopsis = synopsis,
        genres = genres.joinToString(","),
        status = status,
        year = year,
        trailerUrl = trailerUrl,
        isFavorite = isFavorite
    )
}