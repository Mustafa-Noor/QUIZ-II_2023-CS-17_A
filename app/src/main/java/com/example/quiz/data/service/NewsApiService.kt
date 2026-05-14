package com.example.quiz.data.service

import com.example.quiz.data.model.NewsResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String,
        @Query("category") category: String = "general",
        @Query("lang") lang: String = "en",
        @Query("max") max: Int = 10,
        @Query("token") apiKey: String = "de8ca602d732cabfe7f11ba5378ceda2"
    ): NewsResponse

    companion object {
        private const val BASE_URL = "https://gnews.io/api/v4/"

        fun create(): NewsApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(NewsApiService::class.java)
        }
    }
}
