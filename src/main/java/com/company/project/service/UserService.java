package com.company.project.service;

import com.company.project.core.Service;
import com.company.project.model.User;
import java.util.List;

public interface UserService extends Service<User> {
    List<User> findByUserType(String userType);
    List<User> findByRegion(String region);
    List<User> findByConsumptionLevel(String consumptionLevel);
}