package com.fk.reim.service;

import com.fk.reim.dto.SubsidyCalendarUpdateDTO;

public interface ReimSubsidyService {

    /*
    * 批量修改补助日历信息
    **/
    void updateCalendar(SubsidyCalendarUpdateDTO dto);
}