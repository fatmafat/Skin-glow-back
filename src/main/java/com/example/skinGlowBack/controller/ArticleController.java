package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Article;
import com.example.skinGlowBack.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    // 🔹 Enregistrer un article (ADMIN)
    @PostMapping("/save")
    public Article saveArticle(@RequestBody Article article) {
        return articleService.save(article);
    }

    //  POUR UTILISATEUR

    // 🔹 Voir tous les articlesx
    @GetMapping("/all")
    public List<Article> getAllArticles() {
        return articleService.getAllArticles();
    }

    // 🔹 Voir un article par son ID
    @GetMapping("/{id}")
    public Article getArticleById(@PathVariable String id) {
        return articleService.getArticleById(id);
    }
}
