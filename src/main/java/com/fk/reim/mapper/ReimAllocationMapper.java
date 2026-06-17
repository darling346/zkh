package com.fk.reim.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fk.reim.entity.ReimAllocation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReimAllocationMapper extends BaseMapper<ReimAllocation> {
    /*
    * 根据报销单id查询对应分摊表相关信息
    **/
    List<ReimAllocation> listByMainId(@Param("reimMainId") String reimMainId);

    /*
    * 批量插入分摊信息
    **/
    void batchInsert(@Param("list") List<ReimAllocation> list);

    /*
    * 根据报销单id逻辑删除其对应分摊表
    **/
    void deleteByReimMainId(@Param("reimMainId") String reimMainId);
}
