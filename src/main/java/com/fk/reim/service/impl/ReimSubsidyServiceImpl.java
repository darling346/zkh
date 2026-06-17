package com.fk.reim.service.impl;

import com.fk.reim.common.constant.BillStatusConstant;
import com.fk.reim.common.exception.BusinessException;
import com.fk.reim.dto.SubsidyCalendarUpdateDTO;
import com.fk.reim.entity.ReimMain;
import com.fk.reim.entity.ReimSubsidyCalendar;
import com.fk.reim.mapper.ReimMainMapper;
import com.fk.reim.mapper.ReimSubsidyCalendarMapper;
import com.fk.reim.service.ReimSubsidyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReimSubsidyServiceImpl implements ReimSubsidyService {

    private final ReimSubsidyCalendarMapper subsidyCalendarMapper;
    private final ReimMainMapper reimMainMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCalendar(SubsidyCalendarUpdateDTO dto) {
        ReimMain main = reimMainMapper.selectById(dto.getReimMainId());
        if (main == null) throw new BusinessException(404, "报销单不存在");
        if (main.getBillStatus() != BillStatusConstant.DRAFT) {
            throw new BusinessException("只有草稿状态的报销单才能修改补助日历");
        }

        for (SubsidyCalendarUpdateDTO.CalendarItemDTO item : dto.getItems()) {
            ReimSubsidyCalendar cal = subsidyCalendarMapper.selectById(item.getId());
            if (cal == null) {
                throw new BusinessException(404, "补助日历记录不存在: " + item.getId());
            }

            if (item.getMealAmount() != null && cal.getMealStandard() != null
                    && item.getMealAmount().compareTo(cal.getMealStandard()) > 0) {
                throw new BusinessException("餐费金额不能超过标准金额: " + cal.getMealStandard());
            }
            if (item.getTransportAmount() != null && cal.getTransportStandard() != null
                    && item.getTransportAmount().compareTo(cal.getTransportStandard()) > 0) {
                throw new BusinessException("交通补助金额不能超过标准金额: " + cal.getTransportStandard());
            }
            if (item.getPhoneAmount() != null && cal.getPhoneStandard() != null
                    && item.getPhoneAmount().compareTo(cal.getPhoneStandard()) > 0) {
                throw new BusinessException("通讯补助金额不能超过标准金额: " + cal.getPhoneStandard());
            }

            ReimSubsidyCalendar update = new ReimSubsidyCalendar();
            update.setId(item.getId());
            if (item.getMealSelected() != null) update.setMealSelected(item.getMealSelected());
            if (item.getMealAmount() != null) update.setMealAmount(item.getMealAmount());
            if (item.getTransportSelected() != null) update.setTransportSelected(item.getTransportSelected());
            if (item.getTransportAmount() != null) update.setTransportAmount(item.getTransportAmount());
            if (item.getPhoneSelected() != null) update.setPhoneSelected(item.getPhoneSelected());
            if (item.getPhoneAmount() != null) update.setPhoneAmount(item.getPhoneAmount());

            subsidyCalendarMapper.updateById(update);
        }

        recalcSubsidyTotal(dto.getReimMainId());
        log.info("报销单[{}]补助日历批量更新{}条", dto.getReimMainId(), dto.getItems().size());
    }

    /*
    * 重算补助金额
    **/
    private void recalcSubsidyTotal(String reimMainId) {
        List<ReimSubsidyCalendar> calendars = subsidyCalendarMapper.selectByReimMainId(reimMainId);
        BigDecimal meal = BigDecimal.ZERO;
        BigDecimal transport = BigDecimal.ZERO;
        BigDecimal phone = BigDecimal.ZERO;

        for (ReimSubsidyCalendar c : calendars) {
            if (Integer.valueOf(1).equals(c.getMealSelected()) && c.getMealAmount() != null) {
                meal = meal.add(c.getMealAmount());
            }
            if (Integer.valueOf(1).equals(c.getTransportSelected()) && c.getTransportAmount() != null) {
                transport = transport.add(c.getTransportAmount());
            }
            if (Integer.valueOf(1).equals(c.getPhoneSelected()) && c.getPhoneAmount() != null) {
                phone = phone.add(c.getPhoneAmount());
            }
        }

        ReimMain update = new ReimMain();
        update.setId(reimMainId);
        update.setMealAllowance(meal);
        update.setTransportationAllowance(transport);
        update.setPhoneAllowance(phone);
        update.setSubsidyTotal(meal.add(transport).add(phone));
        reimMainMapper.updateById(update);
    }
}
