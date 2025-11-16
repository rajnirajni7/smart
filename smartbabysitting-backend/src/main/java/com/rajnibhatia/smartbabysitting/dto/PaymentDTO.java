package com.rajnibhatia.smartbabysitting.dto;

import lombok.Data;

@Data
public class PaymentDTO {
    private Long id;
    private Long bookingId;
    private double amount;
    private String status;
    private String paymentMethod;
}

