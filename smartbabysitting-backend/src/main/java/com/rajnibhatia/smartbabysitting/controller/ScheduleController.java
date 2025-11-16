package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.ScheduleDTO;
import com.rajnibhatia.smartbabysitting.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schedule")
@RequiredArgsConstructor
@CrossOrigin
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    public ScheduleDTO add(@RequestBody ScheduleDTO dto) {
        return scheduleService.addSchedule(dto);
    }
}
