package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.BabysitterProfileDTO;
import com.rajnibhatia.smartbabysitting.dto.ScheduleDTO;
import com.rajnibhatia.smartbabysitting.model.BabysitterProfile;
import com.rajnibhatia.smartbabysitting.service.BabysitterProfileService;
import com.rajnibhatia.smartbabysitting.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/babysitters")
@RequiredArgsConstructor
public class BabysitterController {

    private final BabysitterProfileService babysitterService;
    private final ScheduleService scheduleService;

    // ----------------------------------------------------
    // 1. Get all babysitters
    // ----------------------------------------------------
    @GetMapping
    public ResponseEntity<List<BabysitterProfileDTO>> getAll() {
        return ResponseEntity.ok(babysitterService.getAllBabysitters());
    }

    // ----------------------------------------------------
    // 2. Get babysitter by ID
    // ----------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<BabysitterProfileDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(babysitterService.getBabysitterById(id));
    }

    // ----------------------------------------------------
    // 3. Update babysitter profile
    // ----------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<BabysitterProfileDTO> update(
            @PathVariable Long id,
            @RequestBody BabysitterProfile update
    ) {
        return ResponseEntity.ok(babysitterService.updateBabysitter(id, update));
    }

    // ----------------------------------------------------
    // 4. Set babysitter schedule (availability)
    // ----------------------------------------------------
    @PostMapping("/{id}/schedule")
    public ResponseEntity<ScheduleDTO> setSchedule(
            @PathVariable Long id,
            @RequestBody ScheduleDTO req
    ) {
        return ResponseEntity.ok(scheduleService.setSchedule(id, req));
    }

    // ----------------------------------------------------
    // 5. Get babysitter schedule
    // ----------------------------------------------------
    @GetMapping("/{id}/schedule")
    public ResponseEntity<List<ScheduleDTO>> getSchedule(@PathVariable Long id) {
        return ResponseEntity.ok(scheduleService.getScheduleForBabysitter(id));
    }

    // ----------------------------------------------------
    // 6. Filter babysitters
    // ----------------------------------------------------
    @GetMapping("/filter")
    public ResponseEntity<List<BabysitterProfileDTO>> filter(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(required = false) Double maxRate
    ) {
        return ResponseEntity.ok(
                babysitterService.filterBabysitters(location, minExperience, maxRate)
        );
    }

    // ----------------------------------------------------
    // 7. Admin: Approve babysitter
    // ----------------------------------------------------
    @PutMapping("/{id}/approve")
    public ResponseEntity<String> approve(@PathVariable Long id) {
        babysitterService.approveBabysitter(id);
        return ResponseEntity.ok("Babysitter approved");
    }

    // ----------------------------------------------------
    // 8. Admin: Suspend babysitter
    // ----------------------------------------------------
    @PutMapping("/{id}/suspend")
    public ResponseEntity<String> suspend(@PathVariable Long id) {
        babysitterService.suspendBabysitter(id);
        return ResponseEntity.ok("Babysitter suspended");
    }
}
