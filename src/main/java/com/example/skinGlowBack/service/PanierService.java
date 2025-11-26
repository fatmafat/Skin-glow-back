package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Article;
import com.example.skinGlowBack.entity.Panier;
import com.example.skinGlowBack.repository.PanierRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PanierService {

    @Autowired
    private PanierRepo panierRepo;

    // 🔹 Ajouter un article dans le panier (crée le panier s’il n’existe pas)
    public Panier ajouterArticle(String userId, Article article) {
        Optional<Panier> panierOpt = panierRepo.findByUserId(userId);
        Panier panier;

        if (panierOpt.isPresent()) {
            panier = panierOpt.get();
        } else {
            panier = new Panier(userId); // ✅ crée automatiquement un panier vide
        }

        panier.getArticles().add(article);
        panier.calculerTotal();
        return panierRepo.save(panier);
    }

    // 🔹 Voir le panier d’un utilisateur
    public Optional<Panier> getPanierByUser(String userId) {
        return panierRepo.findByUserId(userId);
    }

    // 🔹 Supprimer un article du panier
    public Panier supprimerArticle(String userId, String articleId) {
        Optional<Panier> panierOpt = panierRepo.findByUserId(userId);
        if (panierOpt.isEmpty()) return null;

        Panier panier = panierOpt.get();
        panier.getArticles().removeIf(a -> a.getId().equals(articleId));
        panier.calculerTotal();
        return panierRepo.save(panier);
    }

    // 🔹 Vider complètement le panier
    public void viderPanier(String userId) {
        panierRepo.findByUserId(userId).ifPresent(panierRepo::delete);
    }

    public void deletePanier(String id) {
    }
}
