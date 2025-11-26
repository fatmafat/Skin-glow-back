package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.Categorie;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategorieRepository extends MongoRepository<Categorie, String> {
}
