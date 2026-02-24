package com.example.gnews.repository;

import com.example.gnews.domain.Article;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class ArticleRepository {
    private final List<Article> articles;

    public ArticleRepository(ObjectMapper objectMapper, ResourceLoader resourceLoader) {
        this.articles = new ArrayList<>();
        loadArticles(objectMapper, resourceLoader);
    }

    private void loadArticles(ObjectMapper objectMapper, ResourceLoader resourceLoader) {
        try {
            var resource = resourceLoader.getResource("classpath:data/articles.json");
            
            if (!resource.exists()) {
                log.error("Articles JSON file not found at classpath:data/articles.json");
                return;
            }

            List<Article> loadedArticles = objectMapper.readValue(
                resource.getInputStream(),
                new TypeReference<List<Article>>() {}
            );
            
            articles.addAll(loadedArticles);
            log.info("Successfully loaded {} articles from JSON file", articles.size());
        } catch (Exception e) {
            log.error("Error loading articles from JSON file", e);
            e.printStackTrace();
        }
    }

    public List<Article> findAll() {
        return new ArrayList<>(articles);
    }

    public int getTotalCount() {
        return articles.size();
    }
}
