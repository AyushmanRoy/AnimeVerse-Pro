package com.ayushman.animeversepro.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TopAnimeResponse(
    @SerialName("data")
    val data: List<AnimeDto>
)

@Serializable
data class AnimeDetailResponse(
    @SerialName("data")
    val data: AnimeDto
)

@Serializable
data class AnimeDto(
    @SerialName("mal_id")
    val malId: Int,

    @SerialName("title")
    val title: String,

    @SerialName("images")
    val images: Images,

    @SerialName("episodes")
    val episodes: Int? = null,

    @SerialName("score")
    val score: Double? = null,

    @SerialName("synopsis")
    val synopsis: String? = null,

    @SerialName("genres")
    val genres: List<Genre> = emptyList(),

    @SerialName("status")
    val status: String? = null,

    @SerialName("year")
    val year: Int? = null,

    @SerialName("trailer")
    val trailer: Trailer? = null
)

@Serializable
data class Images(
    @SerialName("jpg")
    val jpg: JpgImages
)

@Serializable
data class JpgImages(
    @SerialName("image_url")
    val imageUrl: String? = null,

    @SerialName("large_image_url")
    val largeImageUrl: String? = null
)

@Serializable
data class Genre(
    @SerialName("mal_id")
    val malId: Int,

    @SerialName("name")
    val name: String
)

@Serializable
data class Trailer(
    @SerialName("youtube_id")
    val youtubeId: String? = null,

    @SerialName("url")
    val url: String? = null,

    @SerialName("embed_url")
    val embedUrl: String? = null
)

// Mapper to Domain Model
fun AnimeDto.toDomain(): com.ayushman.animeversepro.domain.model.Anime {
    return com.ayushman.animeversepro.domain.model.Anime(
        id = malId,
        title = title,
        imageUrl = images.jpg.largeImageUrl ?: images.jpg.imageUrl ?: "",
        episodes = episodes,
        score = score,
        synopsis = synopsis,
        genres = genres.map { it.name },
        status = status,
        year = year,
        trailerUrl = trailer?.embedUrl
    )
}

// Mapper to Entity
fun AnimeDto.toEntity(): com.ayushman.animeversepro.data.local.database.entities.AnimeEntity {
    return com.ayushman.animeversepro.data.local.database.entities.AnimeEntity(
        id = malId,
        title = title,
        imageUrl = images.jpg.largeImageUrl ?: images.jpg.imageUrl ?: "",
        episodes = episodes,
        score = score,
        synopsis = synopsis,
        genres = genres.joinToString(",") { it.name },
        status = status,
        year = year,
        trailerUrl = trailer?.embedUrl
    )
}