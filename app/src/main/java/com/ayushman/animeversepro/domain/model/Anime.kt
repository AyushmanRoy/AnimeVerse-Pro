package com.ayushman.animeversepro.domain.model

data class Anime(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val episodes: Int?,
    val score: Double?,
    val synopsis: String?,
    val genres: List<String>,
    val status: String?,
    val year: Int?,
    val trailerUrl: String?,
    val isFavorite: Boolean = false
)