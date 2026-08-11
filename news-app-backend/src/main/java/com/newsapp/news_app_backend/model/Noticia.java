package com.newsapp.news_app_backend.model;

public record Noticia(    
    String titulo,
    String descricao,
    String url,
    String categoria,
    String dataPublicacao)
{

}

