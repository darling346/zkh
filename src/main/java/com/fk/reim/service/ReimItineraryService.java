package com.fk.reim.service;

import com.fk.reim.dto.ReimItinerarySaveDTO;

import java.util.List;

public interface ReimItineraryService {


    /*
    * 批量保存补录行程
    **/
    void saveItineraries(String reimMainId, List<ReimItinerarySaveDTO> dtos);

    /*
    * 保存单次补录行程
    **/
    String saveItinerary(String reimMainId, ReimItinerarySaveDTO dto);

    /*
    * 删除补录行程
    **/
    void deleteItinerary(String itineraryId);
}