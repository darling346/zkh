package com.fk.reim.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fk.reim.dto.ReimMainPageDTO;
import com.fk.reim.dto.ReimMainSaveDTO;
import com.fk.reim.dto.ReimMainSubmitDTO;
import com.fk.reim.vo.ReimMainDetailVO;
import com.fk.reim.vo.ReimMainVO;
import com.fk.reim.dto.ReimMainReviewDTO;

public interface ReimMainService {

    /*
    * 分页查询报销单基础信息
    **/
    Page<ReimMainVO> page(ReimMainPageDTO dto);

    /*
    * 根据报销单id查询完整的报销单详情
    **/
    ReimMainDetailVO detail(String id);

    /*
    * 保存报销单及其关联的子表数据，并自动计算补助总额
    **/
    String save(ReimMainSaveDTO dto);

    /*
    * 提交报销单
    **/
    void submit(ReimMainSubmitDTO dto);

    /*
    * 作废报销单
    **/
    void cancel(String id);

    void review(ReimMainReviewDTO dto);
}