package com.fk.reim.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("fk_reim_subsidy_calendar")
public class ReimSubsidyCalendar {

    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String reimMainId;
    private String itineraryId;
    private String travelerId;

    private LocalDate calendarDate;
    private String weekDay;

    private String subsidyCityNo;
    private String subsidyCityName;
    private String cityType;

    private BigDecimal mealStandard;
    private BigDecimal mealAmount;
    private Integer mealSelected;           // 0/1

    private BigDecimal transportStandard;
    private BigDecimal transportAmount;
    private Integer transportSelected;

    private BigDecimal phoneStandard;
    private BigDecimal phoneAmount;
    private Integer phoneSelected;

    @TableLogic
    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}