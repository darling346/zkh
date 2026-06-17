package com.fk.reim.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ReimMainDetailVO {

    private String id;
    private String billNo;
    private Integer billStatus;
    private String reimbursementTitle;

    private String reimburserId;
    private String reimburserNo;
    private String reimburserName;

    private String reimDepartmentId;
    private String reimDepartmentNo;
    private String reimDepartmentName;

    private String reimCompanyId;
    private String reimCompanyNo;
    private String reimCompanyName;

    private String businessTypeId;
    private String businessTypeNo;
    private String businessTypeName;

    private String businessTripReason;

    private BigDecimal subsidyTotal;
    private BigDecimal mealAllowance;
    private BigDecimal transportationAllowance;
    private BigDecimal phoneAllowance;

    private String remarks;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    private List<ReimItineraryVO> itineraries;
    private List<ReimSubsidyCalendarVO> subsidyCalendars;
    private List<ReimAllocationVO> allocations;
}