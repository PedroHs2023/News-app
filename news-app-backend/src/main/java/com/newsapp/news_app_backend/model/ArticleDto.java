package com.newsapp.news_app_backend.model;

public record ArticleDto(
    String title,
    String description,
    String url,
    String publishedAt)
{

}