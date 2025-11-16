package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;

import com.rajnibhatia.smartbabysitting.model.enums.PaymentMethod;
import com.rajnibhatia.smartbabysitting.model.enums.PaymentStatus;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private double amount;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}


