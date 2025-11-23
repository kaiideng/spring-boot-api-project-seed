package com.company.project.service;

import com.company.project.model.Book;
import java.util.List;

public interface BookRecommendationService {
    List<Book> recommendBooksForUser(Long userId, Integer limit);
    List<Book> recommendBooksByUserType(String userType, Integer limit);
    List<Book> recommendSimilarBooks(Long bookId, Integer limit);
    List<Book> recommendTrendingBooks(Integer limit);
}