package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.Panier;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface PanierRepo extends MongoRepository<Panier, String> {
    Optional<Panier> findByUserId(String userId);
}
