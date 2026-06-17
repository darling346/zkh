package com.fk.reim.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ReimSubsidyCalendarVO {

    private String id;
    private String reimMainId;
    private String itineraryId;
    private String travelerId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate calendarDate;

    private String weekDay;
    private String subsidyCityNo;
    private String subsidyCityName;
    private String cityType;

    private BigDecimal mealStandard;
    private BigDecimal mealAmount;
    private Integer mealSelected;

    private BigDecimal transportStandard;
    private BigDecimal transportAmount;
    private Integer transportSelected;

    private BigDecimal phoneStandard;
    private BigDecimal phoneAmount;
    private Integer phoneSelected;
}