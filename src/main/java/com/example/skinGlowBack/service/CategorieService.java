package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Categorie;
import com.example.skinGlowBack.repository.CategorieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public Categorie addCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    public List<Categorie> getAll() {
        return categorieRepository.findAll();
    }

    public void deleteCategorie(String id) {
        categorieRepository.deleteById(id);
    }
}
