package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Commande;
import com.example.skinGlowBack.entity.Panier; // ✅ important
import com.example.skinGlowBack.repository.CommandeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepo commandeRepo;

    @Autowired
    private PanierService panierService;

    // 🔹 Passer une commande depuis le panier de l'utilisateur
    public Commande passerCommande(String userId) {
        Panier panier = panierService.getPanierByUser(userId)
                .orElseThrow(() -> new RuntimeException("Panier introuvable pour cet utilisateur."));

        // Créer une nouvelle commande à partir du panier
        Commande commande = new Commande();
        commande.setUserId(userId);
        commande.setArticles(panier.getArticles());
        commande.setTotal(panier.calculerTotal());
        commande.setDateCommande(new java.util.Date());

        // 🔹 Enregistrer la commande dans MongoDB
        Commande savedCommande = commandeRepo.save(commande);

        // 🔹 Supprimer le panier après passage de la commande
        panierService.deletePanier(panier.getId()); // ✅ ne retourne rien, donc on l'appelle seule

        return savedCommande; // ✅ on retourne la commande enregistrée
    }

    // 🔹 Historique des commandes d'un utilisateur
    public List<Commande> getHistoriqueCommandes(String userId) {
        return commandeRepo.findByUserId(userId);
    }
}
