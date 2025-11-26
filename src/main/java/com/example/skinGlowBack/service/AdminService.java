package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.Admin;
import com.example.skinGlowBack.repository.AdminRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepo adminRepo;

    public AdminService(AdminRepo adminRepo) {
        this.adminRepo = adminRepo;
    }

    // 🔹 Créer ou modifier un admin
    public Admin save(Admin admin) {
        return adminRepo.save(admin);
    }

    // 🔹 Voir tous les admins
    public List<Admin> getAll() {
        return adminRepo.findAll();
    }

    // 🔹 Supprimer un admin
    public void delete(String id) {
        adminRepo.deleteById(id);
    }

    // 🔹 Rechercher par email (utile pour connexion)
    public Optional<Admin> getByEmail(String email) {
        return adminRepo.findByEmail(email);
    }
}
