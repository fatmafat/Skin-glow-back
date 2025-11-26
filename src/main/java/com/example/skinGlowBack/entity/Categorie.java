package com.example.skinGlowBack.entity;



import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "categories")
public class Categorie {

    @Id
    private String id;
    private String nom;      // ex: "Visage", "Corps", "Cheveux"
    private String type;     // ex: "soin", "peau", "cheveux"
    private String description;

    public Categorie() {}

    public Categorie(String nom, String type, String description) {
        this.nom = nom;
        this.type = type;
        this.description = description;
    }

    public Categorie(Object o, String corps) {
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
