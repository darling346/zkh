package com.fk.reim.dto;

import jakarta.validation.Valid;

import jakarta.validation.constraints.Size;
import lombok.Data;


import java.util.List;

@Data
public class ReimMainSaveDTO {

    private String id;

    @Size(max = 500, message = "报销标题不能超过500字符")
    private String reimbursementTitle;

    private String reimburserId;
    private String reimburserNo;

    @Size(max = 50, message = "报销人姓名不能超过50字符")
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

    @Size(max = 500, message = "出差事由不能超过500字符")
    private String businessTripReason;

    @Size(max = 1000, message = "备注不能超过1000字符")
    private String remarks;

    @Valid
    private List<ReimItinerarySaveDTO> itineraries;

    @Valid
    private List<ReimAllocationSaveDTO> allocations;
}