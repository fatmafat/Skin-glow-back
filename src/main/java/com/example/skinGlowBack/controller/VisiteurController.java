package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Visiteur;
import com.example.skinGlowBack.service.VisiteurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visiteurs")
@CrossOrigin(origins = "*")
public class VisiteurController {

    private final VisiteurService visiteurService;

    public VisiteurController(VisiteurService visiteurService) {
        this.visiteurService = visiteurService;
    }

    // 🔹 Ajouter un visiteur
    @PostMapping("/save")
    public Visiteur saveVisiteur(@RequestBody Visiteur visiteur) {
        return visiteurService.save(visiteur);
    }

    // 🔹 Afficher tous les visiteurs
    @GetMapping("/all")
    public List<Visiteur> getAllVisiteurs() {
        return visiteurService.getAll();
    }

    // 🔹 Supprimer un visiteur
    @DeleteMapping("/{id}")
    public String deleteVisiteur(@PathVariable String id) {
        visiteurService.delete(id);
        return "✅ Message supprimé avec succès";
    }
}
