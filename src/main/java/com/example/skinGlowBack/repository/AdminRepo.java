package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.Admin;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepo extends MongoRepository<Admin, String> {
    Optional<Admin> findByEmail(String email); // utile pour l’authentification
}
