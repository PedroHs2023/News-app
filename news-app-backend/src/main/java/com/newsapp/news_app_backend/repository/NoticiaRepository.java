package com.newsapp.news_app_backend.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriBuilder;

import com.newsapp.news_app_backend.model.ArticleDto;
import com.newsapp.news_app_backend.model.NewsApiResponse;

@Repository
public class NoticiaRepository{

    private final RestClient restClient;

    @Value("${newsapi.key}")
    private String apiKey;

    public NoticiaRepository(RestClient.Builder restClientBuilder){
        this.restClient = restClientBuilder 
                .baseUrl("https://newsapi.org/v2")
                .build();
    }

    public List<ArticleDto> buscarPorCategoria(String categoria){
        NewsApiResponse resposta = restClient.get()
                .uri((UriBuilder uriBuilder) -> uriBuilder 
                        .path("/everything")
                        .queryParam("q", categoria)
                        .queryParam("apiKey", apiKey)
                        .queryParam("language", "pt")
                        .build())
                .retrieve()
                .body(NewsApiResponse.class);

        return resposta.articles();
    }

        public List<ArticleDto> buscarManchetes(){
        NewsApiResponse resposta = restClient.get()
                .uri((UriBuilder uriBuilder) -> uriBuilder 
                        .path("/top-headlines")
                        .queryParam("category", "general")
                        .queryParam("apiKey", apiKey)
                        .build())
                .retrieve()
                .body(NewsApiResponse.class);

        return resposta.articles();
    }
}