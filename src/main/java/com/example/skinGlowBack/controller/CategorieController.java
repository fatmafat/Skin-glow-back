package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Categorie;
import com.example.skinGlowBack.service.CategorieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "*")
public class CategorieController {

    private final CategorieService categorieService;

    public CategorieController(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @PostMapping("/add")
    public Categorie add(@RequestBody Categorie categorie) {
        return categorieService.addCategorie(categorie);
    }

    @GetMapping("/all")
    public List<Categorie> getAll() {
        return categorieService.getAll();
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        categorieService.deleteCategorie(id);
        return "Catégorie supprimée";
    }
}
