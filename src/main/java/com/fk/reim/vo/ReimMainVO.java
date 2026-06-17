package com.fk.reim.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ReimMainVO {

    private String id;
    private String billNo;
    private Integer billStatus;
    private String reimbursementTitle;
    private String reimburserName;
    private String reimDepartmentName;
    private String reimCompanyName;
    private String businessTypeName;
    private String businessTripReason;
    private BigDecimal subsidyTotal;
    private BigDecimal mealAllowance;
    private BigDecimal transportationAllowance;
    private BigDecimal phoneAllowance;

    private String reviewerName;
    private String reviewRemark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}