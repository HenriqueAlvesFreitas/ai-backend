package com.example.gnews.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsResponse {
    @JsonProperty("totalArticles")
    private int totalArticles;

    @JsonProperty("articles")
    private List<ArticleDTO> articles;
}
