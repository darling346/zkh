package com.fk.reim.controller;

import com.fk.reim.common.result.Result;
import com.fk.reim.dto.ReimItinerarySaveDTO;
import com.fk.reim.service.ReimItineraryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reim/itinerary")
@RequiredArgsConstructor

public class ReimItineraryController {

    private final ReimItineraryService reimItineraryService;

    @PostMapping("/save/{reimMainId}")
    public Result<String> save(@PathVariable String reimMainId,
                               @RequestBody @Valid ReimItinerarySaveDTO dto) {
        return Result.ok(reimItineraryService.saveItinerary(reimMainId, dto));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable String id) {
        reimItineraryService.deleteItinerary(id);
        return Result.ok();
    }
}