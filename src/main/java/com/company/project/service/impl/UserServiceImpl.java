package com.company.project.service.impl;

import com.company.project.dao.UserDao;
import com.company.project.model.User;
import com.company.project.service.UserService;
import com.company.project.core.AbstractService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl extends AbstractService<User> implements UserService {
    @Autowired
    private UserDao userDao;

    @Override
    public List<User> findByUserType(String userType) {
        return userDao.selectByUserType(userType);
    }

    @Override
    public List<User> findByRegion(String region) {
        return userDao.selectByRegion(region);
    }

    @Override
    public List<User> findByConsumptionLevel(String consumptionLevel) {
        return userDao.selectByConsumptionLevel(consumptionLevel);
    }
}