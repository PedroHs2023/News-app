package com.newsapp.news_app_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.newsapp.news_app_backend.model.Noticia;
import com.newsapp.news_app_backend.service.NoticiaService;

@RestController
@RequestMapping("/api/noticias")
public class NoticiaController {

    private final NoticiaService noticiaService;

    public NoticiaController(NoticiaService noticiaService){
        this.noticiaService = noticiaService;
    }

    @GetMapping
    public List<Noticia> getNoticias(@RequestParam(required = false) String categoria){
        return noticiaService.listarNoticias(categoria);
    }

    @GetMapping("/{id}")
    public Noticia getNoticiaById(@PathVariable Long id) {
        // Simulate fetching a news article by ID
        return new Noticia("Título de noticia", "Descricao da noticia", "https://example.com/noticia", "Categoría", "2023-01-01");
    }


}
