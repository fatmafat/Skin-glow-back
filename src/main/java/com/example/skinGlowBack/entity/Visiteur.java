package com.example.skinGlowBack.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "visiteurs")
public class Visiteur {

    @Id
    private String id;
    private String nom;
    private String email;
    private String message;
    private Date date; // ✅ date d'envoi

    public Visiteur() {}

    public Visiteur(String id, String nom, String email, String message, Date date) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.message = message;
        this.date = date;
    }

    public Visiteur(Object o, String s, String mail, String s1) {
    }

    // --- Getters & Setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}
