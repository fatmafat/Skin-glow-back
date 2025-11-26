package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Commande;
import com.example.skinGlowBack.service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/commande")
public class CommandeController {

    @Autowired
    private CommandeService commandeService;

    // Passer une commande
    @PostMapping("/passer/{userId}")
    public Commande passerCommande(@PathVariable String userId) {
        return commandeService.passerCommande(userId);
    }

    // Historique des commandes
    @GetMapping("/historique/{userId}")
    public List<Commande> getHistoriqueCommandes(@PathVariable String userId) {
        return commandeService.getHistoriqueCommandes(userId);
    }
}
