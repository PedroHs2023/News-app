package com.newsapp.news_app_backend.model;

import java.util.List;

public record NewsApiResponse(

    List<ArticleDto> articles

)
{

}