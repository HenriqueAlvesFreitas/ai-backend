package com.example.gnews.controller;

import com.example.gnews.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v4")
@RequiredArgsConstructor
public class DebugController {
    
    private final ArticleRepository articleRepository;

    @GetMapping("/debug/status")
    public ResponseEntity<String> getDebugStatus() {
        int count = articleRepository.getTotalCount();
        return ResponseEntity.ok(
            "Articles loaded: " + count + "\n" +
            "Total available: " + articleRepository.findAll().size()
        );
    }
}
