package com.example.skinGlowBack.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.skinGlowBack.entity.Article;

public interface ArticleRepo extends MongoRepository<Article, String> {
}
