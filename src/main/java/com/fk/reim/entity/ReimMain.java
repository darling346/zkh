package com.fk.reim.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("fk_reim_main")
public class ReimMain {

    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String billNo;

    private Integer billStatus;          // 0草稿 1已完成 2已作废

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

    private String reviewerId;
    private String reviewerName;
    private LocalDateTime reviewTime;
    private String reviewRemark;

    @TableLogic
    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private String createBy;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}