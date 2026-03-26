package com.example.task5.data

interface RickMortyRepository {
    suspend fun getCharacters(page: Int, name: String? = null): ApiResponse<Character>
    suspend fun getLocations(page: Int, name: String? = null): ApiResponse<Location>
    suspend fun getEpisodes(page: Int, name: String? = null): ApiResponse<Episode>
}

class RickMortyRepositoryImpl(private val apiService: RickMortyApiService) : RickMortyRepository {
    override suspend fun getCharacters(page: Int, name: String?) = apiService.getCharacters(page, name)
    override suspend fun getLocations(page: Int, name: String?) = apiService.getLocations(page, name)
    override suspend fun getEpisodes(page: Int, name: String?) = apiService.getEpisodes(page, name)
}
