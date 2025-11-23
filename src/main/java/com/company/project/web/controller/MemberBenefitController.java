package com.company.project.web.controller;

import com.company.project.core.Result;
import com.company.project.core.ResultGenerator;
import com.company.project.model.MemberBenefit;
import com.company.project.service.MemberBenefitService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Date;

@RestController
public class MemberBenefitController {
    @Autowired
    private MemberBenefitService memberBenefitService;

    @GetMapping("/api/member-benefit/applicable")
    public Result getApplicableBenefits(
            @RequestParam String userType,
            @RequestParam String region,
            @RequestParam String consumptionLevel,
            @RequestParam(required = false) Date currentTime
    ) {
        if (currentTime == null) {
            currentTime = new Date();
        }
        List<MemberBenefit> benefits = memberBenefitService.findApplicableBenefits(userType, region, consumptionLevel, currentTime);
        return ResultGenerator.genSuccessResult(benefits);
    }

    @GetMapping("/api/member-benefit/type/{benefitType}")
    public Result getBenefitsByType(@PathVariable String benefitType) {
        List<MemberBenefit> benefits = memberBenefitService.findByBenefitType(benefitType);
        return ResultGenerator.genSuccessResult(benefits);
    }

    @GetMapping("/api/member-benefit/time-range")
    public Result getBenefitsByTimeRange(
            @RequestParam Date startTime,
            @RequestParam Date endTime
    ) {
        List<MemberBenefit> benefits = memberBenefitService.findByTimeRange(startTime, endTime);
        return ResultGenerator.genSuccessResult(benefits);
    }

    @PostMapping("/api/member-benefit")
    public Result createMemberBenefit(@RequestBody MemberBenefit memberBenefit) {
        memberBenefit.setCreateTime(new Date());
        memberBenefit.setUpdateTime(new Date());
        memberBenefitService.save(memberBenefit);
        return ResultGenerator.genSuccessResult(memberBenefit);
    }

    @PutMapping("/api/member-benefit/{id}")
    public Result updateMemberBenefit(
            @PathVariable Long id,
            @RequestBody MemberBenefit memberBenefit
    ) {
        MemberBenefit existingBenefit = memberBenefitService.findById(id);
        if (existingBenefit == null) {
            return ResultGenerator.genFailResult("Benefit not found");
        }
        // 更新可编辑字段
        existingBenefit.setBenefitType(memberBenefit.getBenefitType());
        existingBenefit.setDiscountRate(memberBenefit.getDiscountRate());
        existingBenefit.setFreeReadDuration(memberBenefit.getFreeReadDuration());
        existingBenefit.setApplicableRegion(memberBenefit.getApplicableRegion());
        existingBenefit.setApplicableConsumptionLevel(memberBenefit.getApplicableConsumptionLevel());
        existingBenefit.setApplicableUserType(memberBenefit.getApplicableUserType());
        existingBenefit.setStartTime(memberBenefit.getStartTime());
        existingBenefit.setEndTime(memberBenefit.getEndTime());
        existingBenefit.setUpdateTime(new Date());
        memberBenefitService.update(existingBenefit);
        return ResultGenerator.genSuccessResult(existingBenefit);
    }

    @DeleteMapping("/api/member-benefit/{id}")
    public Result deleteMemberBenefit(@PathVariable Long id) {
        memberBenefitService.deleteById(id);
        return ResultGenerator.genSuccessResult();
    }
}