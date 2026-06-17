package com.fk.reim.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fk.reim.entity.ReimSubsidyCalendar;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReimSubsidyCalendarMapper extends BaseMapper<ReimSubsidyCalendar> {

    /*
    * 根据行程id查询补助日历信息
    **/
    List<ReimSubsidyCalendar> selectByItineraryId(@Param("itineraryId") String itineraryId);


    /*
    * 根据报销单id查询补助日历信息
    **/
    List<ReimSubsidyCalendar> selectByReimMainId(@Param("reimMainId") String reimMainId);


    /*
    * 根据行程id逻辑删除这段行程全部补助日历信息
    **/
    void deleteByItineraryId(@Param("itineraryId") String itineraryId);
}