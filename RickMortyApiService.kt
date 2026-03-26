package com.example.task5.data

import retrofit2.http.GET
import retrofit2.http.Query

interface RickMortyApiService {
    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("name") name: String? = null
    ): ApiResponse<Character>

    @GET("location")
    suspend fun getLocations(
        @Query("page") page: Int,
        @Query("name") name: String? = null
    ): ApiResponse<Location>

    @GET("episode")
    suspend fun getEpisodes(
        @Query("page") page: Int,
        @Query("name") name: String? = null
    ): ApiResponse<Episode>
}
