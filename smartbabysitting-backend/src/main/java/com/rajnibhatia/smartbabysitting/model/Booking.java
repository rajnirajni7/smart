package com.rajnibhatia.smartbabysitting.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import com.rajnibhatia.smartbabysitting.model.enums.BookingStatus;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private int numberOfChildren;

    private double totalPrice;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private ParentProfile parent;

    @ManyToOne
    @JoinColumn(name = "babysitter_id")
    private BabysitterProfile babysitter;
}

