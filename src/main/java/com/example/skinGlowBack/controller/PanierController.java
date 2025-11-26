package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Article;
import com.example.skinGlowBack.entity.Panier;
import com.example.skinGlowBack.service.PanierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/panier")
@CrossOrigin(origins = "*")
public class PanierController {

    @Autowired
    private PanierService panierService;

    // 🔹 Ajouter un article au panier
    @PostMapping("/add/{userId}")
    public Panier ajouterArticle(@PathVariable String userId, @RequestBody Article article) {
        return panierService.ajouterArticle(userId, article);
    }

    // 🔹 Voir le panier d’un utilisateur
    @GetMapping("/{userId}")
    public Optional<Panier> getPanierByUser(@PathVariable String userId) {
        return panierService.getPanierByUser(userId);
    }

    // 🔹 Supprimer un article du panier
    @DeleteMapping("/remove/{userId}/{articleId}")
    public Panier supprimerArticle(@PathVariable String userId, @PathVariable String articleId) {
        return panierService.supprimerArticle(userId, articleId);
    }

    // 🔹 Vider le panier
    @DeleteMapping("/clear/{userId}")
    public void viderPanier(@PathVariable String userId) {
        panierService.viderPanier(userId);
    }
}
