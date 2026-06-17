package com.fk.reim.controller;

import com.fk.reim.common.result.Result;
import com.fk.reim.dto.ReimAllocationSaveDTO;
import com.fk.reim.service.ReimAllocationService;
import com.fk.reim.vo.ReimAllocationVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reim/allocation")
@RequiredArgsConstructor
public class ReimAllocationController {

    private final ReimAllocationService allocationService;


    @GetMapping("/list/{reimMainId}")
    public Result<List<ReimAllocationVO>> list(
            @PathVariable String reimMainId) {
        return Result.ok(allocationService.listByMainId(reimMainId));
    }



    @PostMapping("/save/{reimMainId}")
    public Result<Void> save(
            @PathVariable String reimMainId,
            @RequestBody List<ReimAllocationSaveDTO> dtoList) {
        allocationService.saveAllocations(reimMainId, dtoList);
        return Result.ok();
    }


    @DeleteMapping("/delete/{reimMainId}")
    public Result<Void> delete(
            @PathVariable String reimMainId) {
        allocationService.deleteByMainId(reimMainId);
        return Result.ok();
    }
}