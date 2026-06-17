package com.fk.reim.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fk.reim.dto.ReimMainPageDTO;
import com.fk.reim.entity.ReimMain;
import com.fk.reim.vo.ReimMainVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ReimMainMapper extends BaseMapper<ReimMain> {

    /*
    * 分页查询报销单基础信息
    **/
    Page<ReimMainVO> selectPageVO(Page<ReimMainVO> page, @Param("dto") ReimMainPageDTO dto);
}