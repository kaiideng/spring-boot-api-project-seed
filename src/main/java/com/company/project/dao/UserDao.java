package com.company.project.dao;

import tk.mybatis.mapper.common.Mapper;
import com.company.project.model.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserDao extends Mapper<User> {
    List<User> selectByUserType(@Param("userType") String userType);
    List<User> selectByRegion(@Param("region") String region);
    List<User> selectByConsumptionLevel(@Param("consumptionLevel") String consumptionLevel);
}