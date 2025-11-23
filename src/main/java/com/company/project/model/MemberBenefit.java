package com.company.project.model;

import java.math.BigDecimal;
import java.util.Date;

public class MemberBenefit {
    private Long id;
    private String benefitType; // discount, free_read
    private BigDecimal discountRate; // 折扣率，例如0.8表示8折
    private Integer freeReadDuration; // 免费阅读时长，单位：小时
    private String applicableRegion; // 适用地域，多个地域用逗号分隔
    private String applicableConsumptionLevel; // 适用消费等级，多个等级用逗号分隔
    private String applicableUserType; // 适用用户类型，多个类型用逗号分隔
    private Date startTime;
    private Date endTime;
    private Date createTime;
    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBenefitType() {
        return benefitType;
    }

    public void setBenefitType(String benefitType) {
        this.benefitType = benefitType;
    }

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }

    public Integer getFreeReadDuration() {
        return freeReadDuration;
    }

    public void setFreeReadDuration(Integer freeReadDuration) {
        this.freeReadDuration = freeReadDuration;
    }

    public String getApplicableRegion() {
        return applicableRegion;
    }

    public void setApplicableRegion(String applicableRegion) {
        this.applicableRegion = applicableRegion;
    }

    public String getApplicableConsumptionLevel() {
        return applicableConsumptionLevel;
    }

    public void setApplicableConsumptionLevel(String applicableConsumptionLevel) {
        this.applicableConsumptionLevel = applicableConsumptionLevel;
    }

    public String getApplicableUserType() {
        return applicableUserType;
    }

    public void setApplicableUserType(String applicableUserType) {
        this.applicableUserType = applicableUserType;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}