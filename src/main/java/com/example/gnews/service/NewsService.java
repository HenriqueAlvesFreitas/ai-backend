package com.example.gnews.service;

import com.example.gnews.domain.Article;
import com.example.gnews.domain.Category;
import com.example.gnews.dto.ArticleDTO;
import com.example.gnews.dto.NewsResponse;
import com.example.gnews.exception.InvalidApiKeyException;
import com.example.gnews.exception.InvalidParameterException;
import com.example.gnews.mapper.ArticleMapper;
import com.example.gnews.repository.ArticleRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsService {
    private final ArticleRepository articleRepository;
    private final ArticleMapper articleMapper;

    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int MIN_PAGE = 1;

    public NewsResponse getTopHeadlines(
        Optional<String> category,
        String lang,
        Optional<String> country,
        Optional<Integer> page,
        Optional<Integer> max,
        Optional<String> apiKey) {
        
        validateApiKey(apiKey);
        validateLanguage(lang);
        
        if (category.isPresent() && !Category.isValid(category.get())) {
            throw new InvalidParameterException(
                "Invalid category: " + category.get()
            );
        }

        List<Article> articles = articleRepository.findAll();

        // Filter by category if provided
        if (category.isPresent()) {
            articles = articles.stream()
                .filter(article -> article.matchesCategory(category.get()))
                .collect(Collectors.toList());
        }

        return applyPaginationAndBuild(articles, page, max);
    }

    public NewsResponse search(
        String query,
        String lang,
        Optional<Integer> page,
        Optional<Integer> max,
        Optional<String> apiKey) {
        
        validateApiKey(apiKey);
        validateLanguage(lang);
        
        if (query == null || query.trim().isEmpty()) {
            throw new InvalidParameterException(
                "Search query 'q' is required and cannot be empty"
            );
        }

        List<Article> articles = articleRepository.findAll();

        // Filter by search query (case-insensitive on title and description)
        articles = articles.stream()
            .filter(article -> article.matchesSearchQuery(query))
            .collect(Collectors.toList());

        return applyPaginationAndBuild(articles, page, max);
    }

    private NewsResponse applyPaginationAndBuild(
        List<Article> articles,
        Optional<Integer> page,
        Optional<Integer> max) {
        
        int pageSize = max.orElse(DEFAULT_PAGE_SIZE);
        int pageNumber = page.orElse(MIN_PAGE);

        // Normalize invalid pagination values
        if (pageSize <= 0) {
            pageSize = DEFAULT_PAGE_SIZE;
        }
        if (pageNumber < MIN_PAGE) {
            pageNumber = MIN_PAGE;
        }

        int totalArticles = articles.size();

        // Calculate pagination
        int startIndex = (pageNumber - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, articles.size());

        List<ArticleDTO> pageArticles;
        if (startIndex >= articles.size()) {
            pageArticles = List.of();
        } else {
            pageArticles = articles.subList(startIndex, endIndex)
                .stream()
                .map(articleMapper::toDTO)
                .collect(Collectors.toList());
        }

        NewsResponse response = new NewsResponse();
        response.setTotalArticles(totalArticles);
        response.setArticles(pageArticles);

        return response;
    }

    private void validateApiKey(Optional<String> apiKey) {
        if (apiKey.isEmpty() || apiKey.get().trim().isEmpty()) {
            throw new InvalidApiKeyException(
                "API key is required. Provide it as 'apikey' parameter."
            );
        }
    }

    private void validateLanguage(String lang) {
        if (lang == null || lang.trim().isEmpty()) {
            throw new InvalidParameterException(
                "Language 'lang' is required and cannot be empty"
            );
        }
    }
}
