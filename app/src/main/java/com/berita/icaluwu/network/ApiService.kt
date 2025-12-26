package com.berita.icaluwu.network

import com.berita.icaluwu.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("v2/everything")
    suspend fun getTopHeadlines(
        @Query("q") query: String = "teknologi",
        @Query("apiKey") apiKey: String = "900fd0b540654426ad831eb57db79456"
    ): NewsResponse
}