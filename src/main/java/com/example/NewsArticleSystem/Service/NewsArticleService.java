package com.example.NewsArticleSystem.Service;

import com.example.NewsArticleSystem.Model.NewsArticle;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticleService {
    ArrayList<NewsArticle> newsArticles = new ArrayList<>();


    public ArrayList<NewsArticle> getNewsArticles(){
        return newsArticles;
    }

    public void addArticle(NewsArticle newsArticle){
        newsArticles.add(newsArticle);
    }

    public boolean updateArticle(String id, NewsArticle newsArticle){
        for (int i = 0; i<newsArticles.size(); i++){
            if (newsArticles.get(i).getId().equalsIgnoreCase(id)){
                newsArticles.set(i,newsArticle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteArticle(String id){
        for (int i = 0; i<newsArticles.size();i++){
            if (newsArticles.get(i).getId().equalsIgnoreCase(id)){
                newsArticles.remove(i);
                return true;
            }
        }
        return false;
    }


    public String publishArticle(String id) {
        for (NewsArticle article : newsArticles) {
            if (article.getId().equalsIgnoreCase(id)) {
                if (article.isPublished()) {
                    return "already_published";
                }
                article.setPublished(true);
                article.setPublishDate(LocalDate.now());
                return "published";
            }
        }

        return "not_found";
    }


    public ArrayList<NewsArticle> getPublishedArticles() {
        ArrayList<NewsArticle> publishedArticles = new ArrayList<>();

        for (NewsArticle article : newsArticles) {
            if (article.isPublished()) {
                publishedArticles.add(article);
            }
        }
        return publishedArticles;
    }

    public ArrayList<NewsArticle> getArticlesByCategory(String category) {
        ArrayList<NewsArticle> articlesByCategory = new ArrayList<>();

        for (NewsArticle article : newsArticles) {
            if (article.getCategory().equalsIgnoreCase(category)) {
                articlesByCategory.add(article);
            }
        }
        return articlesByCategory;
    }
}

