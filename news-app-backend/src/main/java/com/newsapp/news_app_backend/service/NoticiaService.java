package com.newsapp.news_app_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.newsapp.news_app_backend.model.Noticia;

@Service
public class NoticiaService{
    
        public List<Noticia> listarNoticias(String categoria) {
        if (categoria != null) {
            return List.of(
                    new Noticia("Noticia 1 de sua categoria: " + categoria, "Descricao 1", "https://example.com/noticia1", categoria, "2023-01-01"),
                    new Noticia("Noticia 2 de sua categoria " + categoria, "Descricao 2", "https://example.com/noticia2", categoria, "2023-01-01")
            );
        } else {
            return List.of(
                    new Noticia("Noticia 1", "Descricao 1", "https://example.com/noticia1", "Categoría 1", "2023-01-01"),
                    new Noticia("Noticia 2", "Descricao 2", "https://example.com/noticia2", "Categoría 2", "2023-01-01"),
                    new Noticia("Noticia 3", "Descricao 3", "https://example.com/noticia3", "Categoría 3", "2023-01-01")
            );
        }
    }
}