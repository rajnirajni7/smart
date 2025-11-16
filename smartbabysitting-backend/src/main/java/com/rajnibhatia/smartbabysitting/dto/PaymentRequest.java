package com.rajnibhatia.smartbabysitting.dto;

import com.rajnibhatia.smartbabysitting.model.enums.PaymentMethod;
import lombok.Data;

@Data
public class PaymentRequest {
    private Long bookingId;
    private Long parentId;
    private Long babysitterId;
    private double amount;
    private PaymentMethod paymentMethod;
}
