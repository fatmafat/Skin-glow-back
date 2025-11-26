package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Conseil;
import com.example.skinGlowBack.service.ConseilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/conseils")
@CrossOrigin(origins = "*")
public class ConseilController {

    @Autowired
    private ConseilService conseilService;

    // 🔹 Afficher tous les conseils
    @GetMapping("/all")
    public List<Conseil> getAll() {
        return conseilService.getAll();
    }

    // 🔹 Afficher les conseils selon le type de peau
    @GetMapping("/type/{typePeau}")
    public List<Conseil> getByTypePeau(@PathVariable String typePeau) {
        return conseilService.getByTypePeau(typePeau);
    }

    // 🔹 Rechercher un conseil par titre
    @GetMapping("/search")
    public List<Conseil> search(@RequestParam String titre) {
        return conseilService.searchByTitre(titre);
    }
}
