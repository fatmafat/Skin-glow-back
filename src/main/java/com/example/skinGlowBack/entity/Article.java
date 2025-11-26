package com.example.skinGlowBack.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "articles")
public class Article {

    @Id
    private String id;       // 🔹 Identifiant unique
    private String nom;
    private double prix;
    private int quantite;    // 🔹 Quantité dans le panier

    public Article() {}

    public Article(String id, String nom, double prix, int quantite) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }

    public Article(Object o, String crèmeHydratante, String pourPeauSèche, double v, String image) {
    }

    // --- Getters & Setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrix() { return prix * quantite; } // 🔹 retourne le prix total selon la quantité
    public void setPrix(double prix) { this.prix = prix; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}
