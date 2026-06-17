package com.fk.reim.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("fk_reim_itinerary")
public class ReimItinerary {

    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String reimMainId;

    private String travelerId;
    private String travelerNo;
    private String travelerName;

    private String departureCityNo;
    private String departureCityName;

    private String arrivalCityNo;
    private String arrivalCityName;
    private String arrivalCityType;   // 1一线 2二线 3三线

    private LocalDate departureDate;
    private LocalDate arrivalDate;

    private String tripDescription;

    @TableLogic
    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}