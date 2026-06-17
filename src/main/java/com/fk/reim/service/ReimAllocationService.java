package com.fk.reim.service;

import com.fk.reim.dto.ReimAllocationSaveDTO;
import com.fk.reim.vo.ReimAllocationVO;

import java.util.List;


public interface ReimAllocationService {

    /*
    * 根据报销单id获取其对应全部分摊记录
    * */
    List<ReimAllocationVO> listByMainId(String reimMainId);

    /*
    * 批量保存报销单的费用分摊数据
    **/
    void saveAllocations(String reimMainId, List<ReimAllocationSaveDTO> dtoList);

    /*
    * 根据报销单id批量删除对应分摊记录
    **/
    void deleteByMainId(String reimMainId);
}