package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.PaymentRequest;
import com.rajnibhatia.smartbabysitting.dto.PaymentDTO;
import com.rajnibhatia.smartbabysitting.model.*;
import com.rajnibhatia.smartbabysitting.model.enums.PaymentStatus;
import com.rajnibhatia.smartbabysitting.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public PaymentDTO pay(PaymentRequest req) {

        Booking booking = bookingRepository.findById(req.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Payment p = Payment.builder()
                .booking(booking)
                .amount(req.getAmount())
        .method(req.getPaymentMethod())
                .status(PaymentStatus.SUCCESS)
                .build();

        paymentRepository.save(p);

        PaymentDTO dto = new PaymentDTO();
        dto.setId(p.getId());
        dto.setBookingId(booking.getId());
        dto.setAmount(p.getAmount());
                dto.setPaymentMethod(p.getMethod().name());
        dto.setStatus(p.getStatus().name());

        return dto;
    }

        // Backwards-compatible wrapper methods expected by controllers
        public PaymentDTO createPayment(PaymentRequest req) {
                return pay(req);
        }

        public void markPaymentCompleted(Long paymentId) {
                Payment p = paymentRepository.findById(paymentId).orElseThrow(() -> new RuntimeException("Payment not found"));
                p.setStatus(PaymentStatus.SUCCESS);
                paymentRepository.save(p);
        }

        public PaymentDTO getPaymentById(Long id) {
                Payment p = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
                PaymentDTO dto = new PaymentDTO();
                dto.setId(p.getId());
                dto.setBookingId(p.getBooking().getId());
                dto.setAmount(p.getAmount());
                dto.setPaymentMethod(p.getMethod().name());
                dto.setStatus(p.getStatus().name());
                return dto;
        }

        public java.util.List<PaymentDTO> getPaymentsForParent(Long parentId) {
                java.util.List<PaymentDTO> out = new java.util.ArrayList<>();
                for (Payment p : paymentRepository.findAll()) {
                        if (p.getBooking() != null && p.getBooking().getParent() != null && p.getBooking().getParent().getId().equals(parentId)) {
                                out.add(getPaymentById(p.getId()));
                        }
                }
                return out;
        }

        public java.util.List<PaymentDTO> getPaymentsForBabysitter(Long babysitterId) {
                java.util.List<PaymentDTO> out = new java.util.ArrayList<>();
                for (Payment p : paymentRepository.findAll()) {
                        if (p.getBooking() != null && p.getBooking().getBabysitter() != null && p.getBooking().getBabysitter().getId().equals(babysitterId)) {
                                out.add(getPaymentById(p.getId()));
                        }
                }
                return out;
        }

        public java.util.List<PaymentDTO> getAllPayments() {
                java.util.List<PaymentDTO> out = new java.util.ArrayList<>();
                for (Payment p : paymentRepository.findAll()) out.add(getPaymentById(p.getId()));
                return out;
        }
}

