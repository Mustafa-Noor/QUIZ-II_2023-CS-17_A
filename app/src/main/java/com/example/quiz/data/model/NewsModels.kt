package com.example.quiz.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

data class NewsResponse(
    val totalArticles: Int,
    val articles: List<Article>
)

data class Article(
    val title: String,
    val description: String?,
    val content: String?,
    val url: String,
    val image: String?,
    val publishedAt: String,
    val source: Source
)

data class Source(
    val name: String,
    val url: String?
)

@Entity(tableName = "news_articles")
data class ArticleEntity(
    @PrimaryKey val url: String,
    val title: String,
    val description: String?,
    val content: String?,
    val sourceName: String,
    val publishedAt: String,
    val image: String?
)
