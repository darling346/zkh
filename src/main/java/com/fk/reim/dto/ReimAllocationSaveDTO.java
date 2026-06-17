package com.fk.reim.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ReimAllocationSaveDTO {

    private String id;

    @NotNull(message = "排序号不能为空")
    private Integer sortNo;

    private String allocCompanyId;
    private String allocCompanyNo;
    private String allocCompanyName;

    private String projectId;
    private String projectNo;
    private String projectName;

    @DecimalMin(value = "0", message = "分摊比例不能小于0")
    @DecimalMax(value = "1", message = "分摊比例不能大于1")
    private BigDecimal allocRatio;

    private BigDecimal allocAmount;
}