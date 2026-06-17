package com.fk.reim.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReimItineraryVO {

    private String id;
    private String reimMainId;
    private String travelerId;
    private String travelerNo;
    private String travelerName;
    private String departureCityNo;
    private String departureCityName;
    private String arrivalCityNo;
    private String arrivalCityName;
    private String arrivalCityType;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate departureDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate arrivalDate;

    private String tripDescription;
}