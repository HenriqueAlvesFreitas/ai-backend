package com.example.gnews.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    private String title;
    private String description;
    private String content;
    private String url;
    private String image;
    
    @JsonProperty("publishedAt")
    private String publishedAt;
    
    private Source source;
    private String category;

    public boolean matchesSearchQuery(String query) {
        String lowerQuery = query.toLowerCase();
        return (title != null && title.toLowerCase().contains(lowerQuery)) ||
               (description != null && description.toLowerCase().contains(lowerQuery));
    }

    public boolean matchesCategory(String category) {
        return this.category != null && this.category.equalsIgnoreCase(category);
    }
}
