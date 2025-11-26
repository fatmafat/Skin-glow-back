package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User, String> {

    User findByEmail(String email);
    User findByEmailAndMotDePasse(String email, String motDePasse);
}

