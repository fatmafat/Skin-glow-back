package com.example.skinGlowBack.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "paniers")
public class Panier {

    @Id
    private String id;
    private String userId; // l'utilisateur propriétaire du panier
    private List<Article> articles = new ArrayList<>();
    private double total;

    public Panier() {}

    public Panier(String userId) {
        this.userId = userId;
        this.articles = new ArrayList<>();
        this.total = 0;
    }

    // Calcul automatique du total
    public double calculerTotal() {
        this.total = articles.stream().mapToDouble(Article::getPrix).sum();
        return 0;
    }

    // --- Getters & Setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public List<Article> getArticles() { return articles; }
    public void setArticles(List<Article> articles) { this.articles = articles; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
