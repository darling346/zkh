package com.fk.reim.service.impl;

import com.fk.reim.common.constant.BillStatusConstant;
import com.fk.reim.common.exception.BusinessException;
import com.fk.reim.dto.ReimItinerarySaveDTO;
import com.fk.reim.entity.ReimItinerary;
import com.fk.reim.entity.ReimMain;
import com.fk.reim.entity.ReimSubsidyCalendar;
import com.fk.reim.mapper.ReimItineraryMapper;
import com.fk.reim.mapper.ReimMainMapper;
import com.fk.reim.mapper.ReimSubsidyCalendarMapper;
import com.fk.reim.service.ReimItineraryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReimItineraryServiceImpl implements ReimItineraryService {

    private final ReimItineraryMapper reimItineraryMapper;
    private final ReimSubsidyCalendarMapper subsidyCalendarMapper;
    private final ReimMainMapper reimMainMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveItineraries(String reimMainId, List<ReimItinerarySaveDTO> dtos) {
        validateDraftStatus(reimMainId);
        for (ReimItinerarySaveDTO dto : dtos) {
            doSaveItinerary(reimMainId, dto);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String saveItinerary(String reimMainId, ReimItinerarySaveDTO dto) {
        validateDraftStatus(reimMainId);
        return doSaveItinerary(reimMainId, dto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteItinerary(String itineraryId) {
        ReimItinerary itinerary = reimItineraryMapper.selectById(itineraryId);
        if (itinerary == null) throw new BusinessException(404, "行程不存在");

        validateDraftStatus(itinerary.getReimMainId());

        reimItineraryMapper.deleteById(itineraryId);

        subsidyCalendarMapper.deleteByItineraryId(itineraryId);

        log.info("行程[{}]已删除（含补助日历）", itineraryId);
    }


    /*
    * 统一处理行程新增和编辑
    **/
    private String doSaveItinerary(String reimMainId, ReimItinerarySaveDTO dto) {
        if (dto.getArrivalDate().isBefore(dto.getDepartureDate())) {
            throw new BusinessException("到达日期不能早于出发日期");
        }

        ReimItinerary itinerary;
        if (StringUtils.hasText(dto.getId())) {
            itinerary = reimItineraryMapper.selectById(dto.getId());
            if (itinerary == null) throw new BusinessException(404, "行程不存在");
        } else {
            itinerary = new ReimItinerary();
            itinerary.setReimMainId(reimMainId);
        }

        BeanUtils.copyProperties(dto, itinerary, "id");

        if (StringUtils.hasText(dto.getId())) {
            reimItineraryMapper.updateById(itinerary);
            subsidyCalendarMapper.deleteByItineraryId(itinerary.getId());
        } else {
            reimItineraryMapper.insert(itinerary);
        }

        List<ReimSubsidyCalendar> calendars = generateCalendar(itinerary);
        calendars.forEach(subsidyCalendarMapper::insert);

        log.info("行程[{}]已保存，生成补助日历{}条", itinerary.getId(), calendars.size());
        return itinerary.getId();
    }

    private void validateDraftStatus(String reimMainId) {
        ReimMain main = reimMainMapper.selectById(reimMainId);
        if (main == null) throw new BusinessException(404, "报销单不存在");
        if (main.getBillStatus() != BillStatusConstant.DRAFT) {
            throw new BusinessException("只有草稿状态的报销单才能修改行程");
        }
    }


    /*
    * 补助日历生成算法
    **/
    public List<ReimSubsidyCalendar> generateCalendar(ReimItinerary itinerary) {
        List<ReimSubsidyCalendar> list = new ArrayList<>();
        LocalDate date = itinerary.getDepartureDate();
        LocalDate end = itinerary.getArrivalDate();

        BigDecimal mealStd = getMealStandard(itinerary.getArrivalCityType());
        BigDecimal transStd = new BigDecimal("40");
        BigDecimal phoneStd = new BigDecimal("40");

        while (!date.isAfter(end)) {
            ReimSubsidyCalendar cal = new ReimSubsidyCalendar();
            cal.setReimMainId(itinerary.getReimMainId());
            cal.setItineraryId(itinerary.getId());
            cal.setTravelerId(itinerary.getTravelerId());
            cal.setCalendarDate(date);
            cal.setWeekDay(getWeekDay(date));
            cal.setSubsidyCityNo(itinerary.getArrivalCityNo());
            cal.setSubsidyCityName(itinerary.getArrivalCityName());
            cal.setCityType(itinerary.getArrivalCityType());

            cal.setMealStandard(mealStd);
            cal.setMealAmount(mealStd);
            cal.setMealSelected(1);

            cal.setTransportStandard(transStd);
            cal.setTransportAmount(transStd);
            cal.setTransportSelected(1);

            cal.setPhoneStandard(phoneStd);
            cal.setPhoneAmount(phoneStd);
            cal.setPhoneSelected(1);

            list.add(cal);
            date = date.plusDays(1);
        }

        return list;
    }

    private BigDecimal getMealStandard(String cityType) {
        return switch (cityType) {
            case "1" -> new BigDecimal("100");
            case "2" -> new BigDecimal("80");
            default  -> new BigDecimal("50");
        };
    }

    private String getWeekDay(LocalDate date) {
        return switch (date.getDayOfWeek()) {
            case MONDAY    -> "周一";
            case TUESDAY   -> "周二";
            case WEDNESDAY -> "周三";
            case THURSDAY  -> "周四";
            case FRIDAY    -> "周五";
            case SATURDAY  -> "周六";
            case SUNDAY    -> "周日";
        };
    }
}
