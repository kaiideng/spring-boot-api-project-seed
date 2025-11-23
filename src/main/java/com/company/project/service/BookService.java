package com.company.project.service;

import com.company.project.core.Service;
import com.company.project.model.Book;
import java.util.List;

public interface BookService extends Service<Book> {
    List<Book> findByCategory(String category);
    List<Book> findTopSellers(Integer limit);
    List<Book> findRecentlyPublished(Integer limit);
}