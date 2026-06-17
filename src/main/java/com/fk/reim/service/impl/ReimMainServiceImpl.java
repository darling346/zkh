package com.fk.reim.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fk.reim.common.constant.BillStatusConstant;
import com.fk.reim.common.exception.BusinessException;
import com.fk.reim.common.security.UserContext;
import com.fk.reim.dto.*;
import com.fk.reim.entity.*;
import com.fk.reim.mapper.*;
import com.fk.reim.service.ReimAllocationService;
import com.fk.reim.service.ReimItineraryService;
import com.fk.reim.service.ReimMainService;
import com.fk.reim.vo.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReimMainServiceImpl implements ReimMainService {

    private final ReimMainMapper reimMainMapper;
    private final ReimItineraryMapper reimItineraryMapper;
    private final ReimSubsidyCalendarMapper subsidyCalendarMapper;
    private final ReimAllocationMapper allocationMapper;
    private final ReimItineraryService reimItineraryService;
    private final ReimAllocationService reimAllocationService;

    @Override
    public Page<ReimMainVO> page(ReimMainPageDTO dto) {
        Page<ReimMainVO> page = new Page<>(dto.getCurrent(), dto.getSize());
        return reimMainMapper.selectPageVO(page, dto);
    }

    @Override
    public ReimMainDetailVO detail(String id) {
        ReimMain main = reimMainMapper.selectById(id);
        if (main == null) {
            throw new BusinessException(404, "报销单不存在");
        }

        ReimMainDetailVO vo = new ReimMainDetailVO();
        BeanUtils.copyProperties(main, vo);

        List<ReimItinerary> itineraries = reimItineraryMapper.selectByReimMainId(id);
        List<ReimItineraryVO> itineraryVOs = itineraries.stream().map(it -> {
            ReimItineraryVO iVO = new ReimItineraryVO();
            BeanUtils.copyProperties(it, iVO);
            return iVO;
        }).toList();
        vo.setItineraries(itineraryVOs);

        List<ReimSubsidyCalendar> calendars = subsidyCalendarMapper.selectByReimMainId(id);
        List<ReimSubsidyCalendarVO> calendarVOs = calendars.stream().map(c -> {
            ReimSubsidyCalendarVO cVO = new ReimSubsidyCalendarVO();
            BeanUtils.copyProperties(c, cVO);
            return cVO;
        }).toList();
        vo.setSubsidyCalendars(calendarVOs);

        List<ReimAllocation> allocations = allocationMapper.listByMainId(id);
        List<ReimAllocationVO> allocationVOs = allocations.stream().map(a -> {
            ReimAllocationVO aVO = new ReimAllocationVO();
            BeanUtils.copyProperties(a, aVO);
            return aVO;
        }).toList();
        vo.setAllocations(allocationVOs);

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String save(ReimMainSaveDTO dto) {
        ReimMain main;
        if (StringUtils.hasText(dto.getId())) {
            main = reimMainMapper.selectById(dto.getId());
            if (main == null) throw new BusinessException(404, "报销单不存在");
            if (main.getBillStatus() != BillStatusConstant.DRAFT) {
                throw new BusinessException("只能编辑草稿状态的报销单");
            }
        } else {
            main = new ReimMain();
            main.setBillNo(generateBillNo());
            main.setBillStatus(BillStatusConstant.DRAFT);
            main.setSubsidyTotal(BigDecimal.ZERO);
            main.setMealAllowance(BigDecimal.ZERO);
            main.setTransportationAllowance(BigDecimal.ZERO);
            main.setPhoneAllowance(BigDecimal.ZERO);
        }

        BeanUtils.copyProperties(dto, main, "id", "billNo", "billStatus");

        if (StringUtils.hasText(dto.getId())) {
            reimMainMapper.updateById(main);
        } else {
            reimMainMapper.insert(main);
        }

        if (!CollectionUtils.isEmpty(dto.getItineraries())) {
            reimItineraryService.saveItineraries(main.getId(), dto.getItineraries());
        }

        if (!CollectionUtils.isEmpty(dto.getAllocations())) {
            reimAllocationService.saveAllocations(main.getId(), dto.getAllocations());
        }

        recalcSubsidyTotal(main.getId());

        return main.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submit(ReimMainSubmitDTO dto) {
        ReimMain main = reimMainMapper.selectById(dto.getId());
        if (main == null) throw new BusinessException(404, "报销单不存在");
        if (main.getBillStatus() != BillStatusConstant.DRAFT) {
            throw new BusinessException("当前状态不允许提交");
        }

        validateItineraryConflict(dto.getId());

        validateAllocationRatio(dto.getId());

        ReimMain update = new ReimMain();
        update.setId(dto.getId());
        update.setBillStatus(BillStatusConstant.PENDING);
        reimMainMapper.updateById(update);

        log.info("报销单[{}]提交成功，等待审核", dto.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancel(String id) {
        ReimMain main = reimMainMapper.selectById(id);
        if (main == null) throw new BusinessException(404, "报销单不存在");
        if (main.getBillStatus() != BillStatusConstant.DRAFT) {
            throw new BusinessException("只有草稿状态的报销单才能作废");
        }

        ReimMain update = new ReimMain();
        update.setId(id);
        update.setBillStatus(BillStatusConstant.CANCELLED);
        reimMainMapper.updateById(update);

        log.info("报销单[{}]已作废", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void review(ReimMainReviewDTO dto) {
        ReimMain main = reimMainMapper.selectById(dto.getId());
        if (main == null) throw new BusinessException(404, "报销单不存在");
        if (main.getBillStatus() != BillStatusConstant.PENDING) {
            throw new BusinessException("只有待审核状态的报销单才能审核");
        }

        ReimMain update = new ReimMain();
        update.setId(dto.getId());
        update.setBillStatus(Boolean.TRUE.equals(dto.getApproved()) ? BillStatusConstant.APPROVED : BillStatusConstant.REJECTED);
        update.setReviewerId(UserContext.getUserId());
        update.setReviewerName(UserContext.getUserName());
        update.setReviewTime(LocalDateTime.now());
        update.setReviewRemark(dto.getReviewRemark());
        reimMainMapper.updateById(update);

        log.info("报销单[{}]审核完成，结果: {}", dto.getId(), Boolean.TRUE.equals(dto.getApproved()) ? "通过" : "未通过");
    }

    private void validateItineraryConflict(String reimMainId) {
        List<ReimItinerary> list = reimItineraryMapper.selectByReimMainId(reimMainId);
        Map<String, List<ReimItinerary>> byTraveler = list.stream().collect(Collectors.groupingBy(ReimItinerary::getTravelerId));

        byTraveler.forEach((travId, trips) -> {
            for (int i = 0; i < trips.size(); i++) {
                for (int j = i + 1; j < trips.size(); j++) {
                    ReimItinerary a = trips.get(i);
                    ReimItinerary b = trips.get(j);
                    if (!a.getDepartureDate().isAfter(b.getArrivalDate())
                            && !b.getDepartureDate().isAfter(a.getArrivalDate())) {
                        throw new BusinessException("出行人[" + a.getTravelerName() + "]行程日期存在重叠，请检查");
                    }
                }
            }
        });
    }

    private void validateAllocationRatio(String reimMainId) {
        List<ReimAllocation> allocs = allocationMapper.listByMainId(reimMainId);
        if (CollectionUtils.isEmpty(allocs)) return;
        BigDecimal total = BigDecimal.ZERO;
        for (ReimAllocation alloc : allocs) {
            total = total.add(alloc.getAllocRatio());
        }
        if (total.subtract(BigDecimal.ONE).abs().compareTo(new BigDecimal("0.0001")) > 0) {
            throw new BusinessException("分摊比例合计必须等于100%，请重新填写");
        }
    }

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

    private String generateBillNo() {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        long nano = System.nanoTime() % 10000;
        return String.format("FK%s%04d", date, nano);
    }
}
