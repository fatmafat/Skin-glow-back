package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Article;
import com.example.skinGlowBack.repository.ArticleRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepo articleRepo;

    public ArticleService(ArticleRepo articleRepo) {
        this.articleRepo = articleRepo;
    }

    // ⚡ Méthode save à ajouter
    public Article save(Article article) {
        return articleRepo.save(article);
    }

    public List<Article> getAllArticles() {
        return articleRepo.findAll();
    }

    public Article getArticleById(String id) {
        return articleRepo.findById(id).orElse(null);
    }
}
