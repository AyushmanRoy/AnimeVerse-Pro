package com.ayushman.animeversepro.data.remote.api

import com.ayushman.animeversepro.data.remote.dto.AnimeDetailResponse
import com.ayushman.animeversepro.data.remote.dto.TopAnimeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface JikanApiService {

    @GET("top/anime")
    suspend fun getTopAnime(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 25,
        @Query("type") type: String = "tv"
    ): TopAnimeResponse

    @GET("anime/{id}")
    suspend fun getAnimeDetails(
        @Path("id") animeId: Int
    ): AnimeDetailResponse

    @GET("anime")
    suspend fun searchAnime(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 25
    ): TopAnimeResponse
}