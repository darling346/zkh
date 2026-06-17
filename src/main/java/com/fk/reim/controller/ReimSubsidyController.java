package com.fk.reim.controller;

import com.fk.reim.common.result.Result;
import com.fk.reim.dto.SubsidyCalendarUpdateDTO;
import com.fk.reim.service.ReimSubsidyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reim/subsidy")
@RequiredArgsConstructor
public class ReimSubsidyController {

    private final ReimSubsidyService reimSubsidyService;

    @PutMapping("/calendar/update")
    public Result<Void> updateCalendar(@RequestBody @Valid SubsidyCalendarUpdateDTO dto) {
        reimSubsidyService.updateCalendar(dto);
        return Result.ok();
    }
}