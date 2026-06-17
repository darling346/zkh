package com.fk.reim.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ReimAllocationVO {

    private String id;
    private String reimMainId;
    private Integer sortNo;
    private String allocCompanyId;
    private String allocCompanyNo;
    private String allocCompanyName;
    private String projectId;
    private String projectNo;
    private String projectName;
    private BigDecimal allocRatio;
    private BigDecimal allocAmount;
}