package com.example.skinGlowBack.service;

import com.example.skinGlowBack.entity.User;
import com.example.skinGlowBack.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    // 🔹 1. Inscription (ajouter un utilisateur)
    public String register(User user) {
        // Vérifie si l'email existe déjà
        if (userRepo.findByEmail(user.getEmail()) != null) {
            return "❌ Email déjà utilisé !";
        }
        userRepo.save(user);
        return "✅ Inscription réussie !";
    }

    // 🔹 2. Connexion (vérifier email + mot de passe)
    public String login(String email, String motDePasse) {
        User existingUser = userRepo.findByEmail(email);
        if (existingUser != null && existingUser.getMotDePasse().equals(motDePasse)) {
            return "✅ Connexion réussie !";
        }
        return "❌ Email ou mot de passe incorrect.";
    }

    // 🔹 3. Modifier le profil
    public String updateProfile(String idUser, User updatedUser) {
        User existingUser = userRepo.findById(idUser).orElse(null);
        if (existingUser == null) {
            return "❌ Utilisateur introuvable.";
        }

        existingUser.setNom(updatedUser.getNom());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setMotDePasse(updatedUser.getMotDePasse());
        existingUser.setTelephone(updatedUser.getTelephone());
        userRepo.save(existingUser);

        return "✅ Profil mis à jour avec succès.";
    }
}
