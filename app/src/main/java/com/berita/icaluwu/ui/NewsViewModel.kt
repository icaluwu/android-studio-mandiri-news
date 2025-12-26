package com.berita.icaluwu.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.berita.icaluwu.model.Article
import com.berita.icaluwu.network.ApiClient
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val _articles = MutableLiveData<List<Article>>()
    val articles: LiveData<List<Article>> = _articles

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    init {
        fetchNews()
    }

    private fun fetchNews() {
        viewModelScope.launch {
            try {
                val response = ApiClient.instance.getTopHeadlines()
                _articles.postValue(response.articles)
            } catch (e: Exception) {
                _error.postValue("Failed to fetch news: ${e.message}")
            }
        }
    }
}