package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Conseil;
import com.example.skinGlowBack.repository.ConseilRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConseilService {

    private final ConseilRepo conseilRepo;

    public ConseilService(ConseilRepo conseilRepo) {
        this.conseilRepo = conseilRepo;
    }

    // 🔹 Récupérer tous les conseils
    public List<Conseil> getAll() {
        return conseilRepo.findAll();
    }

    // 🔹 Récupérer les conseils selon le type de peau
    public List<Conseil> getByTypePeau(String typePeau) {
        return conseilRepo.findByTypePeau(typePeau);
    }

    // 🔹 Rechercher un conseil par titre
    public List<Conseil> searchByTitre(String titre) {
        return conseilRepo.findAll().stream()
                .filter(c -> c.getTitre().toLowerCase().contains(titre.toLowerCase()))
                .toList();
    }
}
