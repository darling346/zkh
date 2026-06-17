package com.fk.reim.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReimItinerarySaveDTO {


    private String id;

    @NotBlank(message = "出行人ID不能为空")
    private String travelerId;

    @NotBlank(message = "出行人工号不能为空")
    private String travelerNo;

    @NotBlank(message = "出行人姓名不能为空")
    private String travelerName;

    @NotBlank(message = "出发城市编号不能为空")
    private String departureCityNo;

    @NotBlank(message = "出发城市名称不能为空")
    private String departureCityName;

    @NotBlank(message = "到达城市编号不能为空")
    private String arrivalCityNo;

    @NotBlank(message = "到达城市名称不能为空")
    private String arrivalCityName;

    @NotBlank(message = "到达城市类型不能为空")
    @Pattern(regexp = "[123]", message = "城市类型只能为1(一线)、2(二线)、3(三线)")
    private String arrivalCityType;

    @NotNull(message = "出发日期不能为空")
    private LocalDate departureDate;

    @NotNull(message = "到达日期不能为空")
    private LocalDate arrivalDate;

    private String tripDescription;
}