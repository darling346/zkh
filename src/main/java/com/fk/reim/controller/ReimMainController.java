package com.fk.reim.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fk.reim.common.constant.RoleConstant;
import com.fk.reim.common.result.Result;
import com.fk.reim.common.security.UserContext;
import com.fk.reim.dto.ReimMainPageDTO;
import com.fk.reim.dto.ReimMainReviewDTO;
import com.fk.reim.dto.ReimMainSaveDTO;
import com.fk.reim.dto.ReimMainSubmitDTO;
import com.fk.reim.service.ReimMainService;
import com.fk.reim.vo.ReimMainDetailVO;
import com.fk.reim.vo.ReimMainVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reim/main")
@RequiredArgsConstructor

public class ReimMainController {

    private final ReimMainService reimMainService;

    @PostMapping("/page")
    public Result<Page<ReimMainVO>> page(@RequestBody @Valid ReimMainPageDTO dto) {
        String role = UserContext.getRole();
        if (RoleConstant.EMPLOYEE.equals(role)) {
            dto.setReimburserId(UserContext.getUserId());
        } else if (RoleConstant.FINANCE.equals(role)) {
            dto.setOnlyPending(true);
        }
        return Result.ok(reimMainService.page(dto));
    }


    @GetMapping("/{id}")
    public Result<ReimMainDetailVO> detail(@PathVariable String id) {
        return Result.ok(reimMainService.detail(id));
    }

    @PostMapping("/save")
    public Result<String> save(@RequestBody @Valid ReimMainSaveDTO dto) {
        return Result.ok(reimMainService.save(dto));
    }

    @PostMapping("/submit")
    public Result<Void> submit(@RequestBody @Valid ReimMainSubmitDTO dto) {
        reimMainService.submit(dto);
        return Result.ok();
    }

    @PutMapping("/cancel/{id}")
    public Result<Void> cancel(@PathVariable String id) {
        reimMainService.cancel(id);
        return Result.ok();
    }

    @PostMapping("/review")
    @PreAuthorize("hasRole('FINANCE')")
    public Result<Void> review(@RequestBody @Valid ReimMainReviewDTO dto) {
        reimMainService.review(dto);
        return Result.ok();
    }
}