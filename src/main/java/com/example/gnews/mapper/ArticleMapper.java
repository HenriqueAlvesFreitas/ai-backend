package com.example.gnews.mapper;

import com.example.gnews.domain.Article;
import com.example.gnews.dto.ArticleDTO;
import com.example.gnews.dto.SourceDTO;
import org.springframework.stereotype.Component;

@Component
public class ArticleMapper {

    public ArticleDTO toDTO(Article article) {
        if (article == null) {
            return null;
        }

        ArticleDTO dto = new ArticleDTO();
        dto.setTitle(article.getTitle());
        dto.setDescription(article.getDescription());
        dto.setContent(article.getContent());
        dto.setUrl(article.getUrl());
        dto.setImage(article.getImage());
        
        if (article.getPublishedAt() != null) {
            dto.setPublishedAt(article.getPublishedAt().toString());
        }

        if (article.getSource() != null) {
            SourceDTO sourceDTO = new SourceDTO();
            sourceDTO.setName(article.getSource().getName());
            sourceDTO.setUrl(article.getSource().getUrl());
            dto.setSource(sourceDTO);
        }

        return dto;
    }
}
