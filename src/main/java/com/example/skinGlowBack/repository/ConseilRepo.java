package com.example.skinGlowBack.repository;

import com.example.skinGlowBack.entity.Conseil;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ConseilRepo extends MongoRepository<Conseil, String> {
    List<Conseil> findByTypePeau(String typePeau);
}
