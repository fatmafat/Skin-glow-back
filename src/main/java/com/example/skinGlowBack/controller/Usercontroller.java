package com.example.skinGlowBack.controller;

import com.example.skinGlowBack.entity.User;
import com.example.skinGlowBack.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/user")
public class Usercontroller {

    @Autowired
    private UserService userService;

    // 🔹 Inscription
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user);
    }

    // 🔹 Connexion
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String motDePasse) {
        return userService.login(email, motDePasse);
    }

    // 🔹 Modifier profil
    @PutMapping("/{id}")
    public String updateProfile(@PathVariable String id, @RequestBody User user) {
        return userService.updateProfile(id, user);
    }
}
