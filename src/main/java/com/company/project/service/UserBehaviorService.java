package com.company.project.service;

import com.company.project.core.Service;
import com.company.project.model.UserBehavior;
import java.util.List;

public interface UserBehaviorService extends Service<UserBehavior> {
    List<UserBehavior> findByUserId(Long userId);
    List<UserBehavior> findByUserIdAndBehaviorType(Long userId, String behaviorType);
    List<UserBehavior> findByBookId(Long bookId);
}