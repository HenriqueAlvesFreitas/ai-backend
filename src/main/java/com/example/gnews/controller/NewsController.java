package com.example.gnews.controller;

import com.example.gnews.dto.NewsResponse;
import com.example.gnews.service.NewsService;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v4")
@RequiredArgsConstructor
public class NewsController {
    private final NewsService newsService;

    @GetMapping("/top-headlines")
    public ResponseEntity<NewsResponse> getTopHeadlines(
        @RequestParam(required = false) String category,
        @RequestParam(required = true) String lang,
        @RequestParam(required = false) String country,
        @RequestParam(required = false) Integer page,
        @RequestParam(required = false) Integer max,
        @RequestParam(required = true) String apikey) {
        
        log.info("GET /top-headlines - category={}, lang={}, country={}, page={}, max={}", 
            category, lang, country, page, max);
        
        NewsResponse response = newsService.getTopHeadlines(
            Optional.ofNullable(category),
            lang,
            Optional.ofNullable(country),
            Optional.ofNullable(page),
            Optional.ofNullable(max),
            Optional.ofNullable(apikey)
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<NewsResponse> search(
        @RequestParam(required = true) String q,
        @RequestParam(required = true) String lang,
        @RequestParam(required = false) Integer page,
        @RequestParam(required = false) Integer max,
        @RequestParam(required = true) String apikey) {
        
        log.info("GET /search - q={}, lang={}, page={}, max={}", q, lang, page, max);
        
        NewsResponse response = newsService.search(
            q,
            lang,
            Optional.ofNullable(page),
            Optional.ofNullable(max),
            Optional.ofNullable(apikey)
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
