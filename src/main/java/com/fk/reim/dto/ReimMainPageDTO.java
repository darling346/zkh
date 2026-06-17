package com.fk.reim.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReimMainPageDTO {

    @NotNull(message = "当前页不能为空")
    @Min(value = 1, message = "当前页最小为1")
    private Integer current = 1;

    @NotNull(message = "每页大小不能为空")
    @Min(value = 1, message = "每页大小最小为1")
    @Max(value = 100, message = "每页大小最大为100")
    private Integer size = 10;

    private String billNo;

    private String reimbursementTitle;

    private String businessTripReason;

    private String reimCompanyId;

    private String reimDepartmentId;

    private String reimburserId;

    private String businessTypeId;

    private Integer billStatus;

    private Boolean onlyPending;
}

