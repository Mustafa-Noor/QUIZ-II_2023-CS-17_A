package com.example.quiz.data.repository

import com.example.quiz.data.local.NewsDao
import com.example.quiz.data.model.ArticleEntity
import com.example.quiz.data.service.NewsApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NewsRepository(
    private val apiService: NewsApiService,
    private val newsDao: NewsDao
) {
    fun getNews(country: String): Flow<Result<List<ArticleEntity>>> = flow {
        val cached = newsDao.getAllArticles()
        if (cached.isNotEmpty()) {
            emit(Result.success(cached))
        }

        try {
            val response = apiService.getTopHeadlines(country = country)
            val entities = response.articles.map { article ->
                ArticleEntity(
                    url = article.url,
                    title = article.title,
                    description = article.description,
                    content = article.content,
                    sourceName = article.source.name,
                    publishedAt = article.publishedAt,
                    image = article.image
                )
            }
            newsDao.clearAll()
            newsDao.insertArticles(entities)
            emit(Result.success(entities))
        } catch (e: Exception) {
            if (cached.isEmpty()) {
                emit(Result.failure(e))
            }
        }
    }
}
