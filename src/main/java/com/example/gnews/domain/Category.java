package com.example.gnews.domain;

public final class Category {
    public static final String GENERAL = "general";
    public static final String WORLD = "world";
    public static final String BUSINESS = "business";
    public static final String TECHNOLOGY = "technology";
    public static final String ENTERTAINMENT = "entertainment";
    public static final String SPORTS = "sports";
    public static final String HEALTH = "health";
    public static final String SCIENCE = "science";

    private Category() {
        throw new AssertionError("Cannot instantiate utility class");
    }

    public static boolean isValid(String category) {
        return category != null && (
            category.equals(GENERAL) ||
            category.equals(WORLD) ||
            category.equals(BUSINESS) ||
            category.equals(TECHNOLOGY) ||
            category.equals(ENTERTAINMENT) ||
            category.equals(SPORTS) ||
            category.equals(HEALTH) ||
            category.equals(SCIENCE)
        );
    }
}
