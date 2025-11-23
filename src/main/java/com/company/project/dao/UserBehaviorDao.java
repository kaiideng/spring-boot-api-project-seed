package com.company.project.dao;

import tk.mybatis.mapper.common.Mapper;
import com.company.project.model.UserBehavior;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserBehaviorDao extends Mapper<UserBehavior> {
    List<UserBehavior> selectByUserId(@Param("userId") Long userId);
    List<UserBehavior> selectByUserIdAndBehaviorType(@Param("userId") Long userId, @Param("behaviorType") String behaviorType);
    List<UserBehavior> selectByBookId(@Param("bookId") Long bookId);
}