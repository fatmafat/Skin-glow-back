package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.Commande;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CommandeRepo extends MongoRepository<Commande, String> {
    List<Commande> findByUserId(String userId);
}
