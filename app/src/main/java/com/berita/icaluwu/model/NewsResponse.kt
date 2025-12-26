package com.berita.icaluwu.model

data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<Article>
)