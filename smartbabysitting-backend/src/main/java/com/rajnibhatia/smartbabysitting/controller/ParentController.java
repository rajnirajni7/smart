package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.*;
import com.rajnibhatia.smartbabysitting.model.Child;
import com.rajnibhatia.smartbabysitting.model.ParentProfile;
import com.rajnibhatia.smartbabysitting.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
public class ParentController {

    private final ParentProfileService parentService;
    private final ChildService childService;
    private final BabysitterProfileService babysitterService;
    private final BookingService bookingService;

    // ----------------------------------------------------
    // 1. Get parent profile
    // ----------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<ParentProfileDTO> getParent(@PathVariable Long id) {
        return ResponseEntity.ok(parentService.getParentById(id));
    }

    // ----------------------------------------------------
    // 2. Update parent profile
    // ----------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<ParentProfileDTO> updateParent(
            @PathVariable Long id,
            @RequestBody ParentProfile update
    ) {
        return ResponseEntity.ok(parentService.updateParent(id, update));
    }

    // ----------------------------------------------------
    // 3. Add child
    // ----------------------------------------------------
    @PostMapping("/{parentId}/children")
    public ResponseEntity<ChildDTO> addChild(
            @PathVariable Long parentId,
            @RequestBody Child child
    ) {
        return ResponseEntity.ok(childService.addChild(parentId, child));
    }

    // ----------------------------------------------------
    // 4. Update child
    // ----------------------------------------------------
    @PutMapping("/children/{childId}")
    public ResponseEntity<ChildDTO> updateChild(
            @PathVariable Long childId,
            @RequestBody Child update
    ) {
        return ResponseEntity.ok(childService.updateChild(childId, update));
    }

    // ----------------------------------------------------
    // 5. Delete child
    // ----------------------------------------------------
    @DeleteMapping("/children/{childId}")
    public ResponseEntity<String> deleteChild(@PathVariable Long childId) {
        childService.deleteChild(childId);
        return ResponseEntity.ok("Child deleted successfully");
    }

    // ----------------------------------------------------
    // 6. Get all children
    // ----------------------------------------------------
    @GetMapping("/{parentId}/children")
    public ResponseEntity<List<ChildDTO>> getChildren(@PathVariable Long parentId) {
        return ResponseEntity.ok(childService.getChildrenByParent(parentId));
    }

    // ----------------------------------------------------
    // 7. Get single child
    // ----------------------------------------------------
    @GetMapping("/children/{childId}")
    public ResponseEntity<ChildDTO> getChild(@PathVariable Long childId) {
        return ResponseEntity.ok(childService.getChildById(childId));
    }

    // ----------------------------------------------------
    // 8. Parent searches babysitters (re-uses filter logic)
    // ----------------------------------------------------
    @GetMapping("/search-babysitters")
    public ResponseEntity<List<BabysitterProfileDTO>> searchBabysitters(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(required = false) Double maxRate
    ) {
        return ResponseEntity.ok(
                babysitterService.filterBabysitters(location, minExperience, maxRate)
        );
    }

    // ----------------------------------------------------
    // 9. Parent views babysitter profile
    // ----------------------------------------------------
    @GetMapping("/babysitters/{id}")
    public ResponseEntity<BabysitterProfileDTO> getBabysitter(@PathVariable Long id) {
        return ResponseEntity.ok(babysitterService.getBabysitterById(id));
    }

    // ----------------------------------------------------
    // 10. Create booking
    // ----------------------------------------------------
    @PostMapping("/{parentId}/bookings")
    public ResponseEntity<BookingDTO> createBooking(
            @PathVariable Long parentId,
            @RequestBody CreateBookingRequest req
    ) {
        return ResponseEntity.ok(bookingService.createBooking(req));
    }

    // ----------------------------------------------------
    // 11. Get parent bookings
    // ----------------------------------------------------
    @GetMapping("/{parentId}/bookings")
    public ResponseEntity<List<BookingDTO>> getParentBookings(
            @PathVariable Long parentId
    ) {
        return ResponseEntity.ok(bookingService.getBookingsForParent(parentId));
    }

    // ----------------------------------------------------
    // 12. Cancel booking
    // ----------------------------------------------------
    @PutMapping("/bookings/{bookingId}/cancel")
    public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return ResponseEntity.ok("Booking cancelled");
    }
}

