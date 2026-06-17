package com.fk.reim.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.fk.reim.common.exception.BusinessException;
import com.fk.reim.dto.ReimAllocationSaveDTO;
import com.fk.reim.entity.ReimAllocation;
import com.fk.reim.entity.ReimMain;
import com.fk.reim.mapper.ReimAllocationMapper;
import com.fk.reim.mapper.ReimMainMapper;
import com.fk.reim.service.ReimAllocationService;
import com.fk.reim.vo.ReimAllocationVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReimAllocationServiceImpl implements ReimAllocationService {

    private final ReimAllocationMapper allocationMapper;
    private final ReimMainMapper reimMainMapper;

    @Override
    public List<ReimAllocationVO> listByMainId(String reimMainId) {
        List<ReimAllocation> list = allocationMapper.listByMainId(reimMainId);
        return list.stream().map(e -> {
            ReimAllocationVO vo = new ReimAllocationVO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).toList();
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAllocations(String reimMainId, List<ReimAllocationSaveDTO> dtoList) {
        if (CollectionUtils.isEmpty(dtoList)) {
            throw new BusinessException("分摊不能为空");
        }

        ReimMain reimMain = reimMainMapper.selectById(reimMainId);
        if (reimMain == null || reimMain.getIsDeleted() == 1) {
            throw new BusinessException("报销单不存在");
        }
        BigDecimal subsidyTotal = reimMain.getSubsidyTotal() == null ? BigDecimal.ZERO : reimMain.getSubsidyTotal();

        BigDecimal otherRatioSum = BigDecimal.ZERO;
        for (int i = 1; i < dtoList.size(); i++) {
            ReimAllocationSaveDTO dto = dtoList.get(i);
            if (dto.getAllocRatio() == null) {
                throw new BusinessException("第 " + (i + 1) + " 行分摊比例不能为空");
            }
            if (dto.getAllocRatio().compareTo(BigDecimal.ZERO) <= 0
                    || dto.getAllocRatio().compareTo(BigDecimal.ONE) >= 0) {
                throw new BusinessException("第 " + (i + 1) + " 行分摊比例必须在 0~1 之间（不含）");
            }
            otherRatioSum = otherRatioSum.add(dto.getAllocRatio());
        }
        if (otherRatioSum.compareTo(BigDecimal.ONE) >= 0) {
            throw new BusinessException("第2行起分摊比例之和不得超过100%。" );

        }

        // 自动计算第1行比例
        BigDecimal firstRatio = BigDecimal.ONE.subtract(otherRatioSum).setScale(4, RoundingMode.HALF_UP);

        deleteByMainId(reimMainId);

        List<ReimAllocation> insertList = new ArrayList<>();
        for (int i = 0; i < dtoList.size(); i++) {
            ReimAllocationSaveDTO dto = dtoList.get(i);
            ReimAllocation entity = new ReimAllocation();
            BeanUtils.copyProperties(dto, entity);
            entity.setId(IdWorker.getIdStr());
            entity.setReimMainId(reimMainId);
            entity.setSortNo(i + 1);
            entity.setIsDeleted(0);

            if (i == 0) {
                entity.setAllocRatio(firstRatio);
            }
            // 分摊金额 = 总金额 * 比例
            BigDecimal ratio = (i == 0) ? firstRatio : dto.getAllocRatio();
            entity.setAllocAmount(subsidyTotal.multiply(ratio).setScale(2, RoundingMode.HALF_UP));

            insertList.add(entity);
        }
        allocationMapper.batchInsert(insertList);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByMainId(String reimMainId) {
        allocationMapper.update(null, new LambdaUpdateWrapper<ReimAllocation>().eq(ReimAllocation::getReimMainId, reimMainId).eq(ReimAllocation::getIsDeleted, 0).set(ReimAllocation::getIsDeleted, 1));
    }
}