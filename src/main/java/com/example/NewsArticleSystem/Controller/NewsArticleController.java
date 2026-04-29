package com.example.NewsArticleSystem.Controller;

import com.example.NewsArticleSystem.Api.ApiResponse;
import com.example.NewsArticleSystem.Model.NewsArticle;
import com.example.NewsArticleSystem.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {
    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            String mass = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(mass);
        }
        newsArticleService.addArticle(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("Article Added Successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            String mass = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(mass);
        }
        if (newsArticleService.updateArticle(id, newsArticle)){
            return ResponseEntity.status(200).body(new ApiResponse("Article Updated Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article Not Found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable String id){
        if (newsArticleService.deleteArticle(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Article Deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article Not Found"));
    }


    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishArticle(@PathVariable String id) {
        String result = newsArticleService.publishArticle(id);
        switch (result) {
            case "published":
                return ResponseEntity.status(200).body(new ApiResponse("Article Published Successfully"));

            case "already_published":
                return ResponseEntity.status(400).body(new ApiResponse("Article is already published"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Article Not Found"));
        }
    }

    @GetMapping("/published")
    public ResponseEntity<?> getPublishedArticles() {
        if (newsArticleService.getPublishedArticles() == null){
            return ResponseEntity.status(400).body(new ApiResponse("There is no Articles Published"));
        }

        return ResponseEntity.status(200).body(newsArticleService.getPublishedArticles());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getArticlesByCategory(@PathVariable String category) {
        if (!category.equalsIgnoreCase("technology") && !category.equalsIgnoreCase("sports") && !category.equalsIgnoreCase("politics")){
            return ResponseEntity.status(400).body(new ApiResponse("Category Must be technology, sports or politics"));
        }

        ArrayList<NewsArticle> categoryArticle = newsArticleService.getArticlesByCategory(category);
        if (categoryArticle.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("There is no Articles in this Category"));
        }
        return ResponseEntity.status(200).body(categoryArticle);
    }


}
