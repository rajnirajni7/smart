package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.BabysitterProfileDTO;
import com.rajnibhatia.smartbabysitting.service.BabysitterProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/babysitter-profiles")
@RequiredArgsConstructor
@CrossOrigin
public class BabysitterProfileController {

    private final BabysitterProfileService sitterService;

    @GetMapping("/{id}")
    public BabysitterProfileDTO get(@PathVariable Long id) {
        return sitterService.getSitter(id);
    }

    @PutMapping("/{id}")
    public BabysitterProfileDTO update(@PathVariable Long id, @RequestBody BabysitterProfileDTO dto) {
        return sitterService.update(id, dto);
    }
}

