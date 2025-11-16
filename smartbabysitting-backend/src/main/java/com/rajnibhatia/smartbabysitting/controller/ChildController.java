package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.ChildDTO;
import com.rajnibhatia.smartbabysitting.service.ChildService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/children")
@RequiredArgsConstructor
@CrossOrigin
public class ChildController {

    private final ChildService childService;

    @PostMapping
    public ChildDTO create(@RequestBody ChildDTO dto) {
        return childService.createChild(dto);
    }
}
