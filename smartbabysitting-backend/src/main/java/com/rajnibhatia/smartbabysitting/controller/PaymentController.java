package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.PaymentDTO;
import com.rajnibhatia.smartbabysitting.dto.PaymentRequest;
import com.rajnibhatia.smartbabysitting.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    // -------------------------------------------------------
    // 1. Create Payment for a Booking
    // -------------------------------------------------------
    @PostMapping
    public ResponseEntity<PaymentDTO> createPayment(
            @RequestBody PaymentRequest req
    ) {
        return ResponseEntity.ok(paymentService.createPayment(req));
    }

    // -------------------------------------------------------
    // 2. Mark payment as PAID
    // -------------------------------------------------------
    @PutMapping("/{paymentId}/pay")
    public ResponseEntity<String> markPaid(
            @PathVariable Long paymentId
    ) {
        paymentService.markPaymentCompleted(paymentId);
        return ResponseEntity.ok("Payment marked as PAID");
    }

    // -------------------------------------------------------
    // 3. Get payment by ID
    // -------------------------------------------------------
    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentDTO> getPayment(
            @PathVariable Long paymentId
    ) {
        return ResponseEntity.ok(paymentService.getPaymentById(paymentId));
    }

    // -------------------------------------------------------
    // 4. Get all payments for a Parent
    // -------------------------------------------------------
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<PaymentDTO>> getPaymentsByParent(
            @PathVariable Long parentId
    ) {
        return ResponseEntity.ok(paymentService.getPaymentsForParent(parentId));
    }

    // -------------------------------------------------------
    // 5. Get all payments for a Babysitter
    // -------------------------------------------------------
    @GetMapping("/babysitter/{babysitterId}")
    public ResponseEntity<List<PaymentDTO>> getPaymentsByBabysitter(
            @PathVariable Long babysitterId
    ) {
        return ResponseEntity.ok(paymentService.getPaymentsForBabysitter(babysitterId));
    }

    // -------------------------------------------------------
    // 6. Admin fetches ALL payments
    // -------------------------------------------------------
    @GetMapping("/all")
    public ResponseEntity<List<PaymentDTO>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }
}


