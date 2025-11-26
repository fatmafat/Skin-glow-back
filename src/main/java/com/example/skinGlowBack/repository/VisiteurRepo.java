package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.Visiteur;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VisiteurRepo extends MongoRepository<Visiteur, String> {
}
