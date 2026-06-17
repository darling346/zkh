package com.fk.reim.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class SubsidyCalendarUpdateDTO {

    @NotBlank(message = "报销单ID不能为空")
    private String reimMainId;

    @NotNull(message = "日历条目列表不能为空")
    private List<CalendarItemDTO> items;

    @Data
    public static class CalendarItemDTO {
        @NotBlank(message = "日历ID不能为空")
        private String id;

        private Integer mealSelected;
        private BigDecimal mealAmount;

        private Integer transportSelected;
        private BigDecimal transportAmount;

        private Integer phoneSelected;
        private BigDecimal phoneAmount;
    }
}