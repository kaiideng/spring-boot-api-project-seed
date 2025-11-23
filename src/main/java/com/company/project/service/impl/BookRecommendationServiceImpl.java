package com.company.project.service.impl;

import com.company.project.model.Book;
import com.company.project.model.User;
import com.company.project.model.UserBehavior;
import com.company.project.service.BookRecommendationService;
import com.company.project.service.BookService;
import com.company.project.service.UserService;
import com.company.project.service.UserBehaviorService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BookRecommendationServiceImpl implements BookRecommendationService {
    @Autowired
    private BookService bookService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private UserBehaviorService userBehaviorService;

    @Override
    public List<Book> recommendBooksForUser(Long userId, Integer limit) {
        // 获取用户行为数据
        List<UserBehavior> userBehaviors = userBehaviorService.findByUserId(userId);
        if (userBehaviors.isEmpty()) {
            // 如果没有用户行为数据，返回热门推荐
            return recommendTrendingBooks(limit);
        }

        // 分析用户行为，提取偏好
        Map<String, Integer> categoryPreferences = new HashMap<>();
        Map<String, Integer> authorPreferences = new HashMap<>();
        Map<Long, Integer> bookInterests = new HashMap<>();

        for (UserBehavior behavior : userBehaviors) {
            Book book = bookService.findById(behavior.getBookId());
            if (book != null) {
                // 根据行为类型调整权重
                int weight = behavior.getBehaviorType().equals("purchase") ? 3 : 1;
                
                // 更新分类偏好
                categoryPreferences.put(book.getCategory(), 
                    categoryPreferences.getOrDefault(book.getCategory(), 0) + weight);
                
                // 更新作者偏好
                authorPreferences.put(book.getAuthor(), 
                    authorPreferences.getOrDefault(book.getAuthor(), 0) + weight);
                
                // 更新书籍兴趣
                bookInterests.put(book.getId(), 
                    bookInterests.getOrDefault(book.getId(), 0) + weight);
            }
        }

        // 获取用户信息
        User user = userService.findById(userId);
        if (user != null && user.getUserType().equals("paid")) {
            // 付费用户增加权重
            categoryPreferences.replaceAll((k, v) -> v * 2);
            authorPreferences.replaceAll((k, v) -> v * 2);
            bookInterests.replaceAll((k, v) -> v * 2);
        }

        // 生成推荐列表
        Set<Book> recommendedBooks = new HashSet<>();

        // 添加相似书籍
        for (Map.Entry<Long, Integer> entry : bookInterests.entrySet()) {
            recommendedBooks.addAll(recommendSimilarBooks(entry.getKey(), limit / 3));
        }

        // 添加分类偏好书籍
        for (Map.Entry<String, Integer> entry : categoryPreferences.entrySet()) {
            recommendedBooks.addAll(bookService.findByCategory(entry.getKey()));
        }

        // 添加作者偏好书籍
        // （需要在BookDao中添加findByAuthor方法，这里暂时用分类代替）

        // 过滤掉用户已经读过的书籍
        Set<Long> readBookIds = userBehaviors.stream()
            .map(UserBehavior::getBookId)
            .collect(Collectors.toSet());
        recommendedBooks.removeIf(book -> readBookIds.contains(book.getId()));

        // 限制推荐数量
        return recommendedBooks.stream()
            .limit(limit)
            .collect(Collectors.toList());
    }

    @Override
    public List<Book> recommendBooksByUserType(String userType, Integer limit) {
        switch (userType) {
            case "new":
                // 新用户推荐热门书籍
                return recommendTrendingBooks(limit);
            case "old":
                // 老用户推荐个性化书籍（这里简化为热门书籍）
                return recommendTrendingBooks(limit);
            case "paid":
                // 付费用户推荐高价值书籍（这里简化为热门书籍）
                return recommendTrendingBooks(limit);
            default:
                return Collections.emptyList();
        }
    }

    @Override
    public List<Book> recommendSimilarBooks(Long bookId, Integer limit) {
        Book book = bookService.findById(bookId);
        if (book == null) {
            return Collections.emptyList();
        }
        // 推荐同分类的书籍
        return bookService.findByCategory(book.getCategory()).stream()
            .limit(limit)
            .collect(Collectors.toList());
    }

    @Override
    public List<Book> recommendTrendingBooks(Integer limit) {
        // 推荐热门书籍（这里用最新发布代替）
        return bookService.findRecentlyPublished(limit);
    }
}