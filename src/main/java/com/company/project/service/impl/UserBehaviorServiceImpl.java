package com.company.project.service.impl;

import com.company.project.dao.UserBehaviorDao;
import com.company.project.model.UserBehavior;
import com.company.project.service.UserBehaviorService;
import com.company.project.core.AbstractService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
@Transactional
public class UserBehaviorServiceImpl extends AbstractService<UserBehavior> implements UserBehaviorService {
    @Autowired
    private UserBehaviorDao userBehaviorDao;

    @Override
    public List<UserBehavior> findByUserId(Long userId) {
        return userBehaviorDao.selectByUserId(userId);
    }

    @Override
    public List<UserBehavior> findByUserIdAndBehaviorType(Long userId, String behaviorType) {
        return userBehaviorDao.selectByUserIdAndBehaviorType(userId, behaviorType);
    }

    @Override
    public List<UserBehavior> findByBookId(Long bookId) {
        return userBehaviorDao.selectByBookId(bookId);
    }
}