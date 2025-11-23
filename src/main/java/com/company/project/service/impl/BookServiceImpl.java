package com.company.project.service.impl;

import com.company.project.dao.BookDao;
import com.company.project.model.Book;
import com.company.project.service.BookService;
import com.company.project.core.AbstractService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
@Transactional
public class BookServiceImpl extends AbstractService<Book> implements BookService {
    @Autowired
    private BookDao bookDao;

    @Override
    public List<Book> findByCategory(String category) {
        return bookDao.selectByCategory(category);
    }

    @Override
    public List<Book> findTopSellers(Integer limit) {
        return bookDao.selectTopSellers(limit);
    }

    @Override
    public List<Book> findRecentlyPublished(Integer limit) {
        return bookDao.selectRecentlyPublished(limit);
    }
}