package com.company.project.service.impl;

import com.company.project.dao.MemberBenefitDao;
import com.company.project.model.MemberBenefit;
import com.company.project.service.MemberBenefitService;
import com.company.project.core.AbstractService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Date;

@Service
@Transactional
public class MemberBenefitServiceImpl extends AbstractService<MemberBenefit> implements MemberBenefitService {
    @Autowired
    private MemberBenefitDao memberBenefitDao;

    @Override
    public List<MemberBenefit> findApplicableBenefits(String userType, String region, String consumptionLevel, Date currentTime) {
        return memberBenefitDao.selectApplicableBenefits(userType, region, consumptionLevel, currentTime);
    }

    @Override
    public List<MemberBenefit> findByBenefitType(String benefitType) {
        return memberBenefitDao.selectByBenefitType(benefitType);
    }

    @Override
    public List<MemberBenefit> findByTimeRange(Date startTime, Date endTime) {
        return memberBenefitDao.selectByTimeRange(startTime, endTime);
    }
}