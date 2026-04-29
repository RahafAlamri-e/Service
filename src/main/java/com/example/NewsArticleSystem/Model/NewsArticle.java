package com.example.NewsArticleSystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {
    @NotEmpty(message = "ID should not be empty!")
    private String id;

    @NotEmpty(message = "Title should not be empty!")
    @Size(max = 100, message = "Title should not exceed 100 letters!")
    private String title;

    @NotEmpty(message = "Author should not be empty")
    @Size(min = 5, max = 20, message = "Author must be more than 4 characters and maximum 20 characters")
    private String author;

    @NotEmpty(message = "Content should not be empty!")
    @Size(min = 201, message = "Content should be more than 200 letters!")
    private String content;

    @NotEmpty(message = "Category should not be empty!")
    @Pattern(regexp = "^(politics|sports|technology)$", message = "Category Must be politics or sports or technology")
    private String category;

    @NotEmpty(message = "Image Url should not be empty!")
    private String imageUrl;

    @AssertFalse(message = "isPublished should be false")
    private boolean isPublished;

    private LocalDate publishDate;
}
