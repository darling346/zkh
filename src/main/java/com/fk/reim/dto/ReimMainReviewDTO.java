package com.fk.reim.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReimMainReviewDTO {

    @NotBlank(message = "报销单ID不能为空")
    private String id;

    @NotNull(message = "审核结果不能为空")
    private Boolean approved;

    private String reviewRemark;
}
