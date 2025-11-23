package com.company.project.service;

import com.company.project.core.Service;
import com.company.project.model.MemberBenefit;
import java.util.List;
import java.util.Date;

public interface MemberBenefitService extends Service<MemberBenefit> {
    List<MemberBenefit> findApplicableBenefits(String userType, String region, String consumptionLevel, Date currentTime);
    List<MemberBenefit> findByBenefitType(String benefitType);
    List<MemberBenefit> findByTimeRange(Date startTime, Date endTime);
}