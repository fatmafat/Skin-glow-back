package com.example.skinGlowBack.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;
import java.util.Date;

@Document(collection = "commandes")
public class Commande {

    @Id
    private String id;
    private String userId;
    private List<Article> articles; // Articles commandés
    private double total;
    private Date dateCommande;

    public Commande() {}

    public Commande(String id, String userId, List<Article> articles) {
        this.id = id;
        this.userId = userId;
        this.articles = articles;
        this.total = calculerTotal();
        this.dateCommande = new Date();
    }

    // Calcul du total
    public double calculerTotal() {
        return articles != null ? articles.stream().mapToDouble(Article::getPrix).sum() : 0;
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

    public Date getDateCommande() { return dateCommande; }
    public void setDateCommande(Date dateCommande) { this.dateCommande = dateCommande; }
}
