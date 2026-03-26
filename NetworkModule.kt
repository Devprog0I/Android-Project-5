package com.example.task5.di

import com.example.task5.data.RickMortyApiService
import com.example.task5.data.RickMortyRepository
import com.example.task5.data.RickMortyRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): RickMortyApiService {
        return retrofit.create(RickMortyApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideRepository(apiService: RickMortyApiService): RickMortyRepository {
        return RickMortyRepositoryImpl(apiService)
    }
}
