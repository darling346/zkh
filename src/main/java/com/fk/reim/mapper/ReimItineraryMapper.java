package com.fk.reim.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fk.reim.entity.ReimItinerary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReimItineraryMapper extends BaseMapper<ReimItinerary> {

    /*
    * 根据报销单id查询全部行程
    */
    List<ReimItinerary> selectByReimMainId(@Param("reimMainId") String reimMainId);
}