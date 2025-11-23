package com.company.project.dao;

import tk.mybatis.mapper.common.Mapper;
import com.company.project.model.MemberBenefit;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

public interface MemberBenefitDao extends Mapper<MemberBenefit> {
    List<MemberBenefit> selectApplicableBenefits(
            @Param("userType") String userType,
            @Param("region") String region,
            @Param("consumptionLevel") String consumptionLevel,
            @Param("currentTime") Date currentTime
    );
    List<MemberBenefit> selectByBenefitType(@Param("benefitType") String benefitType);
    List<MemberBenefit> selectByTimeRange(
            @Param("startTime") Date startTime,
            @Param("endTime") Date endTime
    );
}