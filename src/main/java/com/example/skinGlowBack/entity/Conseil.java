package com.example.skinGlowBack.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "conseil")
public class Conseil {

    @Id
    private String id;
    private String titre;
    private String contenu;
    private String typePeau;
    private String imageUrl;

    public Conseil() {}

    public Conseil(String id, String titre, String contenu, String typePeau, String imageUrl) {
        this.id = id;
        this.titre = titre;
        this.contenu = contenu;
        this.typePeau = typePeau;
        this.imageUrl = imageUrl;
    }

    // --- Getters & Setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }

    public String getTypePeau() { return typePeau; }
    public void setTypePeau(String typePeau) { this.typePeau = typePeau; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    @Override
    public String toString() {
        return "Conseil{" +
                "id='" + id + '\'' +
                ", titre='" + titre + '\'' +
                ", contenu='" + contenu + '\'' +
                ", typePeau='" + typePeau + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
