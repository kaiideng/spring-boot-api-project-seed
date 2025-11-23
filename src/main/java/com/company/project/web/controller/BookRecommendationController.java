package com.company.project.web.controller;

import com.company.project.core.Result;
import com.company.project.core.ResultGenerator;
import com.company.project.model.Book;
import com.company.project.service.BookRecommendationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
public class BookRecommendationController {
    @Autowired
    private BookRecommendationService bookRecommendationService;

    @GetMapping("/api/recommend/user/{userId}")
    public Result recommendBooksForUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "10") Integer limit
    ) {
        List<Book> books = bookRecommendationService.recommendBooksForUser(userId, limit);
        return ResultGenerator.genSuccessResult(books);
    }

    @GetMapping("/api/recommend/user-type/{userType}")
    public Result recommendBooksByUserType(
            @PathVariable String userType,
            @RequestParam(defaultValue = "10") Integer limit
    ) {
        List<Book> books = bookRecommendationService.recommendBooksByUserType(userType, limit);
        return ResultGenerator.genSuccessResult(books);
    }

    @GetMapping("/api/recommend/similar/{bookId}")
    public Result recommendSimilarBooks(
            @PathVariable Long bookId,
            @RequestParam(defaultValue = "10") Integer limit
    ) {
        List<Book> books = bookRecommendationService.recommendSimilarBooks(bookId, limit);
        return ResultGenerator.genSuccessResult(books);
    }

    @GetMapping("/api/recommend/trending")
    public Result recommendTrendingBooks(
            @RequestParam(defaultValue = "10") Integer limit
    ) {
        List<Book> books = bookRecommendationService.recommendTrendingBooks(limit);
        return ResultGenerator.genSuccessResult(books);
    }
}