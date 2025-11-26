package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.Admin;
import com.example.skinGlowBack.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // 🔹 Ajouter ou modifier un admin
    @PostMapping("/save")
    public Admin save(@RequestBody Admin admin) {
        return adminService.save(admin);
    }

    // 🔹 Afficher tous les admins
    @GetMapping("/all")
    public List<Admin> getAll() {
        return adminService.getAll();
    }

    // 🔹 Supprimer un admin
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        adminService.delete(id);
    }

    // 🔹 Rechercher un admin par email
    @GetMapping("/email/{email}")
    public Optional<Admin> getByEmail(@PathVariable String email) {
        return adminService.getByEmail(email);
    }
}
