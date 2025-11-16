package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.BookingDTO;
import com.rajnibhatia.smartbabysitting.dto.CreateBookingRequest;
import com.rajnibhatia.smartbabysitting.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // ---------------------------------------------------------
    // 1. Create Booking
    // ---------------------------------------------------------
    @PostMapping
    public ResponseEntity<BookingDTO> createBooking(
            @RequestBody CreateBookingRequest req
    ) {
        return ResponseEntity.ok(bookingService.createBooking(req));
    }

    // ---------------------------------------------------------
    // 2. Get booking by ID
    // ---------------------------------------------------------
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBookingById(
            @PathVariable Long bookingId
    ) {
        return ResponseEntity.ok(bookingService.getBookingById(bookingId));
    }

    // ---------------------------------------------------------
    // 3. Parent → View all bookings
    // ---------------------------------------------------------
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<BookingDTO>> getBookingsForParent(
            @PathVariable Long parentId
    ) {
        return ResponseEntity.ok(bookingService.getBookingsForParent(parentId));
    }

    // ---------------------------------------------------------
    // 4. Babysitter → View all bookings
    // ---------------------------------------------------------
    @GetMapping("/babysitter/{babysitterId}")
    public ResponseEntity<List<BookingDTO>> getBookingsForBabysitter(
            @PathVariable Long babysitterId
    ) {
        return ResponseEntity.ok(bookingService.getBookingsForBabysitter(babysitterId));
    }

    // ---------------------------------------------------------
    // 5. Babysitter approves booking
    // ---------------------------------------------------------
    @PutMapping("/{bookingId}/approve")
    public ResponseEntity<String> approveBooking(
            @PathVariable Long bookingId
    ) {
        bookingService.approveBooking(bookingId);
        return ResponseEntity.ok("Booking approved");
    }

    // ---------------------------------------------------------
    // 6. Babysitter rejects booking
    // ---------------------------------------------------------
    @PutMapping("/{bookingId}/reject")
    public ResponseEntity<String> rejectBooking(
            @PathVariable Long bookingId
    ) {
        bookingService.rejectBooking(bookingId);
        return ResponseEntity.ok("Booking rejected");
    }

    // ---------------------------------------------------------
    // 7. Parent cancels booking
    // ---------------------------------------------------------
    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<String> cancelBooking(
            @PathVariable Long bookingId
    ) {
        bookingService.cancelBooking(bookingId);
        return ResponseEntity.ok("Booking cancelled");
    }

    // ---------------------------------------------------------
    // 8. Babysitter marks as completed
    // ---------------------------------------------------------
    @PutMapping("/{bookingId}/complete")
    public ResponseEntity<String> completeBooking(
            @PathVariable Long bookingId
    ) {
        bookingService.completeBooking(bookingId);
        return ResponseEntity.ok("Booking completed");
    }

    // ---------------------------------------------------------
    // 9. Admin fetches all bookings
    // ---------------------------------------------------------
    @GetMapping("/all")
    public ResponseEntity<List<BookingDTO>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}

