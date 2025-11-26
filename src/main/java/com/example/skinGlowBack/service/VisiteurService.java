package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Visiteur;
import com.example.skinGlowBack.repository.VisiteurRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisiteurService {

    private final VisiteurRepo visiteurRepo;

    public VisiteurService(VisiteurRepo visiteurRepo) {
        this.visiteurRepo = visiteurRepo;
    }

    public Visiteur save(Visiteur visiteur) {
        return visiteurRepo.save(visiteur);
    }

    public List<Visiteur> getAll() {
        return visiteurRepo.findAll();
    }

    public void delete(String id) {
        visiteurRepo.deleteById(id);
    }
}
