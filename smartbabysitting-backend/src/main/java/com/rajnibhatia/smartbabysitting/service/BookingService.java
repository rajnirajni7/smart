package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.CreateBookingRequest;
import com.rajnibhatia.smartbabysitting.dto.BookingDTO;
import com.rajnibhatia.smartbabysitting.model.*;
import com.rajnibhatia.smartbabysitting.model.enums.BookingStatus;
import com.rajnibhatia.smartbabysitting.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ParentProfileRepository parentRepository;
    private final BabysitterProfileRepository sitterRepository;

    public BookingDTO createBooking(CreateBookingRequest req) {

        ParentProfile parent = parentRepository.findById(req.getParentId())
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        BabysitterProfile sitter = sitterRepository.findById(req.getBabysitterId())
                .orElseThrow(() -> new RuntimeException("Sitter not found"));

        if (req.getNumberOfChildren() > sitter.getMaxChildrenAllowed()) {
            throw new RuntimeException("Too many children for this babysitter");
        }

        double hours = req.getEndTime().getHour() - req.getStartTime().getHour();
        double price = hours * sitter.getHourlyRate() * req.getNumberOfChildren();

        Booking b = Booking.builder()
                .parent(parent)
                .babysitter(sitter)
                .date(req.getDate())
                .startTime(req.getStartTime())
                .endTime(req.getEndTime())
                .numberOfChildren(req.getNumberOfChildren())
                .status(BookingStatus.PENDING)
                .totalPrice(price)
                .build();

        bookingRepository.save(b);

        BookingDTO dto = new BookingDTO();
        dto.setId(b.getId());
        dto.setParentId(parent.getId());
        dto.setBabysitterId(sitter.getId());
        dto.setDate(b.getDate());
        dto.setStartTime(b.getStartTime());
        dto.setEndTime(b.getEndTime());
        dto.setNumberOfChildren(b.getNumberOfChildren());
        dto.setTotalPrice(price);
        dto.setStatus(b.getStatus().name());

        return dto;
    }

    // Helper: convert Booking -> BookingDTO
    private BookingDTO toDto(Booking b) {
        BookingDTO dto = new BookingDTO();
        dto.setId(b.getId());
        dto.setParentId(b.getParent() != null ? b.getParent().getId() : null);
        dto.setBabysitterId(b.getBabysitter() != null ? b.getBabysitter().getId() : null);
        dto.setDate(b.getDate());
        dto.setStartTime(b.getStartTime());
        dto.setEndTime(b.getEndTime());
        dto.setNumberOfChildren(b.getNumberOfChildren());
        dto.setTotalPrice(b.getTotalPrice());
        dto.setStatus(b.getStatus() != null ? b.getStatus().name() : null);
        return dto;
    }

    public BookingDTO getBookingById(Long id) {
        Booking b = bookingRepository.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        return toDto(b);
    }

    public java.util.List<BookingDTO> getBookingsForParent(Long parentId) {
        java.util.List<Booking> all = bookingRepository.findAll();
        java.util.List<BookingDTO> out = new java.util.ArrayList<>();
        for (Booking b : all) {
            if (b.getParent() != null && b.getParent().getId().equals(parentId)) out.add(toDto(b));
        }
        return out;
    }

    public java.util.List<BookingDTO> getBookingsForBabysitter(Long babysitterId) {
        java.util.List<Booking> all = bookingRepository.findAll();
        java.util.List<BookingDTO> out = new java.util.ArrayList<>();
        for (Booking b : all) {
            if (b.getBabysitter() != null && b.getBabysitter().getId().equals(babysitterId)) out.add(toDto(b));
        }
        return out;
    }

    public void approveBooking(Long bookingId) {
        Booking b = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        b.setStatus(BookingStatus.APPROVED);
        bookingRepository.save(b);
    }

    public void rejectBooking(Long bookingId) {
        Booking b = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        b.setStatus(BookingStatus.REJECTED);
        bookingRepository.save(b);
    }

    public void cancelBooking(Long bookingId) {
        Booking b = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        b.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(b);
    }

    public void completeBooking(Long bookingId) {
        Booking b = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        b.setStatus(BookingStatus.COMPLETED);
        bookingRepository.save(b);
    }

    public java.util.List<BookingDTO> getAllBookings() {
        java.util.List<BookingDTO> out = new java.util.ArrayList<>();
        for (Booking b : bookingRepository.findAll()) out.add(toDto(b));
        return out;
    }
}
