package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.ParentProfileDTO;
import com.rajnibhatia.smartbabysitting.service.ParentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parent-profiles")
@RequiredArgsConstructor
@CrossOrigin
public class ParentProfileController {

    private final ParentProfileService parentService;

    @GetMapping("/{id}")
    public ParentProfileDTO getParent(@PathVariable Long id) {
        return parentService.getParent(id);
    }

    @PutMapping("/{id}")
    public ParentProfileDTO update(@PathVariable Long id, @RequestBody ParentProfileDTO dto) {
        return parentService.updateParent(id, dto);
    }
}
