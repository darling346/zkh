package com.fk.reim.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("fk_reim_allocation")
public class ReimAllocation {

    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String reimMainId;

    private Integer sortNo;

    private String allocCompanyId;
    private String allocCompanyNo;
    private String allocCompanyName;

    private String projectId;
    private String projectNo;
    private String projectName;

    /** 分摊比例，范围 0~1，decimal(5,4)，如 0.3333 = 33.33% */
    private BigDecimal allocRatio;

    private BigDecimal allocAmount;

    @TableLogic
    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}