package com.newsapp.news_app_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.newsapp.news_app_backend.model.ArticleDto;
import com.newsapp.news_app_backend.model.Noticia;
import com.newsapp.news_app_backend.repository.NoticiaRepository;




@Service
public class NoticiaService{

        private final NoticiaRepository noticiaRepository;

        public NoticiaService(NoticiaRepository noticiaRepository){
            this.noticiaRepository = noticiaRepository;
        }

        private Noticia converterParaNoticia(ArticleDto dto, String categoria){
            return new Noticia(
                dto.title(),
                dto.description(),
                dto.url(),
                categoria,
                dto.publishedAt()
            );
        }
    
        public List<Noticia> listarNoticias(String categoria) {
            List<ArticleDto> artigos;
            String categoriaFinal;

            if (categoria != null){
                artigos = noticiaRepository.buscarPorCategoria(categoria);
                categoriaFinal = categoria;
            }else{
                artigos = noticiaRepository.buscarManchetes();
                categoriaFinal = "Gerais";
            }

            return artigos.stream()
                .map(dto -> converterParaNoticia(dto, categoriaFinal))
                .toList();
        }
}