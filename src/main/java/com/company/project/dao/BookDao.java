package com.company.project.dao;

import tk.mybatis.mapper.common.Mapper;
import com.company.project.model.Book;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BookDao extends Mapper<Book> {
    List<Book> selectByCategory(@Param("category") String category);
    List<Book> selectTopSellers(@Param("limit") Integer limit);
    List<Book> selectRecentlyPublished(@Param("limit") Integer limit);
}